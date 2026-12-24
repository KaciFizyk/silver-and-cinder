package com.kaci.silverandcinder.worldgen.structure;

import com.kaci.silverandcinder.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.JigsawBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

import javax.annotation.Nullable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

final class MineAssembler {
    private static final int ESTIMATE_ERROR = 12;
    private static final int MAIN_COVER = 3;
    private static final int RIM_COVER = 2;
    private static final int RIM_WIDTH = 3;

    private record Open(Node parent, StructureTemplate.StructureBlockInfo jigsaw) {}

    private static final class Node {
        private final SilverMineStructure.Entry entry;
        private final BlockPos position;
        private final Mirror mirror;
        private final Rotation rotation;
        private final BoundingBox box;
        @Nullable
        private final Open from;
        private final int depth;
        private final String pool;
        private ResourceLocation template;
        private ResourceLocation processors;
        private boolean lit;

        private Node(SilverMineStructure.Entry entry, ResourceLocation template, BlockPos position, Mirror mirror, Rotation rotation,
                     BoundingBox box, @Nullable Open from, int depth, String pool) {
            this.entry = entry;
            this.template = template;
            this.position = position;
            this.mirror = mirror;
            this.rotation = rotation;
            this.box = box;
            this.from = from;
            this.depth = depth;
            this.pool = pool;
            this.processors = entry.processors();
            this.lit = entry.lamps() == SilverMineStructure.Lamps.ALWAYS;
        }
    }

    private final Structure.GenerationContext ctx;
    private final SilverMineStructure.Layout layout;
    private final MineTerrain terrain;
    private final MineWood wood;
    private final RandomSource random;
    private final List<Node> nodes = new ArrayList<>();
    private final Map<SilverMineStructure.Entry, Integer> counts = new HashMap<>();
    private final Deque<Open> queue = new ArrayDeque<>();

    MineAssembler(Structure.GenerationContext ctx, SilverMineStructure.Layout layout, MineTerrain terrain, MineWood wood) {
        this.ctx = ctx;
        this.layout = layout;
        this.terrain = terrain;
        this.wood = wood;
        this.random = ctx.random();
    }

    List<SilverMinePiece> assemble(MineSite site, String entrance) {
        SilverMineStructure.Entry entry = pick(pool(entrance), new ArrayList<>());
        if (entry == null) return List.of();
        Mirror mirror = mirrors().get(0);
        Rotation rotation = site.shaft() ? Rotation.getRandom(random) : facing(site.inward());
        ResourceLocation template = entry.variant(random.nextInt(entry.variants()));
        BlockPos anchor = StructureTemplate.transform(entry.anchor().orElse(BlockPos.ZERO), mirror, rotation, BlockPos.ZERO);
        BlockPos position = site.pos().subtract(anchor);
        add(new Node(entry, template, position, mirror, rotation, box(template, position, mirror, rotation), null, 0, entrance));

        fillExits();
        for (String pool : layout.required()) require(pool);
        lightLamps(addSpawners());
        for (SilverMineStructure.Special special : layout.special()) applySpecial(special);
        return nodes.stream().map(this::piece).toList();
    }

    private void fillExits() {
        while (!queue.isEmpty()) {
            Open open = queue.poll();
            String pool = poolOf(open);
            boolean placed = open.parent().depth < layout.size() && attachAny(open, pool);
            if (!placed && !pool.equals(layout.ends())) attachAny(open, layout.ends());
        }
    }

    private static Rotation facing(Direction inward) {
        return switch (inward) {
            case WEST -> Rotation.CLOCKWISE_90;
            case NORTH -> Rotation.CLOCKWISE_180;
            case EAST -> Rotation.COUNTERCLOCKWISE_90;
            default -> Rotation.NONE;
        };
    }

    private List<Mirror> mirrors() {
        return random.nextBoolean() ? List.of(Mirror.NONE, Mirror.FRONT_BACK) : List.of(Mirror.FRONT_BACK, Mirror.NONE);
    }

    private List<SilverMineStructure.Entry> pool(String name) {
        return layout.pools().getOrDefault(name, List.of());
    }

    private static String poolOf(Open open) {
        CompoundTag tag = open.jigsaw().nbt();
        ResourceLocation id = tag == null ? null : ResourceLocation.tryParse(tag.getString("pool"));
        return id == null ? "" : id.getPath();
    }

    @Nullable
    private SilverMineStructure.Entry pick(List<SilverMineStructure.Entry> entries, List<SilverMineStructure.Entry> tried) {
        int total = 0;
        for (SilverMineStructure.Entry e : entries) if (available(e, tried)) total += e.weight();
        if (total == 0) return null;
        int roll = random.nextInt(total);
        for (SilverMineStructure.Entry e : entries) {
            if (!available(e, tried)) continue;
            roll -= e.weight();
            if (roll < 0) return e;
        }
        return null;
    }

    private boolean available(SilverMineStructure.Entry entry, List<SilverMineStructure.Entry> tried) {
        return !tried.contains(entry) && counts.getOrDefault(entry, 0) < entry.max();
    }

    private boolean attachAny(Open open, String pool) {
        List<SilverMineStructure.Entry> entries = pool(pool), tried = new ArrayList<>();
        for (SilverMineStructure.Entry e = pick(entries, tried); e != null; e = pick(entries, tried)) {
            if (attach(open, e, pool)) return true;
            tried.add(e);
        }
        return false;
    }

    private boolean attach(Open open, SilverMineStructure.Entry entry, String pool) {
        List<Integer> variants = new ArrayList<>();
        for (int i = 0; i < entry.variants(); i++) variants.add(i);
        shuffle(variants);
        BlockPos target = open.jigsaw().pos().relative(JigsawBlock.getFrontFacing(open.jigsaw().state()));
        int cover = layout.priority().contains(pool) ? MAIN_COVER : layout.minCover();
        for (int variant : variants) {
            ResourceLocation template = entry.variant(variant);
            for (Mirror mirror : mirrors()) {
                for (Rotation rotation : Rotation.values()) {
                    for (StructureTemplate.StructureBlockInfo jigsaw : jigsaws(template, BlockPos.ZERO, mirror, rotation)) {
                        if (!JigsawBlock.canAttach(open.jigsaw(), jigsaw)) continue;
                        BlockPos position = target.subtract(jigsaw.pos());
                        BoundingBox box = box(template, position, mirror, rotation);
                        if (fits(box, open.parent(), cover)
                                && add(new Node(entry, template, position, mirror, rotation, box, open, open.parent().depth + 1, pool))) return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean add(Node node) {
        nodes.add(node);
        counts.merge(node.entry, 1, Integer::sum);
        List<Open> exits = new ArrayList<>();
        for (StructureTemplate.StructureBlockInfo exit : jigsaws(node.template, node.position, node.mirror, node.rotation)) {
            exits.add(new Open(node, exit));
        }
        shuffle(exits);
        for (Open exit : exits) {
            if (isCompanion(exit) && !attachAny(exit, poolOf(exit))) {
                remove(node);
                return false;
            }
        }
        for (Open exit : exits) {
            String pool = poolOf(exit);
            if (pool.isEmpty() || pool.equals("empty") || isCompanion(exit)) continue;
            if (layout.priority().contains(pool)) queue.addFirst(exit);
            else queue.addLast(exit);
        }
        return true;
    }

    private void remove(Node node) {
        nodes.remove(node);
        counts.merge(node.entry, -1, Integer::sum);
    }

    private static boolean isCompanion(Open exit) {
        return exit.parent().entry.with().filter(poolOf(exit)::equals).isPresent();
    }

    private void require(String pool) {
        Set<Node> parents = new HashSet<>();
        for (Node node : nodes) {
            if (belongs(node, pool)) return;
            if (node.from != null) parents.add(node.from.parent());
        }
        List<Node> leaves = new ArrayList<>();
        for (Node node : nodes) if (!parents.contains(node) && isReplaceable(node)) leaves.add(node);
        shuffle(leaves);
        leaves.sort(Comparator.comparing(node -> !node.pool.equals(layout.ends())));
        for (Node leaf : leaves) {
            remove(leaf);
            if (attachAny(leaf.from, pool)) {
                fillExits();
                return;
            }
            nodes.add(leaf);
            counts.merge(leaf.entry, 1, Integer::sum);
        }
    }

    private boolean isReplaceable(Node node) {
        if (node.from == null || layout.priority().contains(node.pool) || isCompanion(node.from)) return false;
        for (String pool : layout.required()) if (belongs(node, pool)) return false;
        return true;
    }

    private List<Node> addSpawners() {
        SilverMineStructure.Spawners spawners = layout.spawners();
        List<Node> haunted = new ArrayList<>(), candidates = new ArrayList<>();
        for (Node node : nodes) {
            if (belongs(node, spawners.pool())) haunted.add(node);
            else if (node.entry.nest().isPresent()) candidates.add(node);
        }
        shuffle(candidates);
        int wanted = 1 + nodes.size() / spawners.piecesPerSpawner();
        while (haunted.size() < wanted && !candidates.isEmpty()) {
            Node best = null;
            for (Node node : candidates) {
                if (best == null || room(node, haunted) > room(best, haunted)) best = node;
                if (room(best, haunted) >= spawners.spacing()) break;
            }
            candidates.remove(best);
            SilverMineStructure.Nest nest = best.entry.nest().get();
            best.template = SilverMineStructure.numbered(nest.template(), random.nextInt(nest.variants()));
            haunted.add(best);
        }
        return haunted;
    }

    private double room(Node node, List<Node> haunted) {
        return Math.min(distance(node, haunted), distance(node, List.of(nodes.get(0))));
    }

    private void lightLamps(List<Node> haunted) {
        SilverMineStructure.Light light = layout.light();
        List<Node> order = new ArrayList<>(nodes), shining = new ArrayList<>();
        shuffle(order);
        order.sort(Comparator.comparing(node -> node.entry.lamps() != SilverMineStructure.Lamps.PREFERRED));
        int left = 1 + nodes.size() / light.piecesPerLamp();
        for (Node node : order) {
            if (left == 0) return;
            if (node.lit || !hasLamps(node) || distance(node, shining) < light.spacing()
                    || distance(node, haunted) < light.darknessAroundSpawners()) continue;
            node.lit = true;
            shining.add(node);
            left--;
        }
    }

    private boolean hasLamps(Node node) {
        StructureTemplate template = ctx.structureTemplateManager().getOrCreate(node.template);
        for (Holder<Block> lamp : BuiltInRegistries.BLOCK.getTagOrEmpty(ModTags.SILVER_MINE_LAMPS)) {
            for (StructureTemplate.StructureBlockInfo info : template.filterBlocks(BlockPos.ZERO, new StructurePlaceSettings(), lamp.value(), false)) {
                if (info.state().getLightEmission() > 0) return true;
            }
        }
        return false;
    }

    private static double distance(Node node, List<Node> others) {
        double nearest = Double.MAX_VALUE;
        for (Node other : others) nearest = Math.min(nearest, Math.sqrt(node.box.getCenter().distSqr(other.box.getCenter())));
        return nearest;
    }

    private boolean belongs(Node node, String pool) {
        for (SilverMineStructure.Entry e : pool(pool)) if (e.template().equals(node.entry.template())) return true;
        return false;
    }

    private void applySpecial(SilverMineStructure.Special special) {
        if (random.nextFloat() >= special.chance()) return;
        List<Node> matching = new ArrayList<>();
        for (Node node : nodes) if (belongs(node, special.pool())) matching.add(node);
        if (!matching.isEmpty()) matching.get(random.nextInt(matching.size())).processors = special.processors();
    }

    private boolean fits(BoundingBox box, Node parent, int cover) {
        int x = ctx.chunkPos().getMiddleBlockX(), z = ctx.chunkPos().getMiddleBlockZ(), max = layout.maxDistance();
        if (box.minX() < x - max || box.maxX() > x + max || box.minZ() < z - max || box.maxZ() > z + max) return false;
        if (box.minY() < ctx.heightAccessor().getMinBuildHeight() + 8) return false;
        Node grandparent = parent.from == null ? null : parent.from.parent();
        BoundingBox roomy = box.inflatedBy(1);
        for (Node other : nodes) {
            boolean related = other == parent || other == grandparent || other.from != null && other.from.parent() == parent;
            if ((related ? box : roomy).intersects(other.box)) return false;
        }
        return covered(box, cover);
    }

    private boolean covered(BoundingBox box, int cover) {
        int roof = box.maxY() + cover;
        int middle = terrain.estimate((box.minX() + box.maxX()) / 2, (box.minZ() + box.maxZ()) / 2);
        return middle >= roof - ESTIMATE_ERROR && terrain.rises(box, roof)
                && terrain.rises(box.inflatedBy(RIM_WIDTH), box.maxY() + RIM_COVER);
    }

    private List<StructureTemplate.StructureBlockInfo> jigsaws(ResourceLocation template, BlockPos position, Mirror mirror, Rotation rotation) {
        List<StructureTemplate.StructureBlockInfo> placed = new ArrayList<>();
        for (StructureTemplate.StructureBlockInfo info : ctx.structureTemplateManager().getOrCreate(template)
                .filterBlocks(BlockPos.ZERO, new StructurePlaceSettings(), Blocks.JIGSAW, false)) {
            placed.add(new StructureTemplate.StructureBlockInfo(transform(info.pos(), position, mirror, rotation),
                    info.state().mirror(mirror).rotate(rotation), info.nbt()));
        }
        return placed;
    }

    private static BlockPos transform(BlockPos local, BlockPos position, Mirror mirror, Rotation rotation) {
        return StructureTemplate.transform(local, mirror, rotation, BlockPos.ZERO).offset(position);
    }

    private BoundingBox box(ResourceLocation template, BlockPos position, Mirror mirror, Rotation rotation) {
        return ctx.structureTemplateManager().getOrCreate(template)
                .getBoundingBox(new StructurePlaceSettings().setMirror(mirror).setRotation(rotation), position);
    }

    private SilverMinePiece piece(Node node) {
        BoundingBox yard = node.entry.yard().map(y -> BoundingBox.fromCorners(
                transform(new BlockPos(y.minX(), y.minY(), y.minZ()), node.position, node.mirror, node.rotation),
                transform(new BlockPos(y.maxX(), y.maxY(), y.maxZ()), node.position, node.mirror, node.rotation))).orElse(null);
        return new SilverMinePiece(ctx.structureTemplateManager(), node.template, node.processors, node.position,
                node.mirror, node.rotation, wood, node.lit, node.box, yard);
    }

    private void shuffle(List<?> list) {
        for (int i = list.size() - 1; i > 0; i--) Collections.swap(list, i, random.nextInt(i + 1));
    }
}

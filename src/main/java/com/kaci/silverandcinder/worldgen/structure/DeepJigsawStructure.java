package com.kaci.silverandcinder.worldgen.structure;

import net.minecraft.world.level.levelgen.structure.pools.DimensionPadding;
import net.minecraft.world.level.levelgen.structure.pools.alias.PoolAliasLookup;
import net.minecraft.world.level.levelgen.structure.templatesystem.LiquidSettings;

import com.kaci.silverandcinder.ModStructures;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.WorldGenerationContext;
import net.minecraft.world.level.levelgen.heightproviders.HeightProvider;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pools.JigsawPlacement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;

import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePiecesBuilder;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;

import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.structure.PoolElementStructurePiece;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool.Projection;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorList;
import net.minecraft.core.registries.Registries;

import net.minecraft.util.RandomSource;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Optional;

public class DeepJigsawStructure extends Structure {

    public static final MapCodec<DeepJigsawStructure> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
            settingsCodec(i),
            StructureTemplatePool.CODEC.fieldOf("start_pool").forGetter(s -> s.startPool),
            Codec.intRange(0, 20).fieldOf("size").forGetter(s -> s.size),
            HeightProvider.CODEC.fieldOf("start_height").forGetter(s -> s.startHeight),
            Heightmap.Types.CODEC.optionalFieldOf("project_start_to_heightmap").forGetter(s -> s.projectToHeightmap),
            Codec.intRange(1, 128).fieldOf("max_distance_from_center").forGetter(s -> s.maxDistance),
            Codec.BOOL.optionalFieldOf("prune_floating", false).forGetter(s -> s.pruneFloating),
            ConditionalPiece.CODEC.optionalFieldOf("conditional_piece").forGetter(s -> s.conditional),
            SpecialPiece.CODEC.listOf().optionalFieldOf("special_pieces", List.of()).forGetter(s -> s.special),
            com.kaci.silverandcinder.worldgen.ConfigEnabledFilter.Option.CODEC.optionalFieldOf("config_option").forGetter(s -> s.configOption)
    ).apply(i, DeepJigsawStructure::new));

    public record SpecialPiece(float chance, List<String> pieces, ResourceLocation processors, int minCover,
                               Optional<ResourceLocation> template) {
        public static final Codec<SpecialPiece> CODEC = RecordCodecBuilder.create(i -> i.group(
                Codec.floatRange(0f, 1f).fieldOf("chance").forGetter(SpecialPiece::chance),
                Codec.STRING.listOf().fieldOf("pieces").forGetter(SpecialPiece::pieces),
                ResourceLocation.CODEC.fieldOf("processors").forGetter(SpecialPiece::processors),
                Codec.intRange(0, 32).optionalFieldOf("min_cover", 2).forGetter(SpecialPiece::minCover),
                ResourceLocation.CODEC.optionalFieldOf("template").forGetter(SpecialPiece::template)
        ).apply(i, SpecialPiece::new));
    }

    public record ConditionalPiece(String piece, ResourceLocation replacement, ResourceLocation replacementProcessors,
                                   List<String> requiresAny, int baseCount, String bonusPiece, int bonusThreshold, int bonusCount) {
        public static final Codec<ConditionalPiece> CODEC = RecordCodecBuilder.create(i -> i.group(
                Codec.STRING.fieldOf("piece").forGetter(ConditionalPiece::piece),
                ResourceLocation.CODEC.fieldOf("replacement").forGetter(ConditionalPiece::replacement),
                ResourceLocation.CODEC.fieldOf("replacement_processors").forGetter(ConditionalPiece::replacementProcessors),
                Codec.STRING.listOf().fieldOf("requires_any").forGetter(ConditionalPiece::requiresAny),
                Codec.intRange(0, 64).optionalFieldOf("base_count", 1).forGetter(ConditionalPiece::baseCount),
                Codec.STRING.optionalFieldOf("bonus_piece", "").forGetter(ConditionalPiece::bonusPiece),
                Codec.intRange(1, 64).optionalFieldOf("bonus_threshold", 64).forGetter(ConditionalPiece::bonusThreshold),
                Codec.intRange(0, 64).optionalFieldOf("bonus_count", 0).forGetter(ConditionalPiece::bonusCount)
        ).apply(i, ConditionalPiece::new));
    }

    private final Holder<StructureTemplatePool> startPool;
    private final int size;
    private final HeightProvider startHeight;
    private final Optional<Heightmap.Types> projectToHeightmap;
    private final int maxDistance;
    private final boolean pruneFloating;
    private final Optional<ConditionalPiece> conditional;
    private final List<SpecialPiece> special;
    private final Optional<com.kaci.silverandcinder.worldgen.ConfigEnabledFilter.Option> configOption;

    public DeepJigsawStructure(StructureSettings settings, Holder<StructureTemplatePool> startPool, int size,
                               HeightProvider startHeight, Optional<Heightmap.Types> projectToHeightmap, int maxDistance,
                               boolean pruneFloating, Optional<ConditionalPiece> conditional, List<SpecialPiece> special,
                               Optional<com.kaci.silverandcinder.worldgen.ConfigEnabledFilter.Option> configOption) {
        super(settings);
        this.startPool = startPool;
        this.size = size;
        this.startHeight = startHeight;
        this.projectToHeightmap = projectToHeightmap;
        this.maxDistance = maxDistance;
        this.pruneFloating = pruneFloating;
        this.conditional = conditional;
        this.special = special;
        this.configOption = configOption;
    }

    @Override
    public Optional<GenerationStub> findGenerationPoint(GenerationContext ctx) {
        if (configOption.isPresent() && !configOption.get().enabled()) return Optional.empty();
        ChunkPos cp = ctx.chunkPos();
        int y = startHeight.sample(ctx.random(), new WorldGenerationContext(ctx.chunkGenerator(), ctx.heightAccessor()));
        BlockPos start = new BlockPos(cp.getMinBlockX(), y, cp.getMinBlockZ());
        Optional<GenerationStub> stub = JigsawPlacement.addPieces(ctx, startPool, Optional.empty(), size, start,
                false, projectToHeightmap, maxDistance, PoolAliasLookup.EMPTY, DimensionPadding.ZERO,
                LiquidSettings.APPLY_WATERLOGGING);
        if (!pruneFloating && conditional.isEmpty() && special.isEmpty()) return stub;

        return stub.map(s -> new GenerationStub(s.position(), builder -> {
            List<StructurePiece> pieces = s.getPiecesBuilder().build().pieces();
            if (pruneFloating) pieces = prune(ctx, pieces);
            if (conditional.isPresent()) pieces = applyConditional(ctx, pieces, conditional.get());
            for (int k = 0; k < special.size(); k++) pieces = applySpecial(ctx, pieces, special.get(k), k);
            for (StructurePiece p : pieces) builder.addPiece(p);
        }));
    }

    private static String templateName(StructurePiece piece) {
        if (!(piece instanceof PoolElementStructurePiece pe)) return "";
        String t = pe.getElement().toString();
        int a = t.indexOf("Left[");
        if (a < 0) return t;
        int b = t.indexOf(']', a);
        return b < 0 ? t : t.substring(a + 5, b);
    }

    private static List<StructurePiece> applySpecial(GenerationContext ctx, List<StructurePiece> pieces, SpecialPiece sp, int salt) {
        RandomSource rnd = RandomSource.create(ctx.seed() ^ (ctx.chunkPos().toLong() * 0x9E3779B97F4A7C15L) ^ (salt * 0x632BE59BD9B4E019L));
        if (rnd.nextFloat() >= sp.chance()) return pieces;

        List<Integer> covered = new ArrayList<>(), any = new ArrayList<>();
        for (int i = 0; i < pieces.size(); i++) {
            String n = templateName(pieces.get(i));
            boolean match = false;
            for (String pre : sp.pieces()) if (n.startsWith(pre)) { match = true; break; }
            if (!match || !(pieces.get(i) instanceof PoolElementStructurePiece)) continue;
            any.add(i);
            BoundingBox b = pieces.get(i).getBoundingBox();
            int[][] cols = {{b.minX(), b.minZ()}, {b.maxX(), b.minZ()}, {b.minX(), b.maxZ()}, {b.maxX(), b.maxZ()},
                    {(b.minX() + b.maxX()) / 2, (b.minZ() + b.maxZ()) / 2}};
            boolean ok = true;
            for (int[] c : cols) {
                int h = ctx.chunkGenerator().getBaseHeight(c[0], c[1], Heightmap.Types.OCEAN_FLOOR_WG,
                        ctx.heightAccessor(), ctx.randomState());
                if (h < b.maxY() + 1 + sp.minCover()) { ok = false; break; }
            }
            if (ok) covered.add(i);
        }
        List<Integer> pool = covered.isEmpty() ? any : covered;
        if (pool.isEmpty()) return pieces;

        int idx = pool.get(rnd.nextInt(pool.size()));
        PoolElementStructurePiece pe = (PoolElementStructurePiece) pieces.get(idx);
        Holder<StructureProcessorList> processors = ctx.registryAccess().registryOrThrow(Registries.PROCESSOR_LIST)
                .getHolderOrThrow(ResourceKey.create(Registries.PROCESSOR_LIST, sp.processors()));
        String tpl = sp.template().map(ResourceLocation::toString).orElse(templateName(pe));
        StructurePoolElement repl = StructurePoolElement.single(tpl, processors).apply(Projection.RIGID);
        List<StructurePiece> out = new ArrayList<>(pieces);
        out.set(idx, new PoolElementStructurePiece(ctx.structureTemplateManager(), repl, pe.getPosition(),
                pe.getGroundLevelDelta(), pe.getRotation(), pe.getBoundingBox(), LiquidSettings.APPLY_WATERLOGGING));
        return out;
    }

    private static List<StructurePiece> applyConditional(GenerationContext ctx, List<StructurePiece> pieces, ConditionalPiece c) {
        boolean satisfied = false;
        int bonusPieces = 0;
        for (StructurePiece p : pieces) {
            String n = templateName(p);
            for (String req : c.requiresAny()) if (n.startsWith(req)) { satisfied = true; break; }
            if (!c.bonusPiece().isEmpty() && n.startsWith(c.bonusPiece())) bonusPieces++;
        }
        int allowed = !satisfied ? 0 : c.baseCount() + (bonusPieces >= c.bonusThreshold() ? c.bonusCount() : 0);

        Holder<StructureProcessorList> processors = null;
        List<StructurePiece> out = new ArrayList<>(pieces.size());
        int kept = 0;
        for (StructurePiece p : pieces) {
            if (p instanceof PoolElementStructurePiece pe && templateName(p).equals(c.piece())) {
                if (kept < allowed) { kept++; out.add(p); continue; }
                if (processors == null) {
                    processors = ctx.registryAccess().registryOrThrow(Registries.PROCESSOR_LIST)
                            .getHolderOrThrow(ResourceKey.create(Registries.PROCESSOR_LIST, c.replacementProcessors()));
                }
                StructurePoolElement repl = StructurePoolElement.single(c.replacement().toString(), processors)
                        .apply(Projection.RIGID);
                out.add(new PoolElementStructurePiece(ctx.structureTemplateManager(), repl, pe.getPosition(),
                        pe.getGroundLevelDelta(), pe.getRotation(), pe.getBoundingBox(), LiquidSettings.APPLY_WATERLOGGING));
            } else {
                out.add(p);
            }
        }
        return out;
    }

    private static List<StructurePiece> prune(GenerationContext ctx, List<StructurePiece> pieces) {
        if (pieces.isEmpty()) return pieces;
        Long2IntOpenHashMap cache = new Long2IntOpenHashMap();
        boolean[] floating = new boolean[pieces.size()];
        for (int i = 1; i < pieces.size(); i++) {
            BoundingBox b = pieces.get(i).getBoundingBox();
            int[][] cols = {{b.minX(), b.minZ()}, {b.maxX(), b.minZ()}, {b.minX(), b.maxZ()}, {b.maxX(), b.maxZ()},
                    {(b.minX() + b.maxX()) / 2, (b.minZ() + b.maxZ()) / 2}};
            int inAir = 0;
            for (int[] c : cols) {
                long key = ((long) c[0] << 32) ^ (c[1] & 0xffffffffL);
                int h;
                if (cache.containsKey(key)) h = cache.get(key);
                else {
                    h = ctx.chunkGenerator().getBaseHeight(c[0], c[1], Heightmap.Types.OCEAN_FLOOR_WG,
                            ctx.heightAccessor(), ctx.randomState());
                    cache.put(key, h);
                }
                if (h <= b.minY()) inAir++;
            }
            floating[i] = inAir >= 4;
        }
        boolean[] keep = new boolean[pieces.size()];
        Deque<Integer> queue = new ArrayDeque<>();
        keep[0] = true;
        queue.add(0);
        while (!queue.isEmpty()) {
            BoundingBox cur = pieces.get(queue.poll()).getBoundingBox().inflatedBy(1);
            for (int j = 0; j < pieces.size(); j++) {
                if (keep[j] || floating[j]) continue;
                if (cur.intersects(pieces.get(j).getBoundingBox())) {
                    keep[j] = true;
                    queue.add(j);
                }
            }
        }
        List<StructurePiece> out = new ArrayList<>();
        for (int i = 0; i < pieces.size(); i++) if (keep[i]) out.add(pieces.get(i));
        return out;
    }

    @Override
    public StructureType<?> type() {
        return ModStructures.DEEP_JIGSAW.get();
    }
}

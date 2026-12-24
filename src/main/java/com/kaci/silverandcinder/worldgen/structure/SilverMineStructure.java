package com.kaci.silverandcinder.worldgen.structure;

import com.kaci.silverandcinder.ModStructures;
import com.kaci.silverandcinder.ModTags;
import com.kaci.silverandcinder.worldgen.ConfigEnabledFilter;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class SilverMineStructure extends Structure {
    public static final MapCodec<SilverMineStructure> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
            settingsCodec(i),
            Layout.CODEC.fieldOf("layout").forGetter(s -> s.layout),
            ConfigEnabledFilter.Option.CODEC.optionalFieldOf("config_option").forGetter(s -> s.configOption)
    ).apply(i, SilverMineStructure::new));

    public enum Lamps implements StringRepresentable {
        RANDOM("random"),
        PREFERRED("preferred"),
        ALWAYS("always");

        public static final Codec<Lamps> CODEC = StringRepresentable.fromEnum(Lamps::values);

        private final String name;

        Lamps(String name) {
            this.name = name;
        }

        @Override
        public String getSerializedName() {
            return name;
        }
    }

    public record Nest(ResourceLocation template, int variants) {
        public static final Codec<Nest> CODEC = RecordCodecBuilder.create(i -> i.group(
                ResourceLocation.CODEC.fieldOf("template").forGetter(Nest::template),
                Codec.intRange(1, 32).optionalFieldOf("variants", 1).forGetter(Nest::variants)
        ).apply(i, Nest::new));
    }

    public record Entry(ResourceLocation template, int variants, int weight, int max, ResourceLocation processors,
                        Optional<BlockPos> anchor, Optional<BoundingBox> yard, Optional<String> with,
                        Optional<Nest> nest, Lamps lamps) {
        public static final Codec<Entry> CODEC = RecordCodecBuilder.create(i -> i.group(
                ResourceLocation.CODEC.fieldOf("template").forGetter(Entry::template),
                Codec.intRange(1, 32).optionalFieldOf("variants", 1).forGetter(Entry::variants),
                Codec.intRange(1, 1000).optionalFieldOf("weight", 1).forGetter(Entry::weight),
                Codec.intRange(1, 1000).optionalFieldOf("max", 1000).forGetter(Entry::max),
                ResourceLocation.CODEC.fieldOf("processors").forGetter(Entry::processors),
                BlockPos.CODEC.optionalFieldOf("anchor").forGetter(Entry::anchor),
                BoundingBox.CODEC.optionalFieldOf("yard").forGetter(Entry::yard),
                Codec.STRING.optionalFieldOf("with").forGetter(Entry::with),
                Nest.CODEC.optionalFieldOf("nest").forGetter(Entry::nest),
                Lamps.CODEC.optionalFieldOf("lamps", Lamps.RANDOM).forGetter(Entry::lamps)
        ).apply(i, Entry::new));

        ResourceLocation variant(int index) {
            return numbered(template, index);
        }
    }

    public record Special(float chance, String pool, ResourceLocation processors) {
        public static final Codec<Special> CODEC = RecordCodecBuilder.create(i -> i.group(
                Codec.floatRange(0f, 1f).fieldOf("chance").forGetter(Special::chance),
                Codec.STRING.fieldOf("pool").forGetter(Special::pool),
                ResourceLocation.CODEC.fieldOf("processors").forGetter(Special::processors)
        ).apply(i, Special::new));
    }

    public record Spawners(String pool, int piecesPerSpawner, int spacing) {
        public static final Codec<Spawners> CODEC = RecordCodecBuilder.create(i -> i.group(
                Codec.STRING.fieldOf("pool").forGetter(Spawners::pool),
                Codec.intRange(1, 1000).fieldOf("pieces_per_spawner").forGetter(Spawners::piecesPerSpawner),
                Codec.intRange(0, 128).fieldOf("spacing").forGetter(Spawners::spacing)
        ).apply(i, Spawners::new));
    }

    public record Light(int piecesPerLamp, int spacing, int darknessAroundSpawners) {
        public static final Codec<Light> CODEC = RecordCodecBuilder.create(i -> i.group(
                Codec.intRange(1, 1000).fieldOf("pieces_per_lamp").forGetter(Light::piecesPerLamp),
                Codec.intRange(0, 128).fieldOf("spacing").forGetter(Light::spacing),
                Codec.intRange(0, 128).fieldOf("darkness_around_spawners").forGetter(Light::darknessAroundSpawners)
        ).apply(i, Light::new));
    }

    public record Layout(String woodEntrance, String stoneEntrance, String shaftEntrance, List<String> priority, String ends,
                         List<String> required, List<Special> special, Spawners spawners, Light light, int size,
                         int maxDistance, int minCover, int minPieces, Map<String, List<Entry>> pools) {
        public static final Codec<Layout> CODEC = RecordCodecBuilder.create(i -> i.group(
                Codec.STRING.fieldOf("wood_entrance").forGetter(Layout::woodEntrance),
                Codec.STRING.fieldOf("stone_entrance").forGetter(Layout::stoneEntrance),
                Codec.STRING.fieldOf("shaft_entrance").forGetter(Layout::shaftEntrance),
                Codec.STRING.listOf().optionalFieldOf("priority", List.of()).forGetter(Layout::priority),
                Codec.STRING.fieldOf("ends").forGetter(Layout::ends),
                Codec.STRING.listOf().optionalFieldOf("required", List.of()).forGetter(Layout::required),
                Special.CODEC.listOf().optionalFieldOf("special", List.of()).forGetter(Layout::special),
                Spawners.CODEC.fieldOf("spawners").forGetter(Layout::spawners),
                Light.CODEC.fieldOf("light").forGetter(Layout::light),
                Codec.intRange(1, 32).fieldOf("size").forGetter(Layout::size),
                Codec.intRange(16, 116).fieldOf("max_distance_from_center").forGetter(Layout::maxDistance),
                Codec.intRange(0, 32).fieldOf("min_cover").forGetter(Layout::minCover),
                Codec.intRange(1, 64).optionalFieldOf("min_pieces", 8).forGetter(Layout::minPieces),
                Codec.unboundedMap(Codec.STRING, Entry.CODEC.listOf()).fieldOf("pools").forGetter(Layout::pools)
        ).apply(i, Layout::new));
    }

    private final Layout layout;
    private final Optional<ConfigEnabledFilter.Option> configOption;

    public SilverMineStructure(StructureSettings settings, Layout layout, Optional<ConfigEnabledFilter.Option> configOption) {
        super(settings);
        this.layout = layout;
        this.configOption = configOption;
    }

    @Override
    public Optional<GenerationStub> findGenerationPoint(GenerationContext ctx) {
        if (configOption.isPresent() && !configOption.get().enabled()) return Optional.empty();
        int x = ctx.chunkPos().getMiddleBlockX(), z = ctx.chunkPos().getMiddleBlockZ();
        MineTerrain terrain = new MineTerrain(ctx);
        BlockPos center = new BlockPos(x, terrain.estimate(x, z) + 1, z);
        Holder<Biome> centerBiome = biome(ctx, center);
        if (!ctx.validBiome().test(centerBiome)) return Optional.empty();
        return Optional.of(new GenerationStub(center, builder -> {
            List<SilverMinePiece> pieces = new ArrayList<>();
            MineSite.find(terrain, x, z, ctx.random(), site -> {
                Holder<Biome> siteBiome = biome(ctx, site.pos().above());
                boolean stone = centerBiome.is(ModTags.SILVER_MINE_STONE_ENTRANCE) || siteBiome.is(ModTags.SILVER_MINE_STONE_ENTRANCE);
                String entrance = site.shaft() ? layout.shaftEntrance() : stone ? layout.stoneEntrance() : layout.woodEntrance();
                List<SilverMinePiece> mine = new MineAssembler(ctx, layout, terrain, MineWood.of(siteBiome)).assemble(site, entrance);
                if (mine.size() < layout.minPieces()) return false;
                pieces.addAll(mine);
                return true;
            });
            pieces.forEach(builder::addPiece);
        }));
    }

    static ResourceLocation numbered(ResourceLocation template, int index) {
        return template.withSuffix("_" + (index + 1));
    }

    private static Holder<Biome> biome(GenerationContext ctx, BlockPos pos) {
        return ctx.biomeSource().getNoiseBiome(QuartPos.fromBlock(pos.getX()), QuartPos.fromBlock(pos.getY()),
                QuartPos.fromBlock(pos.getZ()), ctx.randomState().sampler());
    }

    @Override
    public StructureType<?> type() {
        return ModStructures.SILVER_MINE.get();
    }
}

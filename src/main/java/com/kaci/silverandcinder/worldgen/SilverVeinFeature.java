package com.kaci.silverandcinder.worldgen;

import com.kaci.silverandcinder.ModBlocks;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public class SilverVeinFeature extends Feature<NoneFeatureConfiguration> {
    private static final int VEIN_RARITY = 30;
    private static final double ORE_CHANCE = 0.20;
    private static final double RAW_BLOCK_CHANCE = 0.02;
    private static final int MIN_Y = -50;
    private static final int MAX_Y = 40;

    private static final int MIN_HALF_LENGTH = 18;
    private static final int EXTRA_HALF_LENGTH = 9;
    private static final float MIN_RADIUS = 2.0f;

    private static final int SEARCH_RADIUS = 2;
    private static final long SALT = 0x5117E2_A1L;

    public SilverVeinFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> ctx) {
        WorldGenLevel level = ctx.level();
        int chunkX = SectionPos.blockToSectionCoord(ctx.origin().getX());
        int chunkZ = SectionPos.blockToSectionCoord(ctx.origin().getZ());
        long worldSeed = level.getSeed();
        boolean placedOre = false;

        for (int sx = chunkX - SEARCH_RADIUS; sx <= chunkX + SEARCH_RADIUS; sx++) {
            for (int sz = chunkZ - SEARCH_RADIUS; sz <= chunkZ + SEARCH_RADIUS; sz++) {
                RandomSource random = RandomSource.create(worldSeed ^ SALT
                        ^ (sx * 341873128712L) ^ (sz * 132897987541L));
                if (random.nextInt(VEIN_RARITY) != 0) continue;

                placedOre |= generateVein(level, random, sx, sz, chunkX, chunkZ);
            }
        }
        return placedOre;
    }

    private boolean generateVein(WorldGenLevel level, RandomSource random,
                                 int startChunkX, int startChunkZ, int chunkX, int chunkZ) {
        long veinSeed = random.nextLong();
        double startX = SectionPos.sectionToBlockCoord(startChunkX) + random.nextInt(16) + 0.5;
        double startZ = SectionPos.sectionToBlockCoord(startChunkZ) + random.nextInt(16) + 0.5;
        double startY = MIN_Y + random.nextInt(MAX_Y - MIN_Y + 1) + 0.5;

        float yaw = random.nextFloat() * Mth.TWO_PI;
        float pitch = (random.nextFloat() - 0.5f) * 1.0f;
        int halfLength = MIN_HALF_LENGTH + random.nextInt(EXTRA_HALF_LENGTH);
        float maxRadius = MIN_RADIUS + random.nextFloat();

        int minX = SectionPos.sectionToBlockCoord(chunkX), maxX = minX + 15;
        int minZ = SectionPos.sectionToBlockCoord(chunkZ), maxZ = minZ + 15;

        LongSet visited = new LongOpenHashSet();
        boolean placedOre = false;

        for (int side = 0; side < 2; side++) {
            double x = startX, y = startY, z = startZ;
            float dirYaw = side == 0 ? yaw : yaw + Mth.PI;
            float dirPitch = side == 0 ? pitch : -pitch;

            for (int step = 0; step <= halfLength; step++) {
                float t = 1.0f - step / (float) (halfLength + 1);
                float radius = 1.0f + (maxRadius - 1.0f) * t;

                if (x + radius + 1 >= minX && x - radius - 1 <= maxX
                        && z + radius + 1 >= minZ && z - radius - 1 <= maxZ) {
                    placedOre |= placeBlob(level, veinSeed, x, y, z, radius, visited, minX, maxX, minZ, maxZ);
                }

                x += Mth.cos(dirPitch) * Mth.cos(dirYaw);
                y += Mth.sin(dirPitch);
                z += Mth.cos(dirPitch) * Mth.sin(dirYaw);
                dirYaw += (random.nextFloat() - 0.5f) * 0.5f;
                dirPitch = Mth.clamp(dirPitch + (random.nextFloat() - 0.5f) * 0.3f, -0.7f, 0.7f);
            }
        }
        return placedOre;
    }

    private boolean placeBlob(WorldGenLevel level, long veinSeed, double cx, double cy, double cz, float radius,
                              LongSet visited, int minX, int maxX, int minZ, int maxZ) {
        boolean placedOre = false;
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        int x0 = Math.max(Mth.floor(cx - radius - 0.25f), minX), x1 = Math.min(Mth.floor(cx + radius + 0.25f), maxX);
        int z0 = Math.max(Mth.floor(cz - radius - 0.25f), minZ), z1 = Math.min(Mth.floor(cz + radius + 0.25f), maxZ);
        int y0 = Mth.floor(cy - radius - 0.25f), y1 = Mth.floor(cy + radius + 0.25f);

        for (int bx = x0; bx <= x1; bx++) {
            for (int by = y0; by <= y1; by++) {
                for (int bz = z0; bz <= z1; bz++) {
                    double dx = bx + 0.5 - cx, dy = by + 0.5 - cy, dz = bz + 0.5 - cz;
                    float r = radius + (hash01(veinSeed, bx, by, bz, 1) - 0.5f) * 0.5f;
                    if (dx * dx + dy * dy + dz * dz > r * r) continue;

                    pos.set(bx, by, bz);
                    if (!visited.add(pos.asLong())) continue;
                    if (!level.ensureCanWrite(pos)) continue;

                    BlockState existing = level.getBlockState(pos);
                    boolean stone = existing.is(BlockTags.STONE_ORE_REPLACEABLES);
                    boolean deepslate = existing.is(BlockTags.DEEPSLATE_ORE_REPLACEABLES);
                    if (!stone && !deepslate) continue;

                    float roll = hash01(veinSeed, bx, by, bz, 2);
                    double rawChance = RAW_BLOCK_CHANCE;
                    double oreChance = ORE_CHANCE;
                    BlockState state;
                    if (roll < rawChance) {
                        state = ModBlocks.RAW_SILVER_BLOCK.get().defaultBlockState();
                        placedOre = true;
                    } else if (roll < rawChance + oreChance) {
                        state = (deepslate ? ModBlocks.DEEPSLATE_SILVER_ORE : ModBlocks.SILVER_ORE)
                                .get().defaultBlockState();
                        placedOre = true;
                    } else {
                        state = deepslate ? Blocks.TUFF.defaultBlockState() : ModBlocks.ARGENTITE.get().defaultBlockState();
                    }
                    level.setBlock(pos, state, 2);
                }
            }
        }
        return placedOre;
    }

    private static float hash01(long seed, int x, int y, int z, int salt) {
        long h = Mth.getSeed(x, y, z) ^ seed ^ (salt * 0x9E3779B97F4A7C15L);
        h ^= h >>> 33;
        h *= 0xFF51AFD7ED558CCDL;
        h ^= h >>> 33;
        h *= 0xC4CEB9FE1A85EC53L;
        h ^= h >>> 33;
        return (h >>> 40) / (float) (1L << 24);
    }
}

package com.kaci.silverandcinder.worldgen.structure;

import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import net.minecraft.util.Mth;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.NoiseRouter;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;

import java.util.Arrays;

final class MineTerrain {
    private static final int UNKNOWN = Integer.MIN_VALUE;
    private static final int GRID = 4;
    private static final int CELL_HEIGHT = 8;
    private static final int CELLS_ABOVE = 5;
    private static final double BLOCKS_PER_DEPTH = 128.0;

    private final Structure.GenerationContext ctx;
    private final NoiseRouter router;
    private final int lowestCell;
    private final int cells;
    private final Long2IntOpenHashMap estimated = heights();
    private final Long2IntOpenHashMap interpolated = heights();
    private final Long2IntOpenHashMap exact = heights();
    private final Long2ObjectOpenHashMap<double[]> corners = new Long2ObjectOpenHashMap<>();

    MineTerrain(Structure.GenerationContext ctx) {
        this.ctx = ctx;
        router = ctx.randomState().router();
        lowestCell = Math.floorDiv(ctx.heightAccessor().getMinBuildHeight(), CELL_HEIGHT);
        cells = ctx.heightAccessor().getHeight() / CELL_HEIGHT + 1;
    }

    private static Long2IntOpenHashMap heights() {
        Long2IntOpenHashMap map = new Long2IntOpenHashMap();
        map.defaultReturnValue(UNKNOWN);
        return map;
    }

    int estimate(int x, int z) {
        long key = ChunkPos.asLong(x, z);
        int top = estimated.get(key);
        if (top == UNKNOWN) {
            top = Mth.floor(sample(router.depth(), x, 0, z) * BLOCKS_PER_DEPTH);
            estimated.put(key, top);
        }
        return top;
    }

    int top(int x, int z) {
        long key = ChunkPos.asLong(x, z);
        int top = exact.get(key);
        if (top == UNKNOWN) {
            top = height(x, z, Heightmap.Types.OCEAN_FLOOR_WG);
            exact.put(key, top);
        }
        return top;
    }

    boolean isWet(int x, int z) {
        return height(x, z, Heightmap.Types.WORLD_SURFACE_WG) > top(x, z);
    }

    boolean rises(BoundingBox box, int height) {
        int minX = Math.floorDiv(box.minX(), GRID) * GRID, minZ = Math.floorDiv(box.minZ(), GRID) * GRID;
        for (int x = minX; x < box.maxX() + GRID; x += GRID) {
            for (int z = minZ; z < box.maxZ() + GRID; z += GRID) {
                if (quickTop(x, z) < height) return false;
            }
        }
        return true;
    }

    int quickTop(int x, int z) {
        long key = ChunkPos.asLong(x, z);
        int top = interpolated.get(key);
        if (top == UNKNOWN) {
            top = interpolate(x, z);
            interpolated.put(key, top);
        }
        return top;
    }

    private int interpolate(int x, int z) {
        int west = Math.floorDiv(x, GRID) * GRID, north = Math.floorDiv(z, GRID) * GRID;
        double dx = (double) (x - west) / GRID, dz = (double) (z - north) / GRID;
        int cell = Math.min(Math.floorDiv(estimate(x, z), CELL_HEIGHT) - lowestCell + CELLS_ABOVE, cells - 1);
        double above = density(west, north, dx, dz, cell);
        while (cell-- > 0) {
            double here = density(west, north, dx, dz, cell);
            for (int y = CELL_HEIGHT - 1; y >= 0; y--) {
                if (Mth.lerp((double) y / CELL_HEIGHT, here, above) > 0) return (lowestCell + cell) * CELL_HEIGHT + y;
            }
            above = here;
        }
        return ctx.heightAccessor().getMinBuildHeight();
    }

    private double density(int west, int north, double dx, double dz, int cell) {
        double nearWest = corner(west, north, cell);
        double nearEast = dx == 0 ? nearWest : corner(west + GRID, north, cell);
        if (dz == 0) return Mth.lerp(dx, nearWest, nearEast);
        double farWest = corner(west, north + GRID, cell);
        double farEast = dx == 0 ? farWest : corner(west + GRID, north + GRID, cell);
        return Mth.lerp2(dx, dz, nearWest, nearEast, farWest, farEast);
    }

    private double corner(int x, int z, int cell) {
        double[] column = corners.computeIfAbsent(ChunkPos.asLong(x, z), key -> {
            double[] empty = new double[cells];
            Arrays.fill(empty, Double.NaN);
            return empty;
        });
        if (Double.isNaN(column[cell])) column[cell] = sample(router.finalDensity(), x, (lowestCell + cell) * CELL_HEIGHT, z);
        return column[cell];
    }

    private static double sample(DensityFunction function, int x, int y, int z) {
        return function.compute(new DensityFunction.SinglePointContext(x, y, z));
    }

    private int height(int x, int z, Heightmap.Types type) {
        return ctx.chunkGenerator().getBaseHeight(x, z, type, ctx.heightAccessor(), ctx.randomState()) - 1;
    }
}

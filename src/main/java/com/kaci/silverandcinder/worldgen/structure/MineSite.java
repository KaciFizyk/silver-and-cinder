package com.kaci.silverandcinder.worldgen.structure;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.IntBinaryOperator;
import java.util.function.Predicate;

record MineSite(BlockPos pos, Direction inward, boolean shaft) {
    private static final int STEP = 4;
    private static final int ADIT_RANGE = 48;
    private static final int SHAFT_RANGE = 12;
    private static final int WIDE_SHAFT_RANGE = 40;
    private static final int PORTAL_HEIGHT = 5;
    private static final int SHAFT_TRIES = 3;
    private static final float SHAFT_CHANCE = 0.6F;
    private static final int ADIT_TRIES = 8;

    private record Candidate(int x, int z, Direction inward, double score) {}

    static boolean find(MineTerrain terrain, int centerX, int centerZ, RandomSource random, Predicate<MineSite> accept) {
        return random.nextFloat() < SHAFT_CHANCE && findShaft(terrain, centerX, centerZ, SHAFT_RANGE, accept)
                || findAdit(terrain, centerX, centerZ, random, accept)
                || findShaft(terrain, centerX, centerZ, WIDE_SHAFT_RANGE, accept);
    }

    private static boolean findShaft(MineTerrain terrain, int centerX, int centerZ, int range, Predicate<MineSite> accept) {
        List<Candidate> candidates = new ArrayList<>();
        for (int dx = -range; dx <= range; dx += STEP) {
            for (int dz = -range; dz <= range; dz += STEP) {
                int x = centerX + dx, z = centerZ + dz;
                int min = Integer.MAX_VALUE, max = Integer.MIN_VALUE;
                for (int i = -8; i <= 8; i += STEP) {
                    for (int j = -8; j <= 8; j += STEP) {
                        int top = terrain.estimate(x + i, z + j);
                        min = Math.min(min, top);
                        max = Math.max(max, top);
                    }
                }
                if (max - min <= 3) candidates.add(new Candidate(x, z, Direction.SOUTH, -8 * (max - min) - Math.sqrt(dx * dx + dz * dz)));
            }
        }
        candidates.sort(Comparator.comparingDouble(Candidate::score).reversed());
        for (int i = 0; i < Math.min(SHAFT_TRIES, candidates.size()); i++) {
            Candidate c = candidates.get(i);
            if (!isFlat(tops(c, terrain::quickTop))) continue;
            int[] tops = tops(c, terrain::top);
            if (!isFlat(tops) || terrain.isWet(c.x(), c.z())) continue;
            if (accept.test(new MineSite(new BlockPos(c.x(), tops[4], c.z()), Direction.SOUTH, true))) return true;
        }
        return false;
    }

    private static int[] tops(Candidate c, IntBinaryOperator height) {
        int[] tops = new int[9];
        for (int k = 0; k < 9; k++) tops[k] = height.applyAsInt(c.x() + (k % 3 - 1) * 6, c.z() + (k / 3 - 1) * 6);
        Arrays.sort(tops);
        return tops;
    }

    private static boolean isFlat(int[] tops) {
        return tops[8] - tops[0] <= 4;
    }

    private static boolean findAdit(MineTerrain terrain, int centerX, int centerZ, RandomSource random, Predicate<MineSite> accept) {
        List<Candidate> candidates = new ArrayList<>();
        for (int dx = -ADIT_RANGE; dx <= ADIT_RANGE; dx += STEP) {
            for (int dz = -ADIT_RANGE; dz <= ADIT_RANGE; dz += STEP) {
                for (Direction inward : Direction.Plane.HORIZONTAL) {
                    double score = roughScore(terrain, centerX + dx, centerZ + dz, inward);
                    if (score <= 0) continue;
                    score += random.nextDouble() - 0.12 * Math.sqrt(dx * dx + dz * dz)
                            - 0.08 * (dx * inward.getStepX() + dz * inward.getStepZ());
                    candidates.add(new Candidate(centerX + dx, centerZ + dz, inward, score));
                }
            }
        }
        candidates.sort(Comparator.comparingDouble(Candidate::score).reversed());
        List<Candidate> tried = new ArrayList<>();
        for (Candidate c : candidates) {
            if (tried.size() == ADIT_TRIES) break;
            if (tried.stream().anyMatch(t -> t.inward() == c.inward() && Math.abs(t.x() - c.x()) + Math.abs(t.z() - c.z()) <= STEP)) continue;
            tried.add(c);
            if (refine(c, terrain::quickTop).isEmpty()) continue;
            Optional<MineSite> site = refine(c, terrain::top);
            if (site.isPresent() && !isWet(terrain, site.get()) && accept.test(site.get())) return true;
        }
        return false;
    }

    private static double roughScore(MineTerrain terrain, int x, int z, Direction inward) {
        int yard = terrain.estimate(x, z);
        int near = rise(terrain, x, z, inward, 8, 0, yard);
        if (near < 4) return 0;
        int front = rise(terrain, x, z, inward, -4, 0, yard);
        if (front < -3 || front > 1) return 0;
        int left = rise(terrain, x, z, inward, 0, -4, yard), right = rise(terrain, x, z, inward, 0, 4, yard);
        if (Math.abs(left) > 2 || Math.abs(right) > 2) return 0;
        int deep = rise(terrain, x, z, inward, 12, 0, yard);
        if (deep < 8) return 0;
        double score = 10 + Math.min(near, 12) + Math.min(deep, 16) - 2 * Math.abs(front) - Math.abs(left) - Math.abs(right);
        for (int k = 20; k <= 60; k += 8) {
            int lowest = Integer.MAX_VALUE;
            for (int side = -8; side <= 8; side += 8) lowest = Math.min(lowest, rise(terrain, x, z, inward, k, side, yard));
            if (k <= 28 && lowest < 11) return 0;
            score += Mth.clamp(lowest - 14, -8, 8) * 0.5;
        }
        return score;
    }

    private static int rise(MineTerrain terrain, int x, int z, Direction inward, int depth, int side, int yard) {
        Direction lateral = inward.getClockWise();
        return terrain.estimate(x + inward.getStepX() * depth + lateral.getStepX() * side,
                z + inward.getStepZ() * depth + lateral.getStepZ() * side) - yard;
    }

    private static boolean isWet(MineTerrain terrain, MineSite site) {
        BlockPos yard = site.pos().relative(site.inward(), -8);
        return terrain.isWet(yard.getX(), yard.getZ());
    }

    private static Optional<MineSite> refine(Candidate c, IntBinaryOperator height) {
        int floor = ground(height, c, 0, 0);
        for (int pass = 0; pass < 2; pass++) {
            int portal = portalDepth(height, c, floor);
            if (portal < 0) return Optional.empty();
            int[] line = {ground(height, c, portal - 5, 0), ground(height, c, portal - 8, 0), ground(height, c, portal - 11, 0)};
            Arrays.sort(line);
            if (line[2] - line[0] > 3) return Optional.empty();
            if (Math.abs(line[1] - floor) > 1) {
                floor = line[1];
                continue;
            }
            for (int side = -5; side <= 5; side += 10) {
                int rise = ground(height, c, portal - 8, side) - floor;
                if (rise < -4 || rise > 3) return Optional.empty();
            }
            for (int side = -3; side <= 3; side += 6) {
                if (ground(height, c, portal + 4, side) < floor + PORTAL_HEIGHT + 1
                        || ground(height, c, portal + 10, side) < floor + PORTAL_HEIGHT + 3) return Optional.empty();
            }
            Direction in = c.inward();
            return Optional.of(new MineSite(new BlockPos(c.x() + in.getStepX() * portal, floor, c.z() + in.getStepZ() * portal), in, false));
        }
        return Optional.empty();
    }

    private static int portalDepth(IntBinaryOperator height, Candidate c, int floor) {
        int high = floor + PORTAL_HEIGHT;
        for (int depth = 1; depth <= 17; depth += 2) {
            if (ground(height, c, depth, 0) < high) continue;
            if (ground(height, c, depth - 1, 0) >= high) depth--;
            for (int end = depth + 3; depth <= end; depth++) {
                if (ground(height, c, depth, -2) >= high && ground(height, c, depth, 2) >= high) return depth;
            }
            return -1;
        }
        return -1;
    }

    private static int ground(IntBinaryOperator height, Candidate c, int depth, int side) {
        Direction in = c.inward(), lateral = in.getClockWise();
        return height.applyAsInt(c.x() + in.getStepX() * depth + lateral.getStepX() * side,
                c.z() + in.getStepZ() * depth + lateral.getStepZ() * side);
    }
}

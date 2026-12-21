package com.kaci.silverandcinder.block;

import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.List;

public final class CandelabraShapes {
    private CandelabraShapes() {}

    private static final VoxelShape BASE_X = Shapes.or(
            Block.box(4, 0, 4, 12, 2, 12),
            Block.box(7, 2, 7, 9, 10, 9),
            Block.box(1, 5, 6, 15, 9, 10),
            Block.box(6, 10, 6, 10, 11, 10));

    private static final VoxelShape LEFT_CANDLE_X = Block.box(2, 9, 7, 4, 15, 9);
    private static final VoxelShape RIGHT_CANDLE_X = Block.box(12, 9, 7, 14, 15, 9);
    private static final VoxelShape CENTER_CANDLE = Block.box(7, 11, 7, 9, 17, 9);

    private static final VoxelShape BASE_Z = Shapes.or(
            Block.box(4, 0, 4, 12, 2, 12),
            Block.box(7, 2, 7, 9, 10, 9),
            Block.box(6, 5, 1, 10, 9, 15),
            Block.box(6, 10, 6, 10, 11, 10));
    private static final VoxelShape LEFT_CANDLE_Z = Block.box(7, 9, 2, 9, 15, 4);
    private static final VoxelShape RIGHT_CANDLE_Z = Block.box(7, 9, 12, 9, 15, 14);

    private static final VoxelShape[] SHAPES_X = build(BASE_X, LEFT_CANDLE_X, RIGHT_CANDLE_X);
    private static final VoxelShape[] SHAPES_Z = build(BASE_Z, LEFT_CANDLE_Z, RIGHT_CANDLE_Z);

    private static VoxelShape[] build(VoxelShape base, VoxelShape left, VoxelShape right) {
        return new VoxelShape[]{
                base,
                Shapes.or(base, CENTER_CANDLE),
                Shapes.or(base, left, right),
                Shapes.or(base, left, CENTER_CANDLE, right)
        };
    }

    private static final VoxelShape[] SLOT_SHAPES_X = buildSlots(BASE_X, LEFT_CANDLE_X, RIGHT_CANDLE_X);
    private static final VoxelShape[] SLOT_SHAPES_Z = buildSlots(BASE_Z, LEFT_CANDLE_Z, RIGHT_CANDLE_Z);

    private static VoxelShape[] buildSlots(VoxelShape base, VoxelShape left, VoxelShape right) {
        VoxelShape[] parts = {left, CENTER_CANDLE, right};
        VoxelShape[] out = new VoxelShape[8];
        for (int mask = 0; mask < 8; mask++) {
            VoxelShape shape = base;
            for (int i = 0; i < 3; i++) {
                if ((mask & (1 << i)) != 0) shape = Shapes.or(shape, parts[i]);
            }
            out[mask] = shape;
        }
        return out;
    }

    public static VoxelShape forSlots(Direction.Axis axis, int mask) {
        return (axis == Direction.Axis.X ? SLOT_SHAPES_X : SLOT_SHAPES_Z)[mask & 7];
    }

    public static Vec3 wick(Direction.Axis axis, int slot) {
        return switch (slot) {
            case 0 -> axis == Direction.Axis.X ? LEFT_X : LEFT_Z;
            case 2 -> axis == Direction.Axis.X ? RIGHT_X : RIGHT_Z;
            default -> CENTER;
        };
    }

    public static VoxelShape get(Direction.Axis axis, int candles) {
        return (axis == Direction.Axis.X ? SHAPES_X : SHAPES_Z)[candles];
    }

    private static final Vec3 LEFT_X = new Vec3(3 / 16.0, 17 / 16.0, 0.5);
    private static final Vec3 RIGHT_X = new Vec3(13 / 16.0, 17 / 16.0, 0.5);
    private static final Vec3 LEFT_Z = new Vec3(0.5, 17 / 16.0, 3 / 16.0);
    private static final Vec3 RIGHT_Z = new Vec3(0.5, 17 / 16.0, 13 / 16.0);
    private static final Vec3 CENTER = new Vec3(0.5, 19 / 16.0, 0.5);

    public static List<Vec3> wicks(Direction.Axis axis, int candles) {
        Vec3 left = axis == Direction.Axis.X ? LEFT_X : LEFT_Z;
        Vec3 right = axis == Direction.Axis.X ? RIGHT_X : RIGHT_Z;
        return switch (candles) {
            case 1 -> List.of(CENTER);
            case 2 -> List.of(left, right);
            default -> List.of(left, CENTER, right);
        };
    }
}

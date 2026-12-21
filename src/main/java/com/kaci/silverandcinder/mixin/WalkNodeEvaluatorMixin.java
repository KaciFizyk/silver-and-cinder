package com.kaci.silverandcinder.mixin;

import com.kaci.silverandcinder.ModTags;
import com.kaci.silverandcinder.SilverAndCinderConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.pathfinder.PathfindingContext;
import net.minecraft.world.level.pathfinder.WalkNodeEvaluator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(WalkNodeEvaluator.class)
public abstract class WalkNodeEvaluatorMixin {
    @Inject(method = "getPathTypeOfMob", at = @At("RETURN"), cancellable = true)
    private void silverandcinder$silverFloor(PathfindingContext context, int x, int y, int z, Mob mob,
                                             CallbackInfoReturnable<PathType> cir) {
        PathType type = cir.getReturnValue();
        if (type == PathType.BLOCKED || type == PathType.OPEN) return;
        if (!mob.getType().is(EntityTypeTags.UNDEAD)) return;
        if (!SilverAndCinderConfig.get(SilverAndCinderConfig.SILVER_FLOOR_REPELS_UNDEAD)) return;

        int width = Mth.floor(mob.getBbWidth() + 1.0F);
        BlockPos.MutableBlockPos below = new BlockPos.MutableBlockPos();
        for (int dx = 0; dx < width; dx++) {
            for (int dz = 0; dz < width; dz++) {
                below.set(x + dx, y - 1, z + dz);
                if (context.level().getBlockState(below).is(ModTags.REPELS_UNDEAD)) {
                    cir.setReturnValue(PathType.BLOCKED);
                    return;
                }
            }
        }
    }
}

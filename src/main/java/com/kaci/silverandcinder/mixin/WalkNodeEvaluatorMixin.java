package com.kaci.silverandcinder.mixin;

import com.kaci.silverandcinder.ModTags;
import com.kaci.silverandcinder.SilverAndCinderConfig;
import com.kaci.silverandcinder.ai.SilverPathing;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.level.pathfinder.WalkNodeEvaluator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(WalkNodeEvaluator.class)
public abstract class WalkNodeEvaluatorMixin {

    @Unique
    private static final ThreadLocal<BlockPos.MutableBlockPos> silverandcinder$queriedPos =
            ThreadLocal.withInitial(BlockPos.MutableBlockPos::new);

    @Inject(method = "getBlockPathTypeStatic", at = @At("HEAD"))
    private static void silverandcinder$rememberPos(BlockGetter level, BlockPos.MutableBlockPos pos,
                                                CallbackInfoReturnable<BlockPathTypes> cir) {
        silverandcinder$queriedPos.get().set(pos);
    }

    @Inject(method = "getBlockPathTypeStatic", at = @At("RETURN"), cancellable = true)
    private static void silverandcinder$silverFloor(BlockGetter level, BlockPos.MutableBlockPos pos,
                                                CallbackInfoReturnable<BlockPathTypes> cir) {
        BlockPathTypes type = cir.getReturnValue();
        if (type == BlockPathTypes.BLOCKED || type == BlockPathTypes.OPEN) return;
        if (!SilverAndCinderConfig.get(SilverAndCinderConfig.SILVER_FLOOR_REPELS_UNDEAD)) return;

        BlockPos.MutableBlockPos below = silverandcinder$queriedPos.get();
        below.setY(below.getY() - 1);
        if (level.getBlockState(below).is(ModTags.REPELS_UNDEAD)) {
            cir.setReturnValue(SilverPathing.SILVER);
        }
    }
}

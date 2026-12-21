package com.kaci.silverandcinder.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.PressurePlateBlock;
import com.kaci.silverandcinder.ModBlocks;
import net.minecraft.world.phys.AABB;

public class SilverPressurePlateBlock extends PressurePlateBlock {
    public SilverPressurePlateBlock(Properties properties) {
        super(Sensitivity.MOBS, properties, ModBlocks.SILVER_SET);
    }

    @Override
    protected int getSignalStrength(Level level, BlockPos pos) {
        AABB area = TOUCH_AABB.move(pos);
        boolean anyAlive = !level.getEntitiesOfClass(LivingEntity.class, area,
                e -> !e.isSpectator()
                        && !e.isIgnoringBlockTriggers()
                        && e.getMobType() != MobType.UNDEAD).isEmpty();
        return anyAlive ? 15 : 0;
    }
}

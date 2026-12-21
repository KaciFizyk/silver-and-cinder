package com.kaci.silverandcinder.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.PressurePlateBlock;
import com.kaci.silverandcinder.ModBlocks;
import net.minecraft.world.phys.AABB;

public class SilverPressurePlateBlock extends PressurePlateBlock {
    public SilverPressurePlateBlock(Properties properties) {
        super(ModBlocks.SILVER_SET, properties);
    }

    @Override
    protected int getSignalStrength(Level level, BlockPos pos) {
        AABB area = TOUCH_AABB.move(pos);
        boolean anyAlive = !level.getEntitiesOfClass(LivingEntity.class, area,
                e -> !e.isSpectator()
                        && !e.isIgnoringBlockTriggers()
                        && !e.getType().is(EntityTypeTags.UNDEAD)).isEmpty();
        return anyAlive ? 15 : 0;
    }
}

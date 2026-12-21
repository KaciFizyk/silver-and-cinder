package com.kaci.silverandcinder.entity;

import com.kaci.silverandcinder.ModEntities;
import com.kaci.silverandcinder.ModItems;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public class SilverArrowEntity extends AbstractArrow {
    public SilverArrowEntity(EntityType<? extends SilverArrowEntity> type, Level level) {
        super(type, level);
    }

    public SilverArrowEntity(Level level, LivingEntity shooter, ItemStack pickup, @Nullable ItemStack weapon) {
        super(ModEntities.SILVER_ARROW.get(), shooter, level, pickup, weapon);
    }

    public SilverArrowEntity(Level level, double x, double y, double z, ItemStack pickup, @Nullable ItemStack weapon) {
        super(ModEntities.SILVER_ARROW.get(), x, y, z, level, pickup, weapon);
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return new ItemStack(ModItems.SILVER_ARROW.get());
    }
}

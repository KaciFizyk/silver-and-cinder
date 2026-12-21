package com.kaci.silverandcinder.mixin;

import com.kaci.silverandcinder.item.custom.PythraciteRocket;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FireworkRocketEntity.class)
public abstract class FireworkRocketEntityMixin {
    private static final Vector3f[] PYTHRACITE_COLORS = {
            new Vector3f(0.93f, 0.76f, 0.00f),
            new Vector3f(0.93f, 0.58f, 0.00f),
            new Vector3f(0.82f, 0.33f, 0.00f)
    };

    @Inject(method = "tick", at = @At("TAIL"))
    private void silverandcinder$pythraciteTrail(CallbackInfo ci) {
        FireworkRocketEntity rocket = (FireworkRocketEntity) (Object) this;
        Level level = rocket.level();
        if (!level.isClientSide) return;

        ItemStack stack = rocket.getItem();
        if (!stack.hasTag() || !stack.getTag().getBoolean(PythraciteRocket.TAG)) return;

        RandomSource random = level.random;
        for (int i = 0; i < 2; i++) {
            Vector3f color = PYTHRACITE_COLORS[random.nextInt(PYTHRACITE_COLORS.length)];
            level.addParticle(new DustParticleOptions(color, 1.2f),
                    rocket.getX() + random.nextGaussian() * 0.08,
                    rocket.getY() - 0.2 + random.nextGaussian() * 0.08,
                    rocket.getZ() + random.nextGaussian() * 0.08,
                    0, 0, 0);
        }
        if (random.nextInt(3) == 0) {
            level.addParticle(ParticleTypes.SMALL_FLAME, rocket.getX(), rocket.getY() - 0.2, rocket.getZ(),
                    random.nextGaussian() * 0.02, -0.05, random.nextGaussian() * 0.02);
        }
    }
}

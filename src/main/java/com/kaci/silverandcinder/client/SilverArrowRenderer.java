package com.kaci.silverandcinder.client;

import com.kaci.silverandcinder.SilverAndCinder;
import com.kaci.silverandcinder.entity.SilverArrowEntity;
import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class SilverArrowRenderer extends ArrowRenderer<SilverArrowEntity> {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(SilverAndCinder.MODID, "textures/entity/projectiles/silver_arrow.png");

    public SilverArrowRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(SilverArrowEntity entity) {
        return TEXTURE;
    }
}

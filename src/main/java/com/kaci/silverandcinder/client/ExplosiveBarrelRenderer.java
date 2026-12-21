package com.kaci.silverandcinder.client;

import com.kaci.silverandcinder.ModBlocks;
import com.kaci.silverandcinder.entity.PrimedExplosiveBarrel;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.TntMinecartRenderer;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class ExplosiveBarrelRenderer extends EntityRenderer<PrimedExplosiveBarrel> {
    private final BlockRenderDispatcher blockRenderer;

    public ExplosiveBarrelRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.shadowRadius = 0.5f;
        this.blockRenderer = context.getBlockRenderDispatcher();
    }

    @Override
    public void render(PrimedExplosiveBarrel entity, float yaw, float partialTick, PoseStack poseStack,
                       MultiBufferSource buffers, int light) {
        poseStack.pushPose();
        poseStack.translate(0f, 0.5f, 0f);
        int fuse = entity.getFuse();
        if (fuse - partialTick + 1f < 10f) {
            float f = Mth.clamp(1f - (fuse - partialTick + 1f) / 10f, 0f, 1f);
            f *= f;
            f *= f;
            float scale = 1f + f * 0.3f;
            poseStack.scale(scale, scale, scale);
        }
        poseStack.mulPose(Axis.YP.rotationDegrees(-90f));
        poseStack.translate(-0.5f, -0.5f, 0.5f);
        poseStack.mulPose(Axis.YP.rotationDegrees(90f));
        TntMinecartRenderer.renderWhiteSolidBlock(blockRenderer, ModBlocks.EXPLOSIVE_BARREL.get().defaultBlockState(),
                poseStack, buffers, light, fuse / 5 % 2 == 0);
        poseStack.popPose();
        super.render(entity, yaw, partialTick, poseStack, buffers, light);
    }

    @Override
    @SuppressWarnings("deprecation")
    public ResourceLocation getTextureLocation(PrimedExplosiveBarrel entity) {
        return TextureAtlas.LOCATION_BLOCKS;
    }
}

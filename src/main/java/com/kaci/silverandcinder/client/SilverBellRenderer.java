package com.kaci.silverandcinder.client;

import com.kaci.silverandcinder.SilverAndCinder;
import com.kaci.silverandcinder.block.entity.SilverBellBlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.resources.model.Material;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class SilverBellRenderer implements BlockEntityRenderer<SilverBellBlockEntity> {
    public static final Material BODY_TEXTURE = new Material(TextureAtlas.LOCATION_BLOCKS,
            ResourceLocation.fromNamespaceAndPath(SilverAndCinder.MODID, "entity/bell/silver_bell_body"));

    private final ModelPart bellBody;

    public SilverBellRenderer(BlockEntityRendererProvider.Context context) {
        this.bellBody = context.bakeLayer(ModelLayers.BELL).getChild("bell_body");
    }

    @Override
    public void render(SilverBellBlockEntity bell, float partialTick, PoseStack poseStack,
                       MultiBufferSource buffers, int light, int overlay) {
        float time = bell.ticks + partialTick;
        float xRot = 0f, zRot = 0f;
        if (bell.shaking) {
            float swing = Mth.sin(time / (float) Math.PI) / (4f + time / 3f);
            if (bell.clickDirection == Direction.NORTH) xRot = -swing;
            else if (bell.clickDirection == Direction.SOUTH) xRot = swing;
            else if (bell.clickDirection == Direction.EAST) zRot = -swing;
            else if (bell.clickDirection == Direction.WEST) zRot = swing;
        }
        bellBody.xRot = xRot;
        bellBody.zRot = zRot;
        VertexConsumer consumer = BODY_TEXTURE.buffer(buffers, RenderType::entitySolid);
        bellBody.render(poseStack, consumer, light, overlay);
    }
}

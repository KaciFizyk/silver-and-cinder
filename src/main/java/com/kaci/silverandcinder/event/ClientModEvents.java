package com.kaci.silverandcinder.event;

import com.kaci.silverandcinder.ModEntities;
import com.kaci.silverandcinder.SilverAndCinder;
import com.kaci.silverandcinder.client.SilverArrowRenderer;
import com.kaci.silverandcinder.client.SilverBellRenderer;
import com.kaci.silverandcinder.ModBlockEntities;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;

@EventBusSubscriber(modid = SilverAndCinder.MODID, value = Dist.CLIENT)
public class ClientModEvents {
    @SubscribeEvent
    public static void registerBlockColors(net.neoforged.neoforge.client.event.RegisterColorHandlersEvent.Block event) {
        event.register((state, level, pos, tintIndex) -> level != null && pos != null
                        ? net.minecraft.client.renderer.BiomeColors.getAverageGrassColor(level, pos)
                        : net.minecraft.world.level.GrassColor.getDefaultColor(),
                com.kaci.silverandcinder.ModBlocks.ROSE_GOLD_POTTED.get(net.minecraft.world.level.block.Blocks.FERN).get());
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.SILVER_ARROW.get(), SilverArrowRenderer::new);
        event.registerEntityRenderer(ModEntities.EXPLOSIVE_BARREL.get(), com.kaci.silverandcinder.client.ExplosiveBarrelRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.SILVER_BELL.get(), SilverBellRenderer::new);
    }

    @SubscribeEvent
    public static void registerCandelabraModels(net.neoforged.neoforge.client.event.ModelEvent.RegisterAdditional event) {
        com.kaci.silverandcinder.client.CandelabraBakedModel.allLocations().forEach(event::register);
    }

    @SubscribeEvent
    public static void wrapCandelabraModels(net.neoforged.neoforge.client.event.ModelEvent.ModifyBakingResult event) {
        for (net.minecraft.world.level.block.Block block : java.util.List.of(
                com.kaci.silverandcinder.ModBlocks.SILVER_CANDELABRA.get(),
                com.kaci.silverandcinder.ModBlocks.ROSE_GOLD_CANDELABRA.get())) {
            for (net.minecraft.world.level.block.state.BlockState state : block.getStateDefinition().getPossibleStates()) {
                net.minecraft.client.resources.model.ModelResourceLocation location =
                        net.minecraft.client.renderer.block.BlockModelShaper.stateToModelLocation(state);
                net.minecraft.client.resources.model.BakedModel model = event.getModels().get(location);
                if (model != null && !(model instanceof com.kaci.silverandcinder.client.CandelabraBakedModel)) {
                    event.getModels().put(location, new com.kaci.silverandcinder.client.CandelabraBakedModel(model));
                }
            }
        }
    }
}

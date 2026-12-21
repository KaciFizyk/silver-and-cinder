package com.kaci.silverandcinder.client;

import com.kaci.silverandcinder.SilverAndCinder;
import com.kaci.silverandcinder.block.CandelabraBlock;
import com.kaci.silverandcinder.block.CandleColor;
import com.kaci.silverandcinder.block.entity.CandelabraBlockEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.client.model.BakedModelWrapper;
import net.neoforged.neoforge.client.model.data.ModelData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class CandelabraBakedModel extends BakedModelWrapper<BakedModel> {
    private static final String[] SLOT_NAMES = {"left", "center", "right"};
    private static final ModelResourceLocation[] LOCATIONS = buildLocations();

    public CandelabraBakedModel(BakedModel base) {
        super(base);
    }

    private static int index(int slot, CandleColor color, boolean lit, boolean z) {
        return ((slot * CandleColor.values().length + color.ordinal()) * 2 + (lit ? 1 : 0)) * 2 + (z ? 1 : 0);
    }

    private static ModelResourceLocation[] buildLocations() {
        CandleColor[] colors = CandleColor.values();
        ModelResourceLocation[] out = new ModelResourceLocation[3 * colors.length * 4];
        for (int slot = 0; slot < 3; slot++) {
            for (CandleColor color : colors) {
                if (color == CandleColor.NONE) continue;
                for (int lit = 0; lit < 2; lit++) {
                    for (int z = 0; z < 2; z++) {
                        String path = "block/candelabra/" + SLOT_NAMES[slot] + "_" + color.id()
                                + (lit == 1 ? "_lit" : "") + (z == 1 ? "_z" : "");
                        out[index(slot, color, lit == 1, z == 1)] = ModelResourceLocation.standalone(
                                ResourceLocation.fromNamespaceAndPath(SilverAndCinder.MODID, path));
                    }
                }
            }
        }
        return out;
    }

    public static List<ModelResourceLocation> allLocations() {
        List<ModelResourceLocation> list = new ArrayList<>();
        for (ModelResourceLocation loc : LOCATIONS) if (loc != null) list.add(loc);
        return list;
    }

    @Override
    public @NotNull List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction side, @NotNull RandomSource rand,
                                             @NotNull ModelData data, @Nullable RenderType renderType) {
        List<BakedQuad> base = super.getQuads(state, side, rand, data, renderType);
        CandleColor[] slots = data.get(CandelabraBlockEntity.SLOTS);
        if (state == null || slots == null || side != null || !state.hasProperty(CandelabraBlock.LIT)) return base;

        boolean lit = state.getValue(CandelabraBlock.LIT);
        boolean z = state.getValue(CandelabraBlock.AXIS) == Direction.Axis.Z;
        List<BakedQuad> quads = new ArrayList<>(base);
        for (int slot = 0; slot < 3; slot++) {
            if (slots[slot] == CandleColor.NONE || !state.getValue(CandelabraBlock.SLOTS[slot])) continue;
            BakedModel candle = Minecraft.getInstance().getModelManager().getModel(LOCATIONS[index(slot, slots[slot], lit, z)]);
            quads.addAll(candle.getQuads(state, null, rand, ModelData.EMPTY, renderType));
        }
        return quads;
    }
}

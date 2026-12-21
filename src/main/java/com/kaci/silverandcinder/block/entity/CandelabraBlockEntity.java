package com.kaci.silverandcinder.block.entity;

import com.kaci.silverandcinder.ModBlockEntities;
import com.kaci.silverandcinder.block.CandleColor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.client.model.data.ModelData;
import net.neoforged.neoforge.client.model.data.ModelProperty;
import org.jetbrains.annotations.Nullable;

public class CandelabraBlockEntity extends BlockEntity {
    public static final ModelProperty<CandleColor[]> SLOTS = new ModelProperty<>();
    private static final String[] KEYS = {"left", "center", "right"};

    private final CandleColor[] slots = {CandleColor.NONE, CandleColor.NONE, CandleColor.NONE};

    public CandelabraBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.CANDELABRA.get(), pos, state);
    }

    public CandleColor get(int slot) {
        return slots[slot];
    }

    public void set(int slot, CandleColor color) {
        slots[slot] = color;
        setChanged();
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        for (int i = 0; i < 3; i++) tag.putString(KEYS[i], slots[i].id());
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        for (int i = 0; i < 3; i++) slots[i] = CandleColor.byId(tag.getString(KEYS[i]));
        if (level != null && level.isClientSide) {
            requestModelDataUpdate();
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_ALL);
        }
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return saveWithoutMetadata(registries);
    }

    @Nullable
    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public ModelData getModelData() {
        return ModelData.builder().with(SLOTS, slots.clone()).build();
    }
}

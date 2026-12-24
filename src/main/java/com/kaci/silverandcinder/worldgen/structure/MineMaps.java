package com.kaci.silverandcinder.worldgen.structure;

import com.kaci.silverandcinder.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MapItem;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.level.saveddata.maps.MapDecorationTypes;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;

import javax.annotation.Nullable;
import java.util.Map;

public final class MineMaps {
    private static final int SEARCH_RADIUS = 50;
    private static final byte ZOOM = 2;

    private MineMaps() {}

    @Nullable
    public static ItemStack create(ServerLevel level, BlockPos from) {
        BlockPos found = level.findNearestMapStructure(ModTags.ON_SILVER_MINE_MAPS, from, SEARCH_RADIUS, true);
        if (found == null) return null;
        BlockPos entrance = entrance(level, found);
        ItemStack map = MapItem.create(level, entrance.getX(), entrance.getZ(), ZOOM, true, true);
        MapItem.renderBiomePreviewMap(level, map);
        MapItemSavedData.addTargetDecoration(map, entrance, "+", MapDecorationTypes.RED_X);
        map.set(DataComponents.ITEM_NAME, Component.translatable("filled_map.silverandcinder.silver_mine"));
        return map;
    }

    private static BlockPos entrance(ServerLevel level, BlockPos found) {
        ChunkPos chunk = new ChunkPos(found);
        for (Map.Entry<Structure, StructureStart> start : level.getChunk(chunk.x, chunk.z, ChunkStatus.STRUCTURE_STARTS).getAllStarts().entrySet()) {
            if (start.getKey() instanceof SilverMineStructure && start.getValue().isValid()) {
                return start.getValue().getPieces().get(0).getBoundingBox().getCenter();
            }
        }
        return found;
    }
}

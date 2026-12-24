package com.kaci.silverandcinder;

import com.kaci.silverandcinder.worldgen.structure.SilverMinePiece;
import com.kaci.silverandcinder.worldgen.structure.SilverMineStructure;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModStructures {
    public static final DeferredRegister<StructureType<?>> STRUCTURE_TYPES =
            DeferredRegister.create(Registries.STRUCTURE_TYPE, SilverAndCinder.MODID);

    public static final DeferredRegister<StructurePieceType> PIECE_TYPES =
            DeferredRegister.create(Registries.STRUCTURE_PIECE, SilverAndCinder.MODID);

    public static final DeferredHolder<StructureType<?>, StructureType<SilverMineStructure>> SILVER_MINE =
            STRUCTURE_TYPES.register("silver_mine", () -> () -> SilverMineStructure.CODEC);

    public static final DeferredHolder<StructurePieceType, StructurePieceType> SILVER_MINE_PIECE =
            PIECE_TYPES.register("silver_mine", () -> SilverMinePiece::new);

    public static void register(IEventBus bus) {
        STRUCTURE_TYPES.register(bus);
        PIECE_TYPES.register(bus);
    }
}

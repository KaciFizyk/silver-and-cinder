package com.kaci.silverandcinder.worldgen.structure;

import com.kaci.silverandcinder.ModStructures;
import com.kaci.silverandcinder.worldgen.processor.ExtinguishProcessor;
import com.kaci.silverandcinder.worldgen.processor.WoodProcessor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.TerrainAdjustment;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.level.levelgen.structure.templatesystem.JigsawReplacementProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import net.neoforged.neoforge.common.world.PieceBeardifierModifier;

import javax.annotation.Nullable;

public class SilverMinePiece extends StructurePiece implements PieceBeardifierModifier {
    private final StructureTemplateManager templates;
    private final ResourceLocation template;
    private final ResourceLocation processors;
    private final BlockPos position;
    private final Mirror mirror;
    private final Rotation rotation;
    private final MineWood wood;
    private final boolean lit;
    @Nullable
    private final BoundingBox yard;

    SilverMinePiece(StructureTemplateManager templates, ResourceLocation template, ResourceLocation processors, BlockPos position,
                    Mirror mirror, Rotation rotation, MineWood wood, boolean lit, BoundingBox box, @Nullable BoundingBox yard) {
        super(ModStructures.SILVER_MINE_PIECE.get(), 0, box);
        this.templates = templates;
        this.template = template;
        this.processors = processors;
        this.position = position;
        this.mirror = mirror;
        this.rotation = rotation;
        this.wood = wood;
        this.lit = lit;
        this.yard = yard;
    }

    public SilverMinePiece(StructurePieceSerializationContext context, CompoundTag tag) {
        super(ModStructures.SILVER_MINE_PIECE.get(), tag);
        templates = context.structureTemplateManager();
        template = ResourceLocation.parse(tag.getString("Template"));
        processors = ResourceLocation.parse(tag.getString("Processors"));
        position = new BlockPos(tag.getInt("PosX"), tag.getInt("PosY"), tag.getInt("PosZ"));
        mirror = tag.getBoolean("Mirrored") ? Mirror.FRONT_BACK : Mirror.NONE;
        rotation = Rotation.valueOf(tag.getString("Rotation"));
        wood = MineWood.byName(tag.getString("Wood"));
        lit = tag.getBoolean("Lit");
        int[] y = tag.getIntArray("Yard");
        yard = y.length == 6 ? new BoundingBox(y[0], y[1], y[2], y[3], y[4], y[5]) : null;
    }

    @Override
    protected void addAdditionalSaveData(StructurePieceSerializationContext context, CompoundTag tag) {
        tag.putString("Template", template.toString());
        tag.putString("Processors", processors.toString());
        tag.putInt("PosX", position.getX());
        tag.putInt("PosY", position.getY());
        tag.putInt("PosZ", position.getZ());
        tag.putBoolean("Mirrored", mirror != Mirror.NONE);
        tag.putString("Rotation", rotation.name());
        tag.putString("Wood", wood.getSerializedName());
        tag.putBoolean("Lit", lit);
        if (yard != null) {
            tag.putIntArray("Yard", new int[]{yard.minX(), yard.minY(), yard.minZ(), yard.maxX(), yard.maxY(), yard.maxZ()});
        }
    }

    @Override
    public void postProcess(WorldGenLevel level, StructureManager structures, ChunkGenerator generator, RandomSource random,
                            BoundingBox box, ChunkPos chunk, BlockPos pivot) {
        StructurePlaceSettings settings = new StructurePlaceSettings().setMirror(mirror).setRotation(rotation).setBoundingBox(box)
                .setFinalizeEntities(true).addProcessor(JigsawReplacementProcessor.INSTANCE);
        if (!lit) settings.addProcessor(ExtinguishProcessor.INSTANCE);
        level.registryAccess().registryOrThrow(Registries.PROCESSOR_LIST)
                .getOptional(ResourceKey.create(Registries.PROCESSOR_LIST, processors))
                .ifPresent(list -> list.list().forEach(settings::addProcessor));
        settings.addProcessor(new WoodProcessor(wood));
        templates.getOrCreate(template).placeInWorld(level, position, position, settings, random, Block.UPDATE_CLIENTS);
    }

    @Override
    public BoundingBox getBeardifierBox() {
        return yard != null ? yard : boundingBox;
    }

    @Override
    public TerrainAdjustment getTerrainAdjustment() {
        return yard != null ? TerrainAdjustment.BEARD_THIN : TerrainAdjustment.NONE;
    }

    @Override
    public int getGroundLevelDelta() {
        return 1;
    }
}

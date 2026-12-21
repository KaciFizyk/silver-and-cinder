package com.kaci.silverandcinder.item.custom;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.HorseArmorItem;
import net.minecraftforge.fml.ModList;

import java.util.List;

public class ModHorseArmorItem extends HorseArmorItem {
    private static final String RHG_MODID = "horse_colors";
    private static final String RHG_PACKAGE = "sekelsta.";
    private static Boolean rhgLoaded;

    private final List<ArmorBonus> bonuses;
    private final ResourceLocation rhgTexture;

    public ModHorseArmorItem(int protection, ResourceLocation texture, Properties properties, List<ArmorBonus> bonuses) {
        super(protection, texture, properties);
        this.bonuses = bonuses;
        String path = texture.getPath();
        int slash = path.lastIndexOf('/');
        this.rhgTexture = new ResourceLocation(texture.getNamespace(),
                path.substring(0, slash) + "/rhg" + path.substring(slash));
    }

    public List<ArmorBonus> getBonuses() {
        return bonuses;
    }

    @Override
    public ResourceLocation getTexture() {
        if (isRhgLoaded() && calledByRhg()) return rhgTexture;
        return super.getTexture();
    }

    private static boolean isRhgLoaded() {
        if (rhgLoaded == null) rhgLoaded = ModList.get() != null && ModList.get().isLoaded(RHG_MODID);
        return rhgLoaded;
    }

    private static boolean calledByRhg() {
        return StackWalker.getInstance().walk(frames -> frames.skip(1).limit(4)
                .anyMatch(f -> f.getClassName().startsWith(RHG_PACKAGE)));
    }
}

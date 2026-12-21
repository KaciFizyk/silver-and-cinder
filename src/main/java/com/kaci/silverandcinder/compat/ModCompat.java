package com.kaci.silverandcinder.compat;

import net.neoforged.fml.ModList;

public final class ModCompat {
    private ModCompat() {}

    public static final boolean FARMERS_DELIGHT = ModList.get().isLoaded("farmersdelight");
    public static final boolean CURIOS = ModList.get().isLoaded("curios");
}

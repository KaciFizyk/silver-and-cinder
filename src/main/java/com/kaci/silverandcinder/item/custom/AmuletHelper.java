package com.kaci.silverandcinder.item.custom;

import com.kaci.silverandcinder.ModItems;
import com.kaci.silverandcinder.compat.CuriosCompat;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.fml.ModList;

public final class AmuletHelper {
    private AmuletHelper() {}

    public static final ThreadLocal<Player> CLICKING_PLAYER = new ThreadLocal<>();

    public static boolean hasCurseWard(Player player) {
        if (player.getInventory().hasAnyMatching(stack -> stack.is(ModItems.SILVER_AMULET.get()))) {
            return true;
        }
        return com.kaci.silverandcinder.compat.ModCompat.CURIOS && CuriosCompat.hasAmulet(player);
    }
}

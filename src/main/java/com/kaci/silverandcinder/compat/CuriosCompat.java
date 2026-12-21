package com.kaci.silverandcinder.compat;

import com.kaci.silverandcinder.ModItems;
import net.minecraft.world.entity.player.Player;
import top.theillusivec4.curios.api.CuriosApi;

public final class CuriosCompat {
    private CuriosCompat() {}

    public static boolean hasAmulet(Player player) {
        return CuriosApi.getCuriosInventory(player)
                .map(inv -> inv.isEquipped(ModItems.SILVER_AMULET.get()))
                .orElse(false);
    }
}

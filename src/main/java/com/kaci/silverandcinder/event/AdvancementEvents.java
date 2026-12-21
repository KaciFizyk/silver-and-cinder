package com.kaci.silverandcinder.event;

import com.kaci.silverandcinder.SilverAndCinder;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = SilverAndCinder.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class AdvancementEvents {

    private static final ResourceLocation SMITE_SILVER = new ResourceLocation(SilverAndCinder.MODID, "main/smite_silver");
    private static final TagKey<Item> SMITE_SILVER_TOOLS =
            TagKey.create(Registries.ITEM, new ResourceLocation(SilverAndCinder.MODID, "smite_silver_tools"));

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.player instanceof ServerPlayer player)) return;
        if (player.tickCount % 20 != 0) return;

        Advancement advancement = player.server.getAdvancements().getAdvancement(SMITE_SILVER);
        if (advancement == null) return;
        AdvancementProgress progress = player.getAdvancements().getOrStartProgress(advancement);
        if (progress.isDone()) return;
        if (!hasSmiteSilverAnywhere(player)) return;
        java.util.Iterator<String> remaining = progress.getRemainingCriteria().iterator();
        if (remaining.hasNext()) {
            player.getAdvancements().award(advancement, remaining.next());
        }
    }

    private static boolean hasSmiteSilverAnywhere(ServerPlayer player) {
        var inv = player.getInventory();
        for (int i = 0; i < inv.getContainerSize(); i++) {
            if (hasSmiteSilver(inv.getItem(i))) return true;
        }
        return hasSmiteSilver(player.containerMenu.getCarried());
    }

    private static boolean hasSmiteSilver(ItemStack stack) {
        return stack.is(SMITE_SILVER_TOOLS) && EnchantmentHelper.getItemEnchantmentLevel(Enchantments.SMITE, stack) >= 5;
    }
}

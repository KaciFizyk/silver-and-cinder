package com.kaci.silverandcinder.event;

import net.minecraft.core.Holder;
import net.minecraft.world.item.enchantment.Enchantment;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import com.kaci.silverandcinder.SilverAndCinder;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;

@EventBusSubscriber(modid = SilverAndCinder.MODID)
public class AdvancementEvents {

    private static final ResourceLocation SMITE_SILVER = ResourceLocation.fromNamespaceAndPath(SilverAndCinder.MODID, "main/smite_silver");
    private static final TagKey<Item> SMITE_SILVER_TOOLS =
            TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(SilverAndCinder.MODID, "smite_silver_tools"));

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        if (player.tickCount % 20 != 0) return;

        AdvancementHolder advancement = player.server.getAdvancements().get(SMITE_SILVER);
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
        Holder<Enchantment> smite = player.registryAccess().registryOrThrow(Registries.ENCHANTMENT)
                .getHolderOrThrow(Enchantments.SMITE);
        var inv = player.getInventory();
        for (int i = 0; i < inv.getContainerSize(); i++) {
            if (hasSmiteSilver(inv.getItem(i), smite)) return true;
        }
        return hasSmiteSilver(player.containerMenu.getCarried(), smite);
    }

    private static boolean hasSmiteSilver(ItemStack stack, Holder<Enchantment> smite) {
        return stack.is(SMITE_SILVER_TOOLS) && EnchantmentHelper.getItemEnchantmentLevel(smite, stack) >= 5;
    }
}

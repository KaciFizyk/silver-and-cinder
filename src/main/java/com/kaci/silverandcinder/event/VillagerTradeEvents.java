package com.kaci.silverandcinder.event;

import net.minecraft.world.item.trading.ItemCost;

import com.kaci.silverandcinder.ModBlocks;
import com.kaci.silverandcinder.ModItems;
import com.kaci.silverandcinder.SilverAndCinder;
import com.kaci.silverandcinder.worldgen.structure.MineMaps;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.event.village.VillagerTradesEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;

import java.util.List;
import java.util.Optional;

@EventBusSubscriber(modid = SilverAndCinder.MODID)
public class VillagerTradeEvents {
    private static final float PRICE_MULTIPLIER = 0.05f;
    private static final float MAP_PRICE_MULTIPLIER = 0.2f;

    @SubscribeEvent
    public static void addTrades(VillagerTradesEvent event) {
        VillagerProfession profession = event.getType();

        if (profession == VillagerProfession.CLERIC) {
            add(event, 2, buy(ModItems.ROSE_GOLD_INGOT.get(), 2, 12, 10));
        }
        if (profession == VillagerProfession.ARMORER
                || profession == VillagerProfession.TOOLSMITH
                || profession == VillagerProfession.WEAPONSMITH) {
            add(event, 2, buy(ModItems.BLACK_BRONZE_INGOT.get(), 2, 12, 10));
        }
        if (profession == VillagerProfession.LIBRARIAN) {
            add(event, 3, sell(ModBlocks.ROSE_GOLD_LANTERN.get(), 3, 1, 12, 5));
        }
        if (profession == VillagerProfession.CARTOGRAPHER) {
            add(event, 3, silverMineMap(13, 12, 10));
        }
        if (profession == VillagerProfession.FARMER) {
            add(event, 5, sell(ModItems.ROSE_GOLD_BERRIES.get(), 3, 3, 12, 30));
        }
    }

    private static void add(VillagerTradesEvent event, int level, VillagerTrades.ItemListing listing) {
        List<VillagerTrades.ItemListing> pool = event.getTrades().get(level);
        pool.add(listing);
    }

    private static VillagerTrades.ItemListing buy(ItemLike item, int count, int maxUses, int xp) {
        return (trader, random) -> new MerchantOffer(
                new ItemCost(item, count), new ItemStack(Items.EMERALD), maxUses, xp, PRICE_MULTIPLIER);
    }

    private static VillagerTrades.ItemListing sell(ItemLike item, int emeralds, int count, int maxUses, int xp) {
        return (trader, random) -> new MerchantOffer(
                new ItemCost(Items.EMERALD, emeralds), new ItemStack(item, count), maxUses, xp, PRICE_MULTIPLIER);
    }

    private static VillagerTrades.ItemListing silverMineMap(int emeralds, int maxUses, int xp) {
        return (trader, random) -> {
            ItemStack map = trader.level() instanceof ServerLevel level ? MineMaps.create(level, trader.blockPosition()) : null;
            return map == null ? null : new MerchantOffer(new ItemCost(Items.EMERALD, emeralds),
                    Optional.of(new ItemCost(Items.COMPASS)), map, maxUses, xp, MAP_PRICE_MULTIPLIER);
        };
    }
}

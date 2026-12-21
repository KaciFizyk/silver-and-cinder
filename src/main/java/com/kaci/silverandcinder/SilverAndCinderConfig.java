package com.kaci.silverandcinder;

import net.minecraftforge.common.ForgeConfigSpec;

public final class SilverAndCinderConfig {
    private SilverAndCinderConfig() {}

    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.DoubleValue SILVER_UNDEAD_DAMAGE_BONUS;
    public static final ForgeConfigSpec.DoubleValue SILVER_THORNS_CHANCE;
    public static final ForgeConfigSpec.DoubleValue SILVER_THORNS_DAMAGE;
    public static final ForgeConfigSpec.BooleanValue SILVER_FLOOR_REPELS_UNDEAD;
    public static final ForgeConfigSpec.BooleanValue SILVER_LIGHT_REPELS_UNDEAD;
    public static final ForgeConfigSpec.IntValue SILVER_LIGHT_RADIUS;
    public static final ForgeConfigSpec.IntValue SILVER_BELL_RADIUS;
    public static final ForgeConfigSpec.IntValue SILVER_BELL_GLOW_SECONDS;

    public static final ForgeConfigSpec.IntValue BLAZING_BASE_SECONDS;
    public static final ForgeConfigSpec.DoubleValue BLAZING_FIRE_ASPECT_MULTIPLIER;

    public static final ForgeConfigSpec.DoubleValue BARREL_BASE_POWER;
    public static final ForgeConfigSpec.DoubleValue BARREL_POWER_PER_CHARGE;
    public static final ForgeConfigSpec.IntValue BARREL_CHARGE_GUNPOWDER;
    public static final ForgeConfigSpec.IntValue BARREL_CHARGE_PYTHRACITE;
    public static final ForgeConfigSpec.IntValue BARREL_FUSE_TICKS;

    public static final ForgeConfigSpec.BooleanValue GEN_SILVER_ORE;
    public static final ForgeConfigSpec.BooleanValue GEN_SILVER_VEINS;
    public static final ForgeConfigSpec.BooleanValue GEN_ARGENTITE;
    public static final ForgeConfigSpec.BooleanValue GEN_PYTHRACITE;
    public static final ForgeConfigSpec.BooleanValue GEN_NETHER_QUARTZ_GEODES;
    public static final ForgeConfigSpec.BooleanValue GEN_SILVER_MINES;

    static {
        ForgeConfigSpec.Builder b = new ForgeConfigSpec.Builder();

        b.comment("Silver vs. undead").push("silver");
        SILVER_UNDEAD_DAMAGE_BONUS = b.comment("How much extra damage silver weapons and Silver Arrows deal to undead (0.25 = +25%)")
                .defineInRange("undeadDamageBonus", 0.25, 0.0, 10.0);
        SILVER_THORNS_CHANCE = b.comment("Chance per silver armor piece to hurt an undead melee attacker")
                .defineInRange("thornsChancePerPiece", 0.20, 0.0, 1.0);
        SILVER_THORNS_DAMAGE = b.comment("Damage dealt by each successful silver armor 'thorns' roll")
                .defineInRange("thornsDamage", 2.0, 0.0, 100.0);
        SILVER_FLOOR_REPELS_UNDEAD = b.comment("Undead mobs avoid paths over silver blocks")
                .define("floorRepelsUndead", true);
        SILVER_LIGHT_REPELS_UNDEAD = b.comment("Undead mobs flee from a lit Silver Lamp or a Silver Lantern")
                .define("lightRepelsUndead", true);
        SILVER_LIGHT_RADIUS = b.comment("Distance (blocks) at which undead mobs notice silver light and flee")
                .defineInRange("lightRadius", 6, 1, 32);
        SILVER_BELL_RADIUS = b.comment("Radius (blocks) in which a Silver Bell makes undead mobs glow")
                .defineInRange("bellRadius", 32, 1, 128);
        SILVER_BELL_GLOW_SECONDS = b.comment("How long undead mobs glow after a Silver Bell rings (seconds)")
                .defineInRange("bellGlowSeconds", 10, 1, 600);
        b.pop();

        b.comment("Blazesteel and Cindersteel tools").push("blazing");
        BLAZING_BASE_SECONDS = b.comment("How long a target burns when hit without Fire Aspect (seconds)")
                .defineInRange("baseBurnSeconds", 2, 0, 60);
        BLAZING_FIRE_ASPECT_MULTIPLIER = b.comment("Multiplier for Fire Aspect burn time")
                .defineInRange("fireAspectMultiplier", 1.5, 1.0, 10.0);
        b.pop();

        b.comment("Explosive Barrel").push("explosive_barrel");
        BARREL_BASE_POWER = b.comment("Explosion power of an empty barrel (TNT = 4)")
                .defineInRange("basePower", 3.0, 0.0, 50.0);
        BARREL_POWER_PER_CHARGE = b.comment("Extra power per charge point (max = 40)")
                .defineInRange("powerPerCharge", 0.5, 0.0, 5.0);
        BARREL_CHARGE_GUNPOWDER = b.comment("Charge points added by one Gunpowder")
                .defineInRange("chargePerGunpowder", 1, 1, 40);
        BARREL_CHARGE_PYTHRACITE = b.comment("Charge points added by one Pythracite")
                .defineInRange("chargePerPythracite", 2, 1, 40);
        BARREL_FUSE_TICKS = b.comment("Fuse time in ticks after igniting (20 ticks = 1 s). TNT uses 80")
                .defineInRange("fuseTicks", 140, 20, 600);
        b.pop();

        b.comment("World generation").push("worldgen");
        GEN_SILVER_ORE = b.comment("Generate silver ore")
                .define("silverOre", true);
        GEN_SILVER_VEINS = b.comment("Generate silver veins")
                .define("silverVeins", true);
        GEN_ARGENTITE = b.comment("Generate argentite blobs")
                .define("argentite", true);
        GEN_PYTHRACITE = b.comment("Generate pythracite ore in the Nether")
                .define("pythraciteOre", true);
        GEN_NETHER_QUARTZ_GEODES = b.comment("Generate quartz geodes in the Nether")
                .define("netherQuartzGeodes", true);
        GEN_SILVER_MINES = b.comment("Generate Abandoned Silver Mines in mountains",
                        "Caution: the Silver Amulet can only be found in these mines")
                .define("silverMines", true);
        b.pop();

        SPEC = b.build();
    }

    public static double get(ForgeConfigSpec.DoubleValue value) {
        try { return value.get(); } catch (IllegalStateException e) { return value.getDefault(); }
    }

    public static int get(ForgeConfigSpec.IntValue value) {
        try { return value.get(); } catch (IllegalStateException e) { return value.getDefault(); }
    }

    public static boolean get(ForgeConfigSpec.BooleanValue value) {
        try { return value.get(); } catch (IllegalStateException e) { return value.getDefault(); }
    }
}

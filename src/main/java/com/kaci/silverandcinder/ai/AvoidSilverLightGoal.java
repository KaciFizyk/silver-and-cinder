package com.kaci.silverandcinder.ai;

import com.kaci.silverandcinder.ModPoiTypes;
import com.kaci.silverandcinder.SilverAndCinderConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.entity.ai.village.poi.PoiManager;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;
import java.util.Optional;

/**
 * Nieumarły ucieka od srebrnego światła - działa jak vanillowy AvoidEntityGoal (creeper i kot),
 * tylko źródłem strachu jest blok (POI), a nie istota:
 * - sprawdzanie przy każdej ocenie celów AI (bez losowego opóźnienia),
 * - światło musi być widoczne (linia wzroku, jak w vanilli),
 * - szybkość 1.0, a blisko światła (< 7 bloków) 1.2 - jak creeper uciekający od kota.
 */
public class AvoidSilverLightGoal extends Goal {
    /** Odległość, poniżej której mob przyspiesza (vanilla: 7 bloków -> 49 w kwadracie). */
    private static final double SPRINT_DISTANCE_SQR = 7 * 7;

    private final PathfinderMob mob;
    private final double walkSpeed;
    private final double sprintSpeed;
    private Path path;
    private Vec3 lightPos;

    public AvoidSilverLightGoal(PathfinderMob mob, double walkSpeed, double sprintSpeed) {
        this.mob = mob;
        this.walkSpeed = walkSpeed;
        this.sprintSpeed = sprintSpeed;
        setFlags(EnumSet.of(Flag.MOVE));   // ten cel steruje ruchem - przerywa inne cele ruchu (np. pościg za graczem)
    }

    @Override
    public boolean canUse() {
        if (!(mob.level() instanceof ServerLevel level)) return false;

        // najbliższe srebrne światło w promieniu, które mob WIDZI (drugi predykat filtruje pozycje)
        Optional<BlockPos> light = level.getPoiManager().findClosest(
                holder -> holder.is(ModPoiTypes.SILVER_LIGHT.getKey()),
                this::canSee,
                mob.blockPosition(),
                SilverAndCinderConfig.get(SilverAndCinderConfig.SILVER_LIGHT_RADIUS),
                PoiManager.Occupancy.ANY);
        if (light.isEmpty()) return false;

        Vec3 center = Vec3.atCenterOf(light.get());
        // losowy punkt do 16 bloków dalej (±7 w pionie), w kierunku od światła - ta sama funkcja co w vanilli
        Vec3 away = DefaultRandomPos.getPosAway(mob, 16, 7, center);
        if (away == null || away.distanceToSqr(center) < mob.distanceToSqr(center)) return false;

        path = mob.getNavigation().createPath(away.x, away.y, away.z, 0);
        if (path == null) return false;
        lightPos = center;
        return true;
    }

    /**
     * Linia wzroku: promień od oczu moba do środka bloku światła. Jeśli po drodze trafi w inny blok
     * (ściana, szkło - tak jak w vanillowym hasLineOfSight), mob światła nie widzi.
     */
    private boolean canSee(BlockPos pos) {
        Vec3 eyes = mob.getEyePosition();
        Vec3 target = Vec3.atCenterOf(pos);
        BlockHitResult hit = mob.level().clip(new ClipContext(eyes, target,
                ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, mob));
        return hit.getType() == HitResult.Type.MISS || hit.getBlockPos().equals(pos);
    }

    @Override
    public boolean canContinueToUse() {
        return !mob.getNavigation().isDone();
    }

    @Override
    public void start() {
        mob.getNavigation().moveTo(path, walkSpeed);
    }

    @Override
    public void stop() {
        path = null;
        lightPos = null;
    }

    /** Co tick podczas ucieczki: blisko światła biegnie szybciej (jak creeper przy kocie). */
    @Override
    public void tick() {
        if (lightPos == null) return;
        double speed = mob.distanceToSqr(lightPos) < SPRINT_DISTANCE_SQR ? sprintSpeed : walkSpeed;
        mob.getNavigation().setSpeedModifier(speed);
    }
}

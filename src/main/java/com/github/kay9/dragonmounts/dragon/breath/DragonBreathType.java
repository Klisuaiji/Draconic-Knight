package com.github.kay9.dragonmounts.dragon.breath;

import com.github.kay9.dragonmounts.DragonMountsLegacy;
import com.github.kay9.dragonmounts.dragon.DragonBreed;
import com.github.kay9.dragonmounts.dragon.TameableDragon;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.Nullable;

import java.util.Map;

/**
 * The four breath weapons a dragon can use while ridden.
 * <p>
 * Which breath a dragon has is bound to its breed id, so no extra data is needed in the breed json
 * and existing packs stay compatible.
 */
public enum DragonBreathType
{
    FIRE,
    ICE,
    WATER,
    AIR;

    private static final Map<ResourceLocation, DragonBreathType> BY_BREED = Map.ofEntries(
            Map.entry(DragonMountsLegacy.id("fire"), FIRE),
            Map.entry(DragonMountsLegacy.id("nether"), FIRE),
            Map.entry(DragonMountsLegacy.id("sunlight"), FIRE),
            Map.entry(DragonMountsLegacy.id("wither"), FIRE),

            Map.entry(DragonMountsLegacy.id("ice"), ICE),
            Map.entry(DragonMountsLegacy.id("moonlight"), ICE),
            Map.entry(DragonMountsLegacy.id("ghost"), ICE),

            Map.entry(DragonMountsLegacy.id("water"), WATER),

            Map.entry(DragonMountsLegacy.id("storm"), AIR),
            Map.entry(DragonMountsLegacy.id("aether"), AIR),
            Map.entry(DragonMountsLegacy.id("enchant"), AIR),
            Map.entry(DragonMountsLegacy.id("end"), AIR)
    );

    @Nullable
    public static DragonBreathType of(@Nullable Holder<DragonBreed> breed)
    {
        if (breed == null || breed.unwrapKey().isEmpty()) return null;
        return BY_BREED.get(breed.unwrapKey().get().location());
    }

    public ParticleOptions particle()
    {
        return switch (this)
        {
            case FIRE -> ParticleTypes.FLAME;
            case ICE -> ParticleTypes.SNOWFLAKE;
            case WATER -> ParticleTypes.SPLASH;
            case AIR -> ParticleTypes.CLOUD;
        };
    }

    /**
     * Applies one tick worth of breath damage to a target caught inside the cone.
     */
    public void hit(TameableDragon dragon, LivingEntity target, double dirX, double dirZ)
    {
        var sources = dragon.damageSources();
        switch (this)
        {
            case FIRE ->
            {
                target.hurt(sources.inFire(), 4f);
                target.igniteForSeconds(5);
            }
            case ICE ->
            {
                target.hurt(sources.freeze(), 3f);
                target.setTicksFrozen(Math.min(target.getTicksRequiredToFreeze(), target.getTicksFrozen() + 60));
            }
            case WATER ->
            {
                target.hurt(sources.drown(), 3f);
                target.extinguishFire();
            }
            case AIR ->
            {
                target.hurt(sources.flyIntoWall(), 3f);
                target.push(dirX * 0.9, 0.35, dirZ * 0.9);
                target.hurtMarked = true;
            }
        }
    }
}

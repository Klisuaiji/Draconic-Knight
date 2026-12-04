package com.github.kay9.dragonmounts.dragon.breath;

import com.github.kay9.dragonmounts.DragonMountsLegacy;
import com.github.kay9.dragonmounts.dragon.DragonBreed;
import com.github.kay9.dragonmounts.dragon.TameableDragon;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.Nullable;

import java.util.Map;

/**
 * The breath weapon a dragon can use while ridden.
 * <p>
 * Every shipped breed has exactly one, bound to its breed id, so no extra data is needed in the
 * breed json and third-party packs simply opt out (a breed without an entry has no breath).
 */
public enum DragonBreathType
{
    /** Ender dragon: armour-piercing dragon breath. */
    ENDER,
    /** Netherfire dragon: fire and lingering burn. */
    NETHER_FIRE,
    /** Nature spirit dragon: poison plus hunger. */
    POISON,
    /** Frost dragon: freezing damage and slowed movement. */
    FROST,
    /** Gravelwind dragon: gale that shoves targets away. */
    GALE,
    /** Sky realm dragon: lightning strike plus a shockwave. */
    SKY;

    private static final Map<ResourceLocation, DragonBreathType> BY_BREED = Map.of(
            DragonMountsLegacy.id("end"), ENDER,
            DragonMountsLegacy.id("nether"), NETHER_FIRE,
            DragonMountsLegacy.id("forest"), POISON,
            DragonMountsLegacy.id("ice"), FROST,
            DragonMountsLegacy.id("storm"), GALE,
            DragonMountsLegacy.id("aether"), SKY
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
            case ENDER -> ParticleTypes.DRAGON_BREATH;
            case NETHER_FIRE -> ParticleTypes.FLAME;
            case POISON -> ParticleTypes.ITEM_SLIME;
            case FROST -> ParticleTypes.SNOWFLAKE;
            case GALE -> ParticleTypes.CLOUD;
            case SKY -> ParticleTypes.ELECTRIC_SPARK;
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
            case ENDER -> target.hurt(sources.dragonBreath(), 4f);
            case NETHER_FIRE ->
            {
                target.hurt(sources.inFire(), 4f);
                target.igniteForSeconds(5);
            }
            case POISON ->
            {
                target.hurt(sources.magic(), 2f);
                target.addEffect(new MobEffectInstance(MobEffects.POISON, 120, 0), dragon);
                target.addEffect(new MobEffectInstance(MobEffects.HUNGER, 200, 1), dragon);
            }
            case FROST ->
            {
                target.hurt(sources.freeze(), 3f);
                target.setTicksFrozen(Math.min(target.getTicksRequiredToFreeze(), target.getTicksFrozen() + 60));
                target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 80, 1), dragon);
            }
            case GALE ->
            {
                target.hurt(sources.flyIntoWall(), 2f);
                target.push(dirX * 1.4, 0.5, dirZ * 1.4);
                target.hurtMarked = true;
            }
            case SKY ->
            {
                target.hurt(sources.lightningBolt(), 4f);
                target.push(dirX * 0.6, 0.3, dirZ * 0.6);
                target.hurtMarked = true;
            }
        }
    }
}

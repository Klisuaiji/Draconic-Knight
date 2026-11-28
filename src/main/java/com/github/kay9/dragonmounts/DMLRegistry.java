package com.github.kay9.dragonmounts;

import com.github.kay9.dragonmounts.data.loot.DragonEggLootMod;
import com.github.kay9.dragonmounts.data.loot.conditions.RandomChanceByConfig;
import com.github.kay9.dragonmounts.dragon.DragonBreed;
import com.github.kay9.dragonmounts.dragon.DragonSpawnEgg;
import com.github.kay9.dragonmounts.dragon.TameableDragon;
import com.github.kay9.dragonmounts.dragon.abilities.*;
import com.github.kay9.dragonmounts.dragon.egg.HatchableEggBlock;
import com.github.kay9.dragonmounts.dragon.egg.HatchableEggBlockEntity;
import com.github.kay9.dragonmounts.dragon.egg.habitats.*;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.Holder;
import net.minecraft.network.syncher.EntityDataSerializer;

import java.util.Optional;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

import static net.neoforged.neoforge.registries.NeoForgeRegistries.Keys;

public class DMLRegistry
{
    protected static void init(IEventBus bus)
    {
        REGISTRIES.values().forEach(r -> r.register(bus));
        REGISTRIES.clear(); // Registration happens once, no need to stick around.
    }

    private static final Map<ResourceKey<? extends Registry<?>>, DeferredRegister<?>> REGISTRIES = new HashMap<>();

    public static final DeferredHolder<Block, HatchableEggBlock> EGG_BLOCK = register("dragon_egg", Registries.BLOCK, HatchableEggBlock::new);

    public static final DeferredHolder<Item, HatchableEggBlock.Item> EGG_BLOCK_ITEM = register(EGG_BLOCK.getId().getPath(), Registries.ITEM, HatchableEggBlock.Item::new);
    public static final DeferredHolder<Item, DragonSpawnEgg> SPAWN_EGG = register("spawn_egg", Registries.ITEM, DragonSpawnEgg::new);

    public static final DeferredHolder<SoundEvent, SoundEvent> DRAGON_AMBIENT_SOUND = sound("entity.dragon.ambient");
    public static final DeferredHolder<SoundEvent, SoundEvent> DRAGON_STEP_SOUND = sound("entity.dragon.step");
    public static final DeferredHolder<SoundEvent, SoundEvent> DRAGON_DEATH_SOUND = sound("entity.dragon.death");
    public static final DeferredHolder<SoundEvent, SoundEvent> GHOST_DRAGON_AMBIENT = sound("entity.dragon.ambient.ghost");

    public static final DeferredHolder<EntityType<?>, EntityType<TameableDragon>> DRAGON = register("dragon", Registries.ENTITY_TYPE, () -> EntityType.Builder.of(TameableDragon::new, MobCategory.CREATURE).sized(TameableDragon.BASE_WIDTH, TameableDragon.BASE_HEIGHT).eyeHeight(3.375f).clientTrackingRange(10).updateInterval(3).build(DragonMountsLegacy.MOD_ID + ":dragon"));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<HatchableEggBlockEntity>> EGG_BLOCK_ENTITY = register("dragon_egg", Registries.BLOCK_ENTITY_TYPE, () -> BlockEntityType.Builder.of(HatchableEggBlockEntity::new, EGG_BLOCK.get()).build(null));

    public static final DeferredHolder<MapCodec<? extends IGlobalLootModifier>, MapCodec<DragonEggLootMod>> EGG_LOOT_MODIFIER = register("dragon_egg_loot", Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, () -> DragonEggLootMod.CODEC);

    public static final DeferredHolder<LootItemConditionType, LootItemConditionType> RANDOM_CHANCE_CONFIG_CONDITION = register("random_chance_by_config", Registries.LOOT_CONDITION_TYPE, () -> new LootItemConditionType(RandomChanceByConfig.CODEC));

    public static final DeferredHolder<EntityDataSerializer<?>, EntityDataSerializer<Optional<Holder<DragonBreed>>>> DRAGON_BREED_SERIALIZER = register("dragon_breed", Keys.ENTITY_DATA_SERIALIZERS, () -> TameableDragon.DRAGON_BREED_SERIALIZER);

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Holder<DragonBreed>>> DRAGON_BREED_COMPONENT = register("dragon_breed", Registries.DATA_COMPONENT_TYPE, () -> DataComponentType.<Holder<DragonBreed>>builder().persistent(DragonBreed.CODEC).networkSynchronized(DragonBreed.STREAM_CODEC).build());

    // Dragon ability types
    // unnecessary to store these
    static
    {
        register("frost_walker", Ability.REGISTRY_KEY, () -> FrostWalkerAbility.CODEC);
        register("green_toes", Ability.REGISTRY_KEY, () -> GreenToesAbility.CODEC);
        register("snow_stepper", Ability.REGISTRY_KEY, () -> SnowStepperAbility.CODEC);
        register("hot_feet", Ability.REGISTRY_KEY, () -> HotFeetAbility.CODEC);
        register("reaper_step", Ability.REGISTRY_KEY, () -> ReaperStepAbility.CODEC);
        register("hydro_step", Ability.REGISTRY_KEY, () -> HydroStepAbility.CODEC);
    }

    // Dragon egg habitat types
    // unnecessary to store these
    static
    {
        register("picky", Habitat.REGISTRY_KEY, () -> PickyHabitat.CODEC);
        register("biome", Habitat.REGISTRY_KEY, () -> BiomeHabitat.CODEC);
        register("in_fluid", Habitat.REGISTRY_KEY, () -> FluidHabitat.CODEC);
        register("world_height", Habitat.REGISTRY_KEY, () -> HeightHabitat.CODEC);
        register("light", Habitat.REGISTRY_KEY, () -> LightHabitat.CODEC);
        register("nearby_blocks", Habitat.REGISTRY_KEY, () -> NearbyBlocksHabitat.CODEC);
        register("dragon_breath", Habitat.REGISTRY_KEY, () -> DragonBreathHabitat.CODEC);

    }

    private static DeferredHolder<SoundEvent, SoundEvent> sound(String name)
    {
        return register(name, Registries.SOUND_EVENT, () -> SoundEvent.createVariableRangeEvent(DragonMountsLegacy.id(name)));
    }

    @SuppressWarnings("unchecked")
    private static <T, I extends T> DeferredHolder<T, I> register(String name, ResourceKey<Registry<T>> forType, Supplier<I> sup)
    {
        // NeoForge's DeferredRegister accepts a ResourceKey for both vanilla and
        // modded registries; the registry instance is resolved when the bus fires.
        var registry = (DeferredRegister<T>) REGISTRIES.computeIfAbsent(forType, t ->
                DeferredRegister.create(forType, DragonMountsLegacy.MOD_ID));
        return registry.register(name, sup);
    }
}

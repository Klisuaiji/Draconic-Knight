package com.github.kay9.dragonmounts.data.providers;

import com.github.kay9.dragonmounts.DragonMountsLegacy;
import com.github.kay9.dragonmounts.client.DragonModel;
import com.github.kay9.dragonmounts.dragon.DragonBreed;
import com.google.gson.JsonParseException;
import com.mojang.serialization.JsonOps;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.DataProvider;

import java.util.concurrent.CompletableFuture;

public class ModelPropertiesProvider implements DataProvider
{
    private final DataGenerator gen;

    public ModelPropertiesProvider(DataGenerator gen)
    {
        this.gen = gen;
    }

    @Override
    public CompletableFuture<?> run(CachedOutput pOutput)
    {
        return CompletableFuture.allOf(
                // Properties(middleTailScales, tailHorns, thinLegs)
                // End: slender silhouette, horned tail, narrow legs.
                save(pOutput, DragonBreed.BuiltIn.END.location().getPath(), new DragonModel.Properties(false, true, true)),
                // Forest: baseline stocky body.
                save(pOutput, DragonBreed.BuiltIn.FOREST.location().getPath(), new DragonModel.Properties(false, false, false)),
                // Ice: scaled tail, thin legs.
                save(pOutput, DragonBreed.BuiltIn.ICE.location().getPath(), new DragonModel.Properties(true, false, true)),
                // Nether: the heaviest build, scales and horns.
                save(pOutput, DragonBreed.BuiltIn.NETHER.location().getPath(), new DragonModel.Properties(true, true, false)),
                // Storm: light-boned flyer.
                save(pOutput, DragonBreed.BuiltIn.STORM.location().getPath(), new DragonModel.Properties(false, false, true)),
                // Sky realm: imperial build, scales and horns.
                save(pOutput, DragonBreed.BuiltIn.AETHER.location().getPath(), new DragonModel.Properties(true, true, false)));
    }

    private CompletableFuture<?> save(CachedOutput cache, String id, DragonModel.Properties instance)
    {
        var jsonObj = DragonModel.Properties.CODEC.encodeStart(JsonOps.INSTANCE, instance).getOrThrow(JsonParseException::new);
        var path = gen.getPackOutput().getOutputFolder().resolve("assets/" + DragonMountsLegacy.MOD_ID + "/models/entity/dragon/breed/properties/" + id + ".json");
        return DataProvider.saveStable(cache, jsonObj, path);
    }

    @Override
    public String getName()
    {
        return DragonMountsLegacy.MOD_ID + ": Dragon Model Properties";
    }
}

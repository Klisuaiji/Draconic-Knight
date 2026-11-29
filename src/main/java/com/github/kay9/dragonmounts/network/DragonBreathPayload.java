package com.github.kay9.dragonmounts.network;

import com.github.kay9.dragonmounts.DragonMountsLegacy;
import com.github.kay9.dragonmounts.dragon.TameableDragon;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

/**
 * Sent by the rider when they press the breath key. The server is the authority:
 * it checks the dragon's cooldown and resolves the cone.
 */
public record DragonBreathPayload() implements CustomPacketPayload
{
    public static final CustomPacketPayload.Type<DragonBreathPayload> TYPE =
            new CustomPacketPayload.Type<>(DragonMountsLegacy.id("dragon_breath"));

    public static final StreamCodec<RegistryFriendlyByteBuf, DragonBreathPayload> STREAM_CODEC =
            StreamCodec.of((buf, payload) -> { }, buf -> new DragonBreathPayload());

    public static void handle(DragonBreathPayload payload, IPayloadContext context)
    {
        context.enqueueWork(() ->
        {
            if (context.player() instanceof ServerPlayer player
                    && player.getVehicle() instanceof TameableDragon dragon)
                dragon.startBreath();
        });
    }

    @Override
    public CustomPacketPayload.Type<? extends CustomPacketPayload> type()
    {
        return TYPE;
    }
}

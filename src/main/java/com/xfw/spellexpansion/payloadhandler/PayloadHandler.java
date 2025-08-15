package com.xfw.spellexpansion.payloadhandler;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.EventBusSubscriber.Bus;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

import com.xfw.spellexpansion.SpellExpansion;

@EventBusSubscriber(bus = Bus.MOD, modid = SpellExpansion.MODID)
public class PayloadHandler {
    public PayloadHandler() {
    }

    @SubscribeEvent
    public static void register(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar payloadRegistrar = event.registrar(SpellExpansion.MODID).versioned("1").optional();
        payloadRegistrar.playToClient(MessageParticle.TYPE, MessageParticle.STREAM_CODEC, MessageParticle::handle);
        payloadRegistrar.playToClient(MessageParticleLine.TYPE, MessageParticleLine.STREAM_CODEC, MessageParticleLine::handle);
    }

}

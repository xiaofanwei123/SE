package com.xfw.spellexpansion;


import com.xfw.spellexpansion.particle.XParticleRegistry;
import com.xfw.spellexpansion.registry.*;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

@Mod(SpellExpansion.MODID)
public class SpellExpansion {

    public static final String MODID = "spellexpansion";

    public static final Logger LOGGER = LogUtils.getLogger();

    public SpellExpansion(IEventBus modEventBus, ModContainer modContainer) {
        NeoForge.EVENT_BUS.register(this);
        XMobEffectRegistry.MOB_EFFECTS.register(modEventBus);
        XItemRegistry.ITEMS.register(modEventBus);
        XParticleRegistry.PARTICLE_TYPES.register(modEventBus);
        XSpellRegistry.SPELLS.register(modEventBus);
        XEntityRegistry.ENTITIES.register(modEventBus);
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        LOGGER.info("HELLO from server starting");
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(SpellExpansion.MODID, path);
    }

}

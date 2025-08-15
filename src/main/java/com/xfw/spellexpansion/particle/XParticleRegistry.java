package com.xfw.spellexpansion.particle;

import com.xfw.spellexpansion.SpellExpansion;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class XParticleRegistry {
    public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES;
    public static final Supplier<SimpleParticleType> BLACK_NOTE_PARTICLE;

    static {
        PARTICLE_TYPES = DeferredRegister.create(Registries.PARTICLE_TYPE, SpellExpansion.MODID);
        BLACK_NOTE_PARTICLE = PARTICLE_TYPES.register("purple_note", () -> {
            return new SimpleParticleType(false);
        });
    }

}

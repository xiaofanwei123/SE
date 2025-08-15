package com.xfw.spellexpansion.mixin;

import com.xfw.spellexpansion.utils.XPetAttributesHelper;
import com.xfw.spellexpansion.particle.XParticleRegistry;
import com.xfw.spellexpansion.registry.XMobEffectRegistry;
import net.alshanex.alshanex_familiars.entity.sound.MusicBolt;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(MusicBolt.class)
public class MusicBoltMixin {

    @ModifyArg(
            method = "impactParticles",
            at = @At(
                    value = "INVOKE",
                    target = "Lio/redspace/ironsspellbooks/capabilities/magic/MagicManager;spawnParticles(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDDZ)V",
                    remap = false//TODO
            ),
            index = 1 //ParticleOptions
    )
    private ParticleOptions spellexpansion$swapParticle(ParticleOptions original) {
        MusicBolt self = (MusicBolt) (Object) this;
        var owner = self.getOwner();
        if (owner instanceof LivingEntity living && XPetAttributesHelper.isWearingCustomSpellbook(living)) {
            return XParticleRegistry.BLACK_NOTE_PARTICLE.get();
        }
        return original;
    }


    @ModifyArg(
            method = "onHitEntity",
            at = @At(
                    value = "INVOKE",
                    target = "Lio/redspace/ironsspellbooks/damage/DamageSources;applyDamage(Lnet/minecraft/world/entity/Entity;FLnet/minecraft/world/damagesource/DamageSource;)Z",
                    remap = false
            ),
            index = 1 //修改damage
    )
    private float spellexpansion$modifyDamage(float originalDamage) {
        MusicBolt self = (MusicBolt) (Object) this;
        Entity owner = self.getOwner();
        if (owner instanceof LivingEntity living && XPetAttributesHelper.isWearingCustomSpellbook(living)) {
            return originalDamage * 6f;
        }else {
            return originalDamage;
        }
    }

    @ModifyArg(
            method = "onHitEntity",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;addEffect(Lnet/minecraft/world/effect/MobEffectInstance;)Z"
            ),
            index = 0 //修改MobEffectInstance
    )
    private MobEffectInstance spellexpansion$modifyEffect(MobEffectInstance originalEffect) {
        MusicBolt self = (MusicBolt) (Object) this;
        Entity owner = self.getOwner();
        if (owner instanceof LivingEntity living && XPetAttributesHelper.isWearingCustomSpellbook(living)) {
            return new MobEffectInstance(XMobEffectRegistry.FEEL_GROGGY, 500, 1);
        }
        else {
            return originalEffect;
        }

    }
}

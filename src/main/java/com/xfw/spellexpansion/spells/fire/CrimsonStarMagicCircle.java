package com.xfw.spellexpansion.spells.fire;

import com.sammy.malum.registry.common.MalumSoundEvents;
import com.sammy.malum.registry.common.MalumSpiritTypes;
import com.sammy.malum.visual_effects.SpiritLightSpecs;
import com.xfw.spellexpansion.SpellExpansion;
import com.xfw.spellexpansion.entity.CrimsonStarMagicCircleEntity;
import com.xfw.spellexpansion.spells.XSpellAnimations;
import io.redspace.ironsspellbooks.api.config.DefaultConfig;
import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.api.registry.SchoolRegistry;
import io.redspace.ironsspellbooks.api.spells.*;
import io.redspace.ironsspellbooks.api.util.AnimationHolder;
import io.redspace.ironsspellbooks.api.util.Utils;
import io.redspace.ironsspellbooks.capabilities.magic.SyncedSpellData;
import io.redspace.ironsspellbooks.registries.SoundRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import team.lodestar.lodestone.handlers.RenderHandler;
import team.lodestar.lodestone.systems.particle.ParticleEffectSpawner;
import team.lodestar.lodestone.systems.particle.builder.AbstractParticleBuilder;
import team.lodestar.lodestone.systems.particle.render_types.LodestoneWorldParticleRenderType;

import java.util.List;
import java.util.Optional;

@AutoSpellConfig
public class CrimsonStarMagicCircle extends AbstractSpell {
    private final ResourceLocation spellId = SpellExpansion.id("crimson_star_magic_circle");
    private final DefaultConfig defaultConfig;

    public List<MutableComponent> getUniqueInfo(int spellLevel, LivingEntity caster) {
        return List.of(Component.translatable("ui.irons_spellbooks.damage", new Object[]{Utils.stringTruncation((double)this.getDamage(spellLevel, caster), 2)}),
                Component.translatable("ui.irons_spellbooks.radius", new Object[]{this.getRadius(spellLevel, caster)}));
    }

    public CrimsonStarMagicCircle() {
        this.defaultConfig = (new DefaultConfig()).setMinRarity(SpellRarity.LEGENDARY).setSchoolResource(SchoolRegistry.FIRE_RESOURCE).setMaxLevel(3).setCooldownSeconds(40).build();
        this.manaCostPerLevel = 20;
        this.baseSpellPower = 1;
        this.spellPowerPerLevel = 1;
        this.castTime = 32;
        this.baseManaCost = 170;
    }

    public AnimationHolder getCastStartAnimation() {
        return XSpellAnimations.SCYTHE_FULL_SPIN_CLOCKWISE;
    }

    public AnimationHolder getCastFinishAnimation() {
            return AnimationHolder.none();
    }
    @Override
    public boolean allowLooting() {
        return false;
    }
    public boolean allowCrafting() {
        return false;
    }

    public boolean canBeCraftedBy(Player player) {
        return false;
    }

    public boolean canBeInterrupted(Player player) {
        return false;
    }

    public CastType getCastType() {
        return CastType.LONG;
    }

    public DefaultConfig getDefaultConfig() {
        return this.defaultConfig;
    }

    public ResourceLocation getSpellResource() {
        return this.spellId;
    }

    public Optional<SoundEvent> getCastStartSound() {
        return Optional.of((SoundEvent)SoundRegistry.RAISE_HELL_PREPARE.get());
    }

    public Optional<SoundEvent> getCastFinishSound() {
        return Optional.of((SoundEvent) MalumSoundEvents.SCYTHE_THROW.get());
    }

    public boolean stopSoundOnCancel() {
        return true;
    }

    public void onCast(Level level, int spellLevel, LivingEntity entity, CastSource castSource, MagicData playerMagicData) {
        double x =  entity.getX();
        double y =  entity.getY();
        double z =  entity.getZ();
        BlockPos blockpos = BlockPos.containing(x, entity.getY(), z);
        level.addFreshEntity(new CrimsonStarMagicCircleEntity(level, x, blockpos.getY(), z,50, 100,  getRadius(spellLevel,entity)/2F , getDamage(spellLevel,entity),  entity));
        super.onCast(level, spellLevel, entity, castSource, playerMagicData);
    }

    public static void ambientParticles(LivingEntity entity, SyncedSpellData spellData) {
        Vec3 vec3 = entity.getBoundingBox().getCenter();
        for(int i = 0; i < 2; ++i) {
            Vec3 pos = vec3.add(Utils.getRandomVec3(entity.getBbHeight() * 2.0F));
            Vec3 motion = vec3.subtract(pos).scale(0.08F);
            ParticleEffectSpawner lightSpecs = SpiritLightSpecs.spiritLightSpecs(entity.level(), pos, MalumSpiritTypes.INFERNAL_SPIRIT);
                        lightSpecs.getBuilder().modifyData(AbstractParticleBuilder::getScaleData, (d) -> {
                        d.multiplyValue(1F);
                    })
                    .setRenderTarget(RenderHandler.LATE_DELAYED_RENDER).multiplyLifetime(2F).setRenderType(LodestoneWorldParticleRenderType.LUMITRANSPARENT).enableForcedSpawn().setMotion(motion);
                    lightSpecs.spawnParticles();
        }
    }

    public float getDamage(int spellLevel, LivingEntity caster) {
        return 5.0F + this.getSpellPower(spellLevel, caster);
    }

    public int getRadius(int spellLevel, LivingEntity caster) {
        return (int)this.getSpellPower(spellLevel, caster);
    }
}

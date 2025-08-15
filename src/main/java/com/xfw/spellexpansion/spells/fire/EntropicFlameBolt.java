
package com.xfw.spellexpansion.spells.fire;

import com.sammy.malum.common.entity.bolt.EntropicFlameBoltEntity;
import com.sammy.malum.registry.common.MalumSoundEvents;
import com.sammy.malum.registry.common.item.MalumItems;
import com.xfw.spellexpansion.SpellExpansion;
import io.redspace.ironsspellbooks.api.config.DefaultConfig;
import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.api.registry.SchoolRegistry;
import io.redspace.ironsspellbooks.api.spells.*;
import io.redspace.ironsspellbooks.api.util.Utils;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.List;
import java.util.Optional;

@AutoSpellConfig
public class EntropicFlameBolt extends AbstractSpell {
    private final ResourceLocation spellId = SpellExpansion.id("entropic_flame_bolt");
    private final DefaultConfig defaultConfig;

    public List<MutableComponent> getUniqueInfo(int spellLevel, LivingEntity caster) {
        return List.of(Component.translatable("ui.irons_spellbooks.damage",
                new Object[]{Utils.stringTruncation((double)this.getDamage(spellLevel, caster), 2)}));
    }

    public EntropicFlameBolt() {
        this.defaultConfig = (new DefaultConfig()).setMinRarity(SpellRarity.RARE).setSchoolResource(SchoolRegistry.FIRE_RESOURCE).setMaxLevel(5).setCooldownSeconds(20.0).build();
        this.manaCostPerLevel = 20;
        this.baseSpellPower = 1;
        this.spellPowerPerLevel = 1;
        this.castTime = 25;
        this.baseManaCost = 100;
    }

    public CastType getCastType() {
        return CastType.LONG;
    }

    @Override
    public boolean allowLooting() {
        return false;
    }

    public boolean canBeCraftedBy(Player player) {
        return player.getMainHandItem().is(MalumItems.UNWINDING_CHAOS);
    }

    public DefaultConfig getDefaultConfig() {
        return this.defaultConfig;
    }

    public ResourceLocation getSpellResource() {
        return this.spellId;
    }

    public Optional<SoundEvent> getCastStartSound() {
        return Optional.of((SoundEvent) MalumSoundEvents.STAFF_CHARGED.get());
    }

    public Optional<SoundEvent> getCastFinishSound() {
        return Optional.of((SoundEvent) MalumSoundEvents.STAFF_CHARGED.get());
    }

    public void onCast(Level level, int spellLevel, LivingEntity player, CastSource castSource, MagicData playerMagicData) {
        spellLevel = spellLevel*2-1;
        for(int i = 0; i < spellLevel; ++i) {
            int ceil = Mth.ceil((float)i / 2.0F);
            int spawnDelay = 1 + ceil * 2;
            ceil %= 7;
            float spread = i > 0 ? (float)ceil * 0.1F * (float)((long)i % 2L == 0L ? 1 : -1) : 0.0F;
            float pitchOffset = i > 4 ? 2.0F + (2.0F - (float)ceil * 1.5F) : 0.5F;
            float velocity = 2F + 0.2F * spellLevel;//速度
            Vec3 pos = player.getLookAngle().normalize().add(player.getEyePosition());
            if(!level.isClientSide){
                EntropicFlameBoltEntity entity = new EntropicFlameBoltEntity(level, pos.x, pos.y, pos.z);

                entity.setData(player, getDamage(spellLevel,player), spawnDelay);
                entity.shootFromRotation(player, player.getXRot(), player.getYRot(), -pitchOffset, velocity, 0.0F);
                Vec3 projectileDirection = entity.getDeltaMovement();
                float yRot = (float)(Mth.atan2(projectileDirection.x, projectileDirection.z) * 57.2957763671875);
                float yaw = (float)Math.toRadians((double)yRot);
                Vec3 left = new Vec3(-Math.cos((double)yaw), 0.0, Math.sin((double)yaw));
                entity.setDeltaMovement(entity.getDeltaMovement().add(left.scale((double)spread)));
                level.addFreshEntity(entity);
            }
        }
        super.onCast(level, spellLevel, player, castSource, playerMagicData);
    }

    public float getDamage(int spellLevel, LivingEntity caster) {
        return 5.0F + 5.0F * this.getSpellPower(spellLevel, caster);
    }

    public int getRadius(int spellLevel, LivingEntity caster) {
        return 2 + (int)this.getSpellPower(spellLevel, caster);
    }
}


package com.xfw.spellexpansion.spells.ender;

import com.sammy.malum.common.entity.bolt.DrainingBoltEntity;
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
import team.lodestar.lodestone.helpers.RandomHelper;

import java.util.List;
import java.util.Optional;

@AutoSpellConfig
public class ErosiveSpread extends AbstractSpell {
    private final ResourceLocation spellId = SpellExpansion.id("erosive_spread");
    private final DefaultConfig defaultConfig;

    public List<MutableComponent> getUniqueInfo(int spellLevel, LivingEntity caster) {
        return List.of(Component.translatable("ui.irons_spellbooks.damage",
                new Object[]{Utils.stringTruncation((double)this.getDamage(spellLevel, caster), 2)}));
    }

    public ErosiveSpread() {
        this.defaultConfig = (new DefaultConfig()).setMinRarity(SpellRarity.RARE).setSchoolResource(SchoolRegistry.ENDER_RESOURCE).setMaxLevel(5).setCooldownSeconds(30.0).build();
        this.manaCostPerLevel = 20;
        this.baseSpellPower = 1;
        this.spellPowerPerLevel = 1;
        this.castTime = 25;
        this.baseManaCost = 100;
    }

    public CastType getCastType() {
        return CastType.INSTANT;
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
        float velocity = Math.min(2f + 0.4f * spellLevel,4f);
        //System.out.println(spellLevel);
        Vec3 pos = player.getLookAngle().normalize().add(player.getEyePosition());

        for(int i = 0; i < 2 + spellLevel * 2; ++i) {
            float xSpread = RandomHelper.randomBetween(level.random, -0.125F, 0.125F);
            float ySpread = RandomHelper.randomBetween(level.random, -0.025F, 0.025F);
            DrainingBoltEntity entity = new DrainingBoltEntity(level, pos.x, pos.y, pos.z);
            if (i > 1) {
                entity.setSilent(true);
            }

            entity.setData(player, getDamage(spellLevel,player), 0);
            entity.shootFromRotation(player, player.getXRot(), player.getYRot(), 0, velocity, 0.0F);
            Vec3 projectileDirection = entity.getDeltaMovement();
            float yRot = (float)(Mth.atan2(projectileDirection.x, projectileDirection.z) * 57.2957763671875);
            float yaw = (float)Math.toRadians((double)yRot);
            Vec3 left = new Vec3(-Math.cos((double)yaw), 0.0, Math.sin((double)yaw));
            Vec3 up = left.cross(projectileDirection);
            entity.setDeltaMovement(entity.getDeltaMovement().add(left.scale((double)xSpread)).add(up.scale((double)ySpread)));
            level.addFreshEntity(entity);
        }

        super.onCast(level, spellLevel, player, castSource, playerMagicData);
    }

    public float getDamage(int spellLevel, LivingEntity caster) {
        return this.getSpellPower(spellLevel, caster);
    }
}

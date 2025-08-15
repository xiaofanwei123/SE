package com.xfw.spellexpansion.spells.ender;

import com.sammy.malum.registry.common.MalumMobEffects;
import com.sammy.malum.registry.common.MalumSoundEvents;
import com.xfw.spellexpansion.SpellExpansion;
import com.xfw.spellexpansion.entity.VoodooPoppetEntity;
import io.redspace.ironsspellbooks.api.config.DefaultConfig;
import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.api.registry.SchoolRegistry;
import io.redspace.ironsspellbooks.api.spells.*;
import io.redspace.ironsspellbooks.api.util.Utils;
import io.redspace.ironsspellbooks.capabilities.magic.TargetEntityCastData;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.joml.Vector3f;

import java.util.List;
import java.util.Optional;

@AutoSpellConfig
public class VoodooLink extends AbstractSpell {
    private final ResourceLocation spellId = SpellExpansion.id("voodoo_link");
    private final DefaultConfig defaultConfig;

    public List<MutableComponent> getUniqueInfo(int spellLevel, LivingEntity caster) {
        return List.of(
                Component.translatable("ui.spellexpansion.cast_distance",
                new Object[]{Utils.stringTruncation((double)this.getRange(spellLevel, caster), 2)}),
                Component.translatable("tooltip.irons_spellbooks.cast_continuous",
                        new Object[]{Utils.stringTruncation((double)this.getDuration(spellLevel, caster), 2)})
        );
    }

    public VoodooLink() {
        this.defaultConfig = (new DefaultConfig()).setMinRarity(SpellRarity.LEGENDARY).setSchoolResource(SchoolRegistry.ENDER_RESOURCE).setMaxLevel(3).setCooldownSeconds(60).build();
        this.manaCostPerLevel = 0;
        this.baseSpellPower = 1;
        this.spellPowerPerLevel = 1;
        this.castTime = 30;
        this.baseManaCost = 250;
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

    public Optional<SoundEvent> getCastStartSound() {
        return Optional.of((SoundEvent) MalumSoundEvents.STAFF_CHARGED.get());
    }

    public Optional<SoundEvent> getCastFinishSound() {
        return Optional.of((SoundEvent) MalumSoundEvents.STAFF_CHARGED.get());
    }

    @Override
    public ResourceLocation getSpellResource() {
        return this.spellId;
    }

    @Override
    public DefaultConfig getDefaultConfig() {
        return this.defaultConfig;
    }

    @Override
    public CastType getCastType() {
        return CastType.LONG;
    }

    public boolean checkPreCastConditions(Level level, int spellLevel, LivingEntity entity, MagicData playerMagicData) {
        return Utils.preCastTargetHelper(level, entity, playerMagicData, this, getRange(spellLevel,entity), 0.35F);

    }

    public void onCast(Level level, int spellLevel, LivingEntity entity, CastSource castSource, MagicData playerMagicData) {
        ICastData var7 = playerMagicData.getAdditionalCastData();
        if (var7 instanceof TargetEntityCastData targetData) {
            LivingEntity targetEntity = targetData.getTarget((ServerLevel)level);
            Entity voodoo = new VoodooPoppetEntity(level, entity.getX(), entity.getY() + entity.getBbHeight()/2, entity.getZ(), 20 * getDuration(spellLevel,entity),entity,targetEntity);

            level.addFreshEntity(voodoo);
        }//是否面向玩家面向的地方，还是面向敌人
        super.onCast(level, spellLevel, entity, castSource, playerMagicData);
    }

    public int getRange(int spellLevel, LivingEntity caster) {//施法距离
        return 8 * (int)this.getSpellPower(spellLevel, caster);
    }
    public int getDuration(int spellLevel, LivingEntity caster) {//持续时间
        return 20 * (int)this.getSpellPower(spellLevel, caster);
    }
    public Vector3f getTargetingColor() {
        return Utils.deconstructRGB(MalumMobEffects.SILENCED.get().getColor());//RPG工具
    }
}

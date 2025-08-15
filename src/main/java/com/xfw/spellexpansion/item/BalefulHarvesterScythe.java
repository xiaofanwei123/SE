package com.xfw.spellexpansion.item;

import com.sammy.malum.MalumMod;
import com.sammy.malum.common.item.curiosities.weapons.scythe.MalumScytheItem;
import com.sammy.malum.common.item.spirit.ISpiritAffiliatedItem;
import com.sammy.malum.core.helpers.ComponentHelper;
import com.sammy.malum.core.systems.spirit.MalumSpiritType;
import com.sammy.malum.registry.common.*;
import io.redspace.ironsspellbooks.api.registry.SpellDataRegistryHolder;
import io.redspace.ironsspellbooks.api.spells.IPresetSpellContainer;
import io.redspace.ironsspellbooks.api.spells.ISpellContainer;
import io.redspace.ironsspellbooks.api.spells.ISpellContainerMutable;
import io.redspace.ironsspellbooks.api.spells.SpellData;
import io.redspace.ironsspellbooks.registries.ComponentRegistry;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.client.event.AddAttributeTooltipsEvent;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import team.lodestar.lodestone.registry.common.LodestoneAttributes;
import team.lodestar.lodestone.systems.item.LodestoneItemProperties;

import java.util.Arrays;
import java.util.List;

public class BalefulHarvesterScythe extends MalumScytheItem implements ISpiritAffiliatedItem, IPresetSpellContainer {
    List<SpellData> spellData = null;
    SpellDataRegistryHolder[] spellDataRegistryHolders;
    MalumSpiritType malumSpiritType;

    public BalefulHarvesterScythe(Tier tier, float attackDamage, float attackSpeed, float magicDamage, LodestoneItemProperties properties, SpellDataRegistryHolder[] spellDataRegistryHolders) {
        super(tier, attackDamage, attackSpeed, properties.mergeAttributes(ItemAttributeModifiers.builder().add(LodestoneAttributes.MAGIC_DAMAGE, new AttributeModifier(LodestoneAttributes.MAGIC_DAMAGE.getId(), (double)magicDamage, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND).build()));
        this.spellDataRegistryHolders = spellDataRegistryHolders;
    }

    public void modifyAttributeTooltipEvent(AddAttributeTooltipsEvent event) {
        event.addTooltipLines(new Component[]{ComponentHelper.positiveEffect("baleful_harvester_scythe", new Object[0])});
        event.addTooltipLines(new Component[]{ComponentHelper.positiveEffect("baleful_harvester_scythe_umbral", new Object[0])});
        event.addTooltipLines(new Component[]{ComponentHelper.positiveEffect("baleful_harvester_scythe_infernal", new Object[0])});
    }//幽影斩击造成更多伤害施加沉默 光耀斩击灼烧

    public void outgoingDamageEvent(LivingDamageEvent.Pre event, LivingEntity attacker, LivingEntity target, ItemStack stack) {
        super.outgoingDamageEvent(event, attacker, target, stack);
        Level var6 = attacker.level();
        if (var6 instanceof ServerLevel level) {
            DamageSource source = event.getSource();
            if (source.is(MalumTags.DamageTypeTags.IS_SCYTHE) || source.is(MalumDamageTypes.INVERTED_HEART_PROPAGATION) || source.is(MalumDamageTypes.UNMAKERS_DISDAIN_COMBO)) {
                if(malumSpiritType == MalumSpiritTypes.UMBRAL_SPIRIT){
                    event.setNewDamage(event.getNewDamage() * 1.5F);
                    MobEffectInstance effect = target.getEffect(MalumMobEffects.SILENCED);
                    if(effect != null){
                        target.addEffect(new MobEffectInstance(MalumMobEffects.SILENCED, 20*5,  effect.getAmplifier() + 1, true, true, true));
                    }
                } else {
                    target.igniteForSeconds(5);
                }
            }
        }
    }

    public Holder<SoundEvent> getScytheSound(boolean canSweep) {
        return malumSpiritType == MalumSpiritTypes.UMBRAL_SPIRIT ? MalumSoundEvents.MALIGNANT_METAL_MOTIF : MalumSoundEvents.EDGE_OF_DELIVERANCE_CUT;
    }

    public MalumSpiritType getDefiningSpiritType() {
        MalumSpiritType[] spirits = new MalumSpiritType[]{MalumSpiritTypes.INFERNAL_SPIRIT, MalumSpiritTypes.UMBRAL_SPIRIT};
        malumSpiritType = spirits[MalumMod.RANDOM.nextInt(spirits.length)];
        return malumSpiritType;
    }

    public List<SpellData> getSpells() {
        if (this.spellData == null) {
            this.spellData = Arrays.stream(this.spellDataRegistryHolders).map(SpellDataRegistryHolder::getSpellData).toList();
            this.spellDataRegistryHolders = null;
        }
        return this.spellData;
    }

    @Override
    public void initializeSpellContainer(ItemStack itemStack) {
        if (itemStack != null) {
            if (!ISpellContainer.isSpellContainer(itemStack)) {
                List<SpellData> spells = this.getSpells();
                ISpellContainerMutable spellContainer = ISpellContainer.create(spells.size(), true, false).mutableCopy();
                spells.forEach((spellData) -> {
                    spellContainer.addSpell(spellData.getSpell(), spellData.getLevel(), true);
                });
                itemStack.set(ComponentRegistry.SPELL_CONTAINER, spellContainer.toImmutable());
            }

        }
    }
}

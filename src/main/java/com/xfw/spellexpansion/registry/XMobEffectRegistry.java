package com.xfw.spellexpansion.registry;

import com.xfw.spellexpansion.SpellExpansion;
import io.redspace.ironsspellbooks.api.registry.AttributeRegistry;
import io.redspace.ironsspellbooks.effect.MagicMobEffect;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;
import java.util.Map;

import static net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL;

public class XMobEffectRegistry {

    private static final double SPELL_POWER_BONUS = -0.1;
    private static final double MAGIC_RESIST_BONUS = -0.1;

    public static final DeferredRegister<MobEffect> MOB_EFFECTS =
            DeferredRegister.create(Registries.MOB_EFFECT, SpellExpansion.MODID);
    public static final DeferredHolder<MobEffect, MobEffect> FEEL_GROGGY =
            MOB_EFFECTS.register("fell_groggy", () -> {
                MagicMobEffect effect = new MagicMobEffect(MobEffectCategory.HARMFUL, 0x7EE787);
                List<Map.Entry<Holder<Attribute>, String>> spellPairs =
                        List.of(
                                Map.entry(AttributeRegistry.SPELL_POWER, "spell_power"),
                                Map.entry(AttributeRegistry.FIRE_SPELL_POWER, "fire_spell_power"),
                                Map.entry(AttributeRegistry.ICE_SPELL_POWER, "ice_spell_power"),
                                Map.entry(AttributeRegistry.LIGHTNING_SPELL_POWER, "lightning_spell_power"),
                                Map.entry(AttributeRegistry.HOLY_SPELL_POWER, "holy_spell_power"),
                                Map.entry(AttributeRegistry.ENDER_SPELL_POWER, "ender_spell_power"),
                                Map.entry(AttributeRegistry.BLOOD_SPELL_POWER, "blood_spell_power"),
                                Map.entry(AttributeRegistry.EVOCATION_SPELL_POWER, "evocation_spell_power"),
                                Map.entry(AttributeRegistry.NATURE_SPELL_POWER, "nature_spell_power"),
                                Map.entry(AttributeRegistry.ELDRITCH_SPELL_POWER, "eldritch_spell_power"),
                                Map.entry(net.alshanex.familiarslib.registry.AttributeRegistry.SOUND_SPELL_POWER, "sound_spell_power")
                        );
                List<Map.Entry<net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute>, String>> resistPairs =
                        List.of(
                                Map.entry(AttributeRegistry.SPELL_RESIST, "spell_resist"),
                                Map.entry(AttributeRegistry.FIRE_MAGIC_RESIST, "fire_magic_resist"),
                                Map.entry(AttributeRegistry.ICE_MAGIC_RESIST, "ice_magic_resist"),
                                Map.entry(AttributeRegistry.LIGHTNING_MAGIC_RESIST, "lightning_magic_resist"),
                                Map.entry(AttributeRegistry.HOLY_MAGIC_RESIST, "holy_magic_resist"),
                                Map.entry(AttributeRegistry.ENDER_MAGIC_RESIST, "ender_magic_resist"),
                                Map.entry(AttributeRegistry.BLOOD_MAGIC_RESIST, "blood_magic_resist"),
                                Map.entry(AttributeRegistry.EVOCATION_MAGIC_RESIST, "evocation_magic_resist"),
                                Map.entry(AttributeRegistry.NATURE_MAGIC_RESIST, "nature_magic_resist"),
                                Map.entry(AttributeRegistry.ELDRITCH_MAGIC_RESIST, "eldritch_magic_resist"),
                                Map.entry(net.alshanex.familiarslib.registry.AttributeRegistry.SOUND_MAGIC_RESIST, "sound_magic_resist")
                        );
                spellPairs.forEach(p -> effect.addAttributeModifier(p.getKey(), SpellExpansion.id("mobeffect_" + p.getValue()), SPELL_POWER_BONUS, ADD_MULTIPLIED_TOTAL));
                resistPairs.forEach(p -> effect.addAttributeModifier(p.getKey(), SpellExpansion.id("mobeffect_" + p.getValue()), MAGIC_RESIST_BONUS, ADD_MULTIPLIED_TOTAL));

                return effect;
            });

}

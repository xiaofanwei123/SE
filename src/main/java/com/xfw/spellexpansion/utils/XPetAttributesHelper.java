package com.xfw.spellexpansion.utils;

import com.xfw.spellexpansion.mixin.FamiliarAttributesHelperAccessor;
import com.xfw.spellexpansion.registry.XItemRegistry;
import net.alshanex.familiarslib.entity.AbstractSpellCastingPet;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import top.theillusivec4.curios.api.CuriosApi;

import java.util.List;
import java.util.Map;

public class XPetAttributesHelper {

    private static final Map<Holder<Attribute>, ResourceLocation> SHARED_ATTRIBUTES =
            FamiliarAttributesHelperAccessor.getSharedAttributes();

    private static final ResourceLocation CUSTOM_MODIFIER_ID =
            ResourceLocation.fromNamespaceAndPath("spellexpansion", "familiar_4x_bonus");

    public static void apply4xAttributes(AbstractSpellCastingPet familiar) {
        LivingEntity owner = familiar.getSummoner();
        if (owner instanceof ServerPlayer serverPlayer) {
            List<AbstractSpellCastingPet> summonedFamiliars = getSummonedFamiliars(serverPlayer);
            if (!summonedFamiliars.isEmpty()) {
                apply4xSharedAttributeModifiers(familiar, serverPlayer, summonedFamiliars.size());
            }
        }
    }

    public static void remove4xAttributes(AbstractSpellCastingPet familiar) {
        for (Map.Entry<Holder<Attribute>, ResourceLocation> entry : SHARED_ATTRIBUTES.entrySet()) {
            AttributeInstance attributeInstance = familiar.getAttribute(entry.getKey());
            if (attributeInstance != null) {
                attributeInstance.removeModifier(CUSTOM_MODIFIER_ID);
            }
        }
    }

    private static void apply4xSharedAttributeModifiers(AbstractSpellCastingPet familiar, ServerPlayer player, int totalFamiliars) {
        for (Map.Entry<Holder<Attribute>, ResourceLocation> entry : SHARED_ATTRIBUTES.entrySet()) {
            Holder<Attribute> attributeHolder = entry.getKey();

            AttributeInstance playerAttribute = player.getAttribute(attributeHolder);
            if (playerAttribute != null) {
                double playerValue = playerAttribute.getValue();
                double baseValue = playerAttribute.getBaseValue();
                double additionalValue = playerValue;
                //if (additionalValue > 0.0) {
                    double familiarShare = (additionalValue / totalFamiliars) * 4 - baseValue;
                    System.out.println(attributeHolder.getRegisteredName());
                    if( familiarShare > 0.0) {
                        AttributeInstance familiarAttribute = familiar.getAttribute(attributeHolder);
                        if (familiarAttribute != null) {
                            familiarAttribute.removeModifier(CUSTOM_MODIFIER_ID);
                            AttributeModifier modifier = new AttributeModifier(
                                    CUSTOM_MODIFIER_ID,
                                    familiarShare,
                                    Operation.ADD_VALUE
                            );
                            familiarAttribute.addTransientModifier(modifier);
                    }
                }
            }
        }
    }

    private static List<AbstractSpellCastingPet> getSummonedFamiliars(ServerPlayer player) {
        return FamiliarAttributesHelperAccessor.invokeGetSummonedFamiliars(player);
    }

    public static boolean isWearingCustomSpellbook(LivingEntity entity) {
        return CuriosApi.getCuriosInventory(entity).map((curios) -> !curios.findCurios((item) -> item != null && item.getItem() == XItemRegistry.NOCTURNE_SPELLBOOK.get()).isEmpty()).orElse(false);
    }
}

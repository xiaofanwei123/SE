package com.xfw.spellexpansion.item;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import io.redspace.ironsspellbooks.api.item.curios.AffinityData;
import io.redspace.ironsspellbooks.api.registry.AttributeRegistry;
import io.redspace.ironsspellbooks.api.registry.SpellDataRegistryHolder;
import io.redspace.ironsspellbooks.item.UniqueSpellBook;
import io.redspace.ironsspellbooks.item.weapons.AttributeContainer;
import io.redspace.ironsspellbooks.util.TooltipsUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class VoodooPoppetSpellbookItem extends UniqueSpellBook {
    public VoodooPoppetSpellbookItem(SpellDataRegistryHolder[] spellDataRegistryHolders,int additionalSlots) {
        super(spellDataRegistryHolders , additionalSlots);
        this.withSpellbookAttributes(new AttributeContainer[]{
                new AttributeContainer(AttributeRegistry.ENDER_SPELL_POWER, 0.40, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                new AttributeContainer(AttributeRegistry.COOLDOWN_REDUCTION, 0.40, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                new AttributeContainer(AttributeRegistry.MAX_MANA, 200.0, AttributeModifier.Operation.ADD_VALUE),
                new AttributeContainer(AttributeRegistry.SPELL_RESIST, -0.40, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                new AttributeContainer(Attributes.MAX_HEALTH, -0.40, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)});
    }


    public void appendHoverText(@NotNull ItemStack itemStack, TooltipContext context, @NotNull List<Component> lines, @NotNull TooltipFlag flag) {
        super.appendHoverText(itemStack, context, lines, flag);
        AffinityData affinityData = AffinityData.getAffinityData(itemStack);
        if (!affinityData.affinityData().isEmpty()) {
            int i = TooltipsUtils.indexOfComponent(lines, "tooltip.irons_spellbooks.spellbook_spell_count");
            lines.addAll(i < 0 ? lines.size() : i + 1, affinityData.getDescriptionComponent());
        }
    }

    public void handleCustomLecternPosing(PoseStack poseStack) {
        poseStack.mulPose(Axis.XP.rotationDegrees(-10.0F));
        poseStack.mulPose(Axis.YP.rotationDegrees(-90.0F));
        poseStack.mulPose(Axis.ZP.rotationDegrees(180.0F));
        poseStack.translate(0.0, -1.0, 0.1);
    }

//    public void initializeSpellContainer(ItemStack itemStack) {
//        if (itemStack != null) {
//            super.initializeSpellContainer(itemStack);
//            itemStack.set(ComponentRegistry.AFFINITY_COMPONENT, new AffinityData(Map.of(
//                    ((AbstractSpell) XSpellRegistry.Erosive_Spread.get()).getSpellResource(), 2,
//                    ((AbstractSpell) XSpellRegistry.VOODOO_LINK.get()).getSpellResource(), 1)));
//        }
//    }
}

package com.xfw.spellexpansion.item;

import com.xfw.spellexpansion.registry.XMobEffectRegistry;
import io.redspace.ironsspellbooks.api.registry.AttributeRegistry;
import io.redspace.ironsspellbooks.api.registry.SpellDataRegistryHolder;
import io.redspace.ironsspellbooks.item.UniqueSpellBook;
import io.redspace.ironsspellbooks.item.weapons.AttributeContainer;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import org.jetbrains.annotations.NotNull;
import top.theillusivec4.curios.api.SlotContext;

import java.util.List;

import static net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_MULTIPLIED_BASE;
import static net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_VALUE;

public class NocturneSpellbook extends UniqueSpellBook {
    private static final Component DESCRIPTION;
    private static final Component DESCRIPTION2;

    public NocturneSpellbook() {
        super(SpellDataRegistryHolder.of(new SpellDataRegistryHolder[0]), 10);
        this.withSpellbookAttributes(new AttributeContainer[]{
                new AttributeContainer(
                        AttributeRegistry.MAX_MANA,
                        200.0,
                        ADD_VALUE),
                new AttributeContainer(
                        AttributeRegistry.CAST_TIME_REDUCTION,
                        0.12,
                        ADD_MULTIPLIED_BASE)
        });
    }

    public void appendHoverText(@NotNull ItemStack itemStack, Item.TooltipContext context, @NotNull List<Component> lines, @NotNull TooltipFlag flag) {
        super.appendHoverText(itemStack, context, lines, flag);
        lines.add(DESCRIPTION);
        lines.add(DESCRIPTION2);
    }

    public void initializeSpellContainer(ItemStack itemStack) {
        if (itemStack != null) {
            super.initializeSpellContainer(itemStack);
        }
    }

    public void curioTick(SlotContext slotContext, ItemStack stack){
        super.curioTick(slotContext, stack);
        slotContext.entity().addEffect(new MobEffectInstance(XMobEffectRegistry.FEEL_GROGGY, 20, 4, false, false));
    }

    static {
        DESCRIPTION = Component.translatable("item.spellexpansion.nocturne_spellbook.desc").withStyle(new ChatFormatting[]{ChatFormatting.GRAY, ChatFormatting.ITALIC});
        DESCRIPTION2= Component.translatable("item.spellexpansion.nocturne_spellbook.desc_2").withStyle(new ChatFormatting[]{ChatFormatting.DARK_PURPLE, ChatFormatting.LIGHT_PURPLE});
    }
}


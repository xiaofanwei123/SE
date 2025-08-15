package com.xfw.spellexpansion.kubejs;

import com.xfw.spellexpansion.kubejs.TooltipComponent.EntityTooltipComponent;
import com.xfw.spellexpansion.kubejs.TooltipComponent.ImageTooltipComponent;
import com.xfw.spellexpansion.kubejs.TooltipComponent.MultiTooltip;
import com.xfw.spellexpansion.kubejs.TooltipComponent.TextTooltip;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.tooltip.TooltipComponent;

public class TooltipUtil {

    public static TooltipComponent multi(TooltipComponent... components) {
        return new MultiTooltip(components);
    }

    public static TooltipComponent text(Component component) {
        return new TextTooltip(component);
    }

    public static TooltipComponent image(ResourceLocation resource, int width, int height) {
        return new ImageTooltipComponent(resource, width, height, width, height);
    }

    public static TooltipComponent image(ResourceLocation resource, int width, int height,int textureWidth, int textureHeight) {
        return new ImageTooltipComponent(resource, width, height, textureWidth, textureHeight);
    }

    public static TooltipComponent entity(ResourceLocation resource, int size, int rotation, float x, float y) {
        return new EntityTooltipComponent(resource, size, rotation, x, y);
    }

    public static TooltipComponent entity(ResourceLocation resource, int size) {
        return new EntityTooltipComponent(resource, size, 30, 0, 0);
    }
}

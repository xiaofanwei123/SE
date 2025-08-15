package com.xfw.spellexpansion.kubejs.TooltipComponent;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.tooltip.TooltipComponent;

public record ImageTooltipComponent(ResourceLocation resource, int width, int height, int textureWidth, int textureHeight) implements TooltipComponent {

}

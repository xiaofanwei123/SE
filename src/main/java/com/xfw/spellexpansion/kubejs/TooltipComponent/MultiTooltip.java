package com.xfw.spellexpansion.kubejs.TooltipComponent;

import net.minecraft.world.inventory.tooltip.TooltipComponent;

public class MultiTooltip implements TooltipComponent {
    public final TooltipComponent[] components;

    public MultiTooltip(TooltipComponent... components) {
        this.components = components;
    }
}

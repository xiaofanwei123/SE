package com.xfw.spellexpansion.kubejs.TooltipComponent;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.renderer.MultiBufferSource;
import org.joml.Matrix4f;

import java.util.Arrays;

public class ClientMultiTooltip implements ClientTooltipComponent {
    public final ClientTooltipComponent[] components;

    public ClientMultiTooltip(MultiTooltip tooltip) {
        this.components = Arrays.stream(tooltip.components)
                .map(ClientTooltipComponent::create)
                .toArray(ClientTooltipComponent[]::new);
    }

    @Override
    public int getHeight() {
        int maxHeight = 0;
        for (ClientTooltipComponent c : components) {
            maxHeight = Math.max(maxHeight, c.getHeight());
        }
        return maxHeight;
    }

    @Override
    public int getWidth(Font font) {
        int w = 0;
        for (ClientTooltipComponent component : components) {
            w += component.getWidth(font);
        }
        return w;
    }

    @Override
    public void renderText(Font font, int mouseX, int mouseY, Matrix4f matrix, MultiBufferSource.BufferSource bufferSource) {
        for (ClientTooltipComponent component : components) {
            component.renderText(font, mouseX, mouseY, matrix, bufferSource);
            mouseX += component.getWidth(font);
        }
    }

    @Override
    public void renderImage(Font font, int x, int y, GuiGraphics guiGraphics) {
        for (ClientTooltipComponent component : components) {
            component.renderImage(font, x, y, guiGraphics);
            x += component.getWidth(font);
        }
    }
}

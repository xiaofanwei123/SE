package com.xfw.spellexpansion.kubejs.TooltipComponent;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.resources.ResourceLocation;

public class ImageClientTooltipComponent implements ClientTooltipComponent {
    private final ResourceLocation texture;
    private final int width;
    private final int height;
    private final int texW;
    private final int texH;

    public ImageClientTooltipComponent(ImageTooltipComponent comp) {
        this.texture = comp.resource();
        this.width = comp.width();
        this.height = comp.height();
        this.texW = comp.textureWidth();
        this.texH = comp.textureHeight();
    }

    @Override
    public int getHeight() {
        return this.height;
    }

    @Override
    public int getWidth(Font font) {
        return this.width;
    }

    @Override
    public void renderImage(Font font, int x, int y, GuiGraphics guiGraphics) {
        RenderSystem.setShaderTexture(0, texture);
        RenderSystem.enableBlend();
        guiGraphics.blit(texture, x, y, 0, 0, this.width, this.height, this.texW, this.texH);
        RenderSystem.disableBlend();
    }
}

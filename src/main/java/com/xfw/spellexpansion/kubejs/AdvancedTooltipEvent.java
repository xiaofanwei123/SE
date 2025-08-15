package com.xfw.spellexpansion.kubejs;

import com.mojang.datafixers.util.Either;
import dev.latvian.mods.kubejs.client.ClientKubeEvent;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.event.RenderTooltipEvent;

import java.util.List;

public class AdvancedTooltipEvent implements ClientKubeEvent {
    public final RenderTooltipEvent.GatherComponents event;

    public AdvancedTooltipEvent(RenderTooltipEvent.GatherComponents event) {
        this.event = event;
    }

    public ItemStack getItemStack() {
        return event.getItemStack();
    }

    public List<Either<FormattedText, TooltipComponent>> getTooltip() {
        return event.getTooltipElements();
    }

    public void addText(Component component) {
        event.getTooltipElements().add(Either.right(TooltipUtil.text(component)));
    }

    public void addTooltipComponent(TooltipComponent component) {
        event.getTooltipElements().add(Either.right(component));
    }

    public void addImage(String resource, int width, int height) {
        event.getTooltipElements().add(Either.right(TooltipUtil.image(ResourceLocation.parse(resource), width, height)));
    }

    public void addImage(String resource, int width, int height,int textureWidth, int textureHeight) {
        event.getTooltipElements().add(Either.right(TooltipUtil.image(ResourceLocation.parse(resource), width, height,textureWidth,textureHeight)));
    }

    public void addEntity(String entityId, int size, int rotation, float x, float y) {
        event.getTooltipElements().add(Either.right(TooltipUtil.entity(ResourceLocation.parse(entityId), size, rotation,x,y)));
    }

    public void addEntity(String entityId, int size) {
        event.getTooltipElements().add(Either.right(TooltipUtil.entity(ResourceLocation.parse(entityId), size)));
    }

    public void addMulti(TooltipComponent... components) {
        event.getTooltipElements().add(Either.right(TooltipUtil.multi(components)));
    }

    public boolean isShiftDown() {
        return Screen.hasShiftDown();
    }

    public boolean isCtrlDown() {
        return Screen.hasControlDown();
    }

    public boolean isAltDown() {
        return Screen.hasAltDown();
    }

    public Player getPlayer() {
        return getClient().player;
    }

}

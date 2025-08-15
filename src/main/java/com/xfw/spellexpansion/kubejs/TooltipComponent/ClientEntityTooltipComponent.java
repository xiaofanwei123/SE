package com.xfw.spellexpansion.kubejs.TooltipComponent;

import com.mojang.blaze3d.platform.Lighting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;

import org.joml.Quaternionf;

public class ClientEntityTooltipComponent implements ClientTooltipComponent {
    private final ResourceLocation entityId;
    private final int size;
    private LivingEntity renderEntity;
    private float rotation;
    private final float x;
    private final float y;

    public ClientEntityTooltipComponent(EntityTooltipComponent component) {
        this.entityId = component.getEntityId();
        this.size = component.getSize();
        this.rotation = component.getRotation();
        this.x = component.getX();
        this.y = component.getY();
        if (Minecraft.getInstance().level != null) {
            EntityType<?> type = BuiltInRegistries.ENTITY_TYPE.get(entityId);
            if (type != null) {
                Entity e = type.create(Minecraft.getInstance().level);
                if (e instanceof LivingEntity living) {
                    this.renderEntity = living;
                }
            }
        }
    }

    @Override
    public int getHeight() {
        return size;
    }

    @Override
    public int getWidth(Font font) {
        return size;
    }

    @Override
    public void renderImage(Font font, int x, int y, GuiGraphics guiGraphics) {
        if (renderEntity == null) return;
        Minecraft mc = Minecraft.getInstance();
        float partialTick = mc.getTimer().getGameTimeDeltaPartialTick(true);
        float gameTime = mc.level.getGameTime() + partialTick;
        float rotationSpeed = (gameTime * rotation / 20) % 360f;
        renderEntity.yBodyRot = rotationSpeed;
        renderEntity.yBodyRotO = rotationSpeed;
        renderEntity.setYRot(rotationSpeed);
        renderEntity.yHeadRot = rotationSpeed;
        renderEntity.yHeadRotO = rotationSpeed;
        guiGraphics.pose().pushPose();
        guiGraphics.pose().translate(x + size / 2f + this.x, y + size / 2f- this.y, 100.0f);
        float scale = size / 2f;
        guiGraphics.pose().scale(scale, scale, scale);
        guiGraphics.pose().mulPose(new Quaternionf().rotateX((float) Math.toRadians(180)));
        Lighting.setupForEntityInInventory();
        EntityRenderDispatcher dispatcher = mc.getEntityRenderDispatcher();
        dispatcher.setRenderShadow(false);
        dispatcher.render(renderEntity, 0.0, 0.0, 0.0,
                0.0f, partialTick, guiGraphics.pose(), guiGraphics.bufferSource(), LightTexture.FULL_BRIGHT);
        guiGraphics.flush();
        dispatcher.setRenderShadow(true);
        Lighting.setupFor3DItems();

        guiGraphics.pose().popPose();
    }







}

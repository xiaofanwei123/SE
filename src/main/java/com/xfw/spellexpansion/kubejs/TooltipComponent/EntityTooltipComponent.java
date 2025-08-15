package com.xfw.spellexpansion.kubejs.TooltipComponent;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.tooltip.TooltipComponent;

public class EntityTooltipComponent implements TooltipComponent {
    private final ResourceLocation entityId;
    private final int size;
    private final float rotation;
    private float x,y;

    public EntityTooltipComponent(ResourceLocation entityId, int size, int rotation, float x, float y) {
        this.entityId = entityId;
        this.size = size;
        this.rotation = rotation;
        this.x = x;
        this.y = y;
    }

    public ResourceLocation getEntityId() {
        return entityId;
    }

    public int getSize() {
        return size;
    }

    public float getRotation() {
        return rotation;
    }
    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }
}


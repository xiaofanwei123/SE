package com.xfw.spellexpansion.entity;

import com.sammy.malum.common.entity.bolt.EntropicFlameBoltEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;

public class REntropicFlameBoltEntity extends EntropicFlameBoltEntity {
    public REntropicFlameBoltEntity(Level level, double pX, double pY, double pZ) {
        super(level, pX, pY, pZ);
    }

    protected void onHitEntity(EntityHitResult result) {
        if (!this.fadingAway) {
            Entity var3 = result.getEntity();
            if (var3 instanceof LivingEntity livingentity) {
                livingentity.igniteForSeconds(4.0F);
            }
            super.onHitEntity(result);
        }
    }
}

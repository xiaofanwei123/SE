package com.xfw.spellexpansion.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.xfw.spellexpansion.utils.XPetAttributesHelper;
import net.alshanex.alshanex_familiars.entity.sound.MusicBolt;
import net.alshanex.alshanex_familiars.entity.sound.MusicBoltRenderer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import java.awt.*;

@Mixin(MusicBoltRenderer.class)
public abstract class MusicBoltRendererMixin {

    @ModifyArg(
            method = "render",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/model/geom/ModelPart;render" +
                            "(Lcom/mojang/blaze3d/vertex/PoseStack;" +
                            "Lcom/mojang/blaze3d/vertex/VertexConsumer;" +
                            "III)V"
            ),
            index = 4
    )
    private int spellexpansion$changeColor(
            int originalColor,
            @Local(argsOnly = true) MusicBolt entity
    ) {
        LivingEntity owner = (LivingEntity) entity.getOwner();
        if (owner != null && XPetAttributesHelper.isWearingCustomSpellbook(owner)) {
            return new Color(110,48,142).getRGB();
        }
        return originalColor;
    }

}

package com.xfw.spellexpansion.mixin;

import com.xfw.spellexpansion.utils.XPetAttributesHelper;
import net.alshanex.familiarslib.entity.AbstractSpellCastingPet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractSpellCastingPet.class)
public class AbstractSpellCastingPetMixin {

    @Inject(method = "tick", at = @At("HEAD"))
    private void onTick(CallbackInfo ci) {
        AbstractSpellCastingPet abstractSpellCastingPet = (AbstractSpellCastingPet)(Object)this;
        if (abstractSpellCastingPet.getSummoner() != null && abstractSpellCastingPet.tickCount % 10 == 0 && abstractSpellCastingPet.getHealth() > 0.0F) {
            if (XPetAttributesHelper.isWearingCustomSpellbook(abstractSpellCastingPet.getSummoner())) {
                XPetAttributesHelper.apply4xAttributes(abstractSpellCastingPet);
            } else {
                XPetAttributesHelper.remove4xAttributes(abstractSpellCastingPet);
            }
        }
    }


}


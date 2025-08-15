package com.xfw.spellexpansion.mixin;

import java.util.List;
import java.util.Map;
import net.alshanex.familiarslib.entity.AbstractSpellCastingPet;
import net.alshanex.familiarslib.util.familiars.FamiliarAttributesHelper;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.Attribute;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(FamiliarAttributesHelper.class)
public interface FamiliarAttributesHelperAccessor {

    @Accessor("SHARED_ATTRIBUTES")
    static Map<Holder<Attribute>, ResourceLocation> getSharedAttributes() {
        throw new AssertionError();
    }

    @Invoker("getSummonedFamiliars")
    static List<AbstractSpellCastingPet> invokeGetSummonedFamiliars(ServerPlayer player) {
        throw new AssertionError();
    }
}
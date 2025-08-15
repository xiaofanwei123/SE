package com.xfw.spellexpansion.registry;

import com.xfw.spellexpansion.SpellExpansion;
import com.xfw.spellexpansion.spells.ender.ErosiveSpread;
import com.xfw.spellexpansion.spells.ender.VoodooLink;
import com.xfw.spellexpansion.spells.fire.*;
import io.redspace.ironsspellbooks.api.registry.SpellRegistry;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class XSpellRegistry {
    public static final DeferredRegister<AbstractSpell> SPELLS = DeferredRegister.create(SpellRegistry.SPELL_REGISTRY_KEY, SpellExpansion.MODID);;

    //FlameBolt
    public static final Supplier<AbstractSpell> FLAMEBOLT_SPELL;
    //DemonHarvesting
    public static final Supplier<AbstractSpell> DEMON_HARVESTING;

    //ErosiveSpread
    public static final Supplier<AbstractSpell> Erosive_Spread;
    //VoodooLink
    public static final Supplier<AbstractSpell> VOODOO_LINK;

    static {
        FLAMEBOLT_SPELL = registerSpell(new EntropicFlameBolt());
        DEMON_HARVESTING = registerSpell(new CrimsonStarMagicCircle());
        Erosive_Spread = registerSpell(new ErosiveSpread());
        VOODOO_LINK = registerSpell(new VoodooLink());
    }

    private static Supplier<AbstractSpell> registerSpell(AbstractSpell spell) {
        return SPELLS.register(spell.getSpellName(), () -> {
            return spell;
        });
    }

}

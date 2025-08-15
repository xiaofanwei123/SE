package com.xfw.spellexpansion.registry;

import com.sammy.malum.registry.common.item.MalumItemTiers;
import com.sammy.malum.registry.common.item.MalumItems;
import com.xfw.spellexpansion.item.BalefulHarvesterScythe;
import com.xfw.spellexpansion.item.NocturneSpellbook;
import com.xfw.spellexpansion.SpellExpansion;
import com.xfw.spellexpansion.item.VoodooPoppetSpellbookItem;
import io.redspace.ironsspellbooks.api.registry.SpellDataRegistryHolder;
import io.redspace.ironsspellbooks.api.registry.SpellRegistry;
import io.redspace.ironsspellbooks.render.CinderousRarity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import team.lodestar.lodestone.systems.item.LodestoneItemProperties;

import java.util.function.Function;

public class XItemRegistry {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, SpellExpansion.MODID);;
    public static final DeferredHolder<Item, Item> NOCTURNE_SPELLBOOK;
    public static final DeferredHolder<Item, Item> BALEFUL_HARVESTER_SCYTHE;
    public static final DeferredHolder<Item, Item> VOODOO_POPPET_SPELLBOOK;


    static {
        NOCTURNE_SPELLBOOK = ITEMS.register("nocturne_spellbook", NocturneSpellbook::new);

        BALEFUL_HARVESTER_SCYTHE = register("baleful_harvester_scythe", MalumItems.GEAR_PROPERTIES(),(p) -> {
            return new BalefulHarvesterScythe(MalumItemTiers.SOUL_STAINED_STEEL,
                    4.5f,
                    0.4f,
                    3,p.rarity((Rarity) CinderousRarity.CINDEROUS_RARITY_PROXY.getValue()).fireResistant(),
                    SpellDataRegistryHolder.of(new SpellDataRegistryHolder[]{
                            new SpellDataRegistryHolder(SpellRegistry.RAISE_HELL_SPELL, 3),
                            new SpellDataRegistryHolder(XSpellRegistry.DEMON_HARVESTING, 4)})
            );
        });

        VOODOO_POPPET_SPELLBOOK = ITEMS.register("voodoo_poppet_spell_book", () -> {
            return (new VoodooPoppetSpellbookItem(
                    new SpellDataRegistryHolder[]{
                            new SpellDataRegistryHolder(XSpellRegistry.Erosive_Spread, 7),
                            new SpellDataRegistryHolder(XSpellRegistry.VOODOO_LINK, 4)}
                    ,3));});
    }

    public static <T extends Item> DeferredHolder<Item, T> register(String name, LodestoneItemProperties properties, Function<LodestoneItemProperties, T> function) {
        LodestoneItemProperties.addToTabSorting(SpellExpansion.id(name), properties);
        return ITEMS.register(name, () -> {
            return function.apply(properties);
        });
    }
}

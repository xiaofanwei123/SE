package com.xfw.spellexpansion.registry;

import com.xfw.spellexpansion.SpellExpansion;
import com.xfw.spellexpansion.entity.CrimsonStarMagicCircleEntity;
import com.xfw.spellexpansion.entity.VoodooPoppetEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

@EventBusSubscriber(modid = SpellExpansion.MODID, bus = EventBusSubscriber.Bus.MOD)
public class XEntityRegistry {
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(Registries.ENTITY_TYPE, SpellExpansion.MODID);


    public static final DeferredHolder<EntityType<?>,EntityType<CrimsonStarMagicCircleEntity>> CRIMSON_STAR_MAGIC_CIRCLE = ENTITIES.register("crimson_star_magic_circle", () ->
            EntityType.Builder.<CrimsonStarMagicCircleEntity>of(CrimsonStarMagicCircleEntity::new, MobCategory.MISC)
            .sized(6.0F, 0.5F)
            .fireImmune()
            .clientTrackingRange(10).updateInterval(Integer.MAX_VALUE)
            .build(SpellExpansion.MODID + ":crimson_star_magic_circle"));


    public static final DeferredHolder<EntityType<?>,EntityType<VoodooPoppetEntity>> VOODOOPOPPETENTITY = ENTITIES.register("voodoo_poppet", () ->
            EntityType.Builder.<VoodooPoppetEntity>of(VoodooPoppetEntity::new, MobCategory.MISC)
                    .sized(1F, 1F)
                    .fireImmune()
                    .clientTrackingRange(10).updateInterval(Integer.MAX_VALUE)
                    .build(SpellExpansion.MODID + ":voodoo_poppet"));


    @SubscribeEvent
    public static void initializeAttributes(EntityAttributeCreationEvent event) {
        event.put(VOODOOPOPPETENTITY.get(), VoodooPoppetEntity.voodooPoppet().build());
    }
}

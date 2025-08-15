package com.xfw.spellexpansion.event;

import com.xfw.spellexpansion.SpellExpansion;
import com.xfw.spellexpansion.entity.model.VoodooPoppetModel;
import com.xfw.spellexpansion.kubejs.TooltipComponent.ClientEntityTooltipComponent;
import com.xfw.spellexpansion.kubejs.TooltipComponent.EntityTooltipComponent;
import com.xfw.spellexpansion.kubejs.TooltipComponent.*;
import com.xfw.spellexpansion.particle.XParticleRegistry;
import com.xfw.spellexpansion.registry.XEntityRegistry;
import com.xfw.spellexpansion.registry.XItemRegistry;
import io.redspace.ironsspellbooks.item.SpellBook;
import io.redspace.ironsspellbooks.render.SpellBookCurioRenderer;
import net.alshanex.alshanex_familiars.particle.BlackNoteParticle;
import com.xfw.spellexpansion.entity.render.CrimsonStarMagicCircleRenderer;
import com.xfw.spellexpansion.entity.render.VoodooPoppetRenderer;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTextTooltip;
import net.minecraft.world.item.Item;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterClientTooltipComponentFactoriesEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import top.theillusivec4.curios.api.client.CuriosRendererRegistry;

import static com.xfw.spellexpansion.entity.model.VoodooPoppetModel.LAYER_LOCATION;

@EventBusSubscriber(modid = SpellExpansion.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class NeoForgeClientEvents {

    @SubscribeEvent
    public static void registerTooltipComponents(RegisterClientTooltipComponentFactoriesEvent event) {
        event.register(ImageTooltipComponent.class, ImageClientTooltipComponent::new);
        event.register(TextTooltip.class, textTooltip -> new ClientTextTooltip(textTooltip.component.getVisualOrderText()));
        event.register(MultiTooltip.class, ClientMultiTooltip::new);
        event.register(EntityTooltipComponent.class, ClientEntityTooltipComponent::new);
    }

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            XItemRegistry.ITEMS.getEntries().stream().filter((item) -> {
                return item.get() instanceof SpellBook;
            }).forEach((item) -> {
                CuriosRendererRegistry.register((Item)item.get(), SpellBookCurioRenderer::new);
            });
        });
    }

    @SubscribeEvent
    public static void registerParticles(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(XParticleRegistry.BLACK_NOTE_PARTICLE.get(), BlackNoteParticle.Provider::new);
    }

    @SubscribeEvent
    private static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(XEntityRegistry.CRIMSON_STAR_MAGIC_CIRCLE.get(), CrimsonStarMagicCircleRenderer::new);
        event.registerEntityRenderer(XEntityRegistry.VOODOOPOPPETENTITY.get(), VoodooPoppetRenderer::new);
    }

    @SubscribeEvent
    public static void onRegisterLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(LAYER_LOCATION, VoodooPoppetModel::createBodyLayer);
    }
}

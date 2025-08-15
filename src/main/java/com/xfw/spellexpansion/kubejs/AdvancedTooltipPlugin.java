package com.xfw.spellexpansion.kubejs;

import dev.latvian.mods.kubejs.event.EventGroupRegistry;
import dev.latvian.mods.kubejs.plugin.KubeJSPlugin;
import dev.latvian.mods.kubejs.script.BindingRegistry;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.neoforge.client.event.RenderTooltipEvent;
import net.neoforged.neoforge.common.NeoForge;

public class AdvancedTooltipPlugin implements KubeJSPlugin {

    @Override
    public void registerEvents(EventGroupRegistry registry) {
        registry.register(AdvancedTooltipEventsGROUP.GROUP);
    }

    @Override
    public void registerBindings(BindingRegistry bindings) {
        bindings.add("TooltipUtil", new TooltipUtil());
    }

    @Override
    public void init() {
        NeoForge.EVENT_BUS.addListener(EventPriority.LOW, this::renderTooltipEventGatherComponents);
    }

    private void renderTooltipEventGatherComponents(RenderTooltipEvent.GatherComponents event) {
        AdvancedTooltipEventsGROUP.IMAGE.post(new AdvancedTooltipEvent(event));
    }
}

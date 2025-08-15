package com.xfw.spellexpansion.kubejs;

import dev.latvian.mods.kubejs.event.EventGroup;
import dev.latvian.mods.kubejs.event.EventHandler;

public interface AdvancedTooltipEventsGROUP {
    EventGroup GROUP = EventGroup.of("AdvancedTooltip");

    EventHandler IMAGE = GROUP.client("gatherComponents", () -> AdvancedTooltipEvent.class);
}

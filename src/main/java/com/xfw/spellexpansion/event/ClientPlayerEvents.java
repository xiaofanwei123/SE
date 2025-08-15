package com.xfw.spellexpansion.event;

import com.xfw.spellexpansion.registry.XSpellRegistry;
import com.xfw.spellexpansion.spells.fire.CrimsonStarMagicCircle;
import io.redspace.ironsspellbooks.api.entity.IMagicEntity;
import io.redspace.ironsspellbooks.player.ClientMagicData;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import java.util.List;

@EventBusSubscriber(Dist.CLIENT)
public class ClientPlayerEvents {
    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Pre event) {
        if (event.getEntity() == Minecraft.getInstance().player) {
            var level = Minecraft.getInstance().level;

            ClientMagicData.getRecasts().tickRecasts();
            ClientMagicData.getCooldowns().tick(1);
            if (ClientMagicData.getCastDuration() > 0) {
                ClientMagicData.handleCastDuration();
            }

            if (level != null) {
                List<Entity> spellcasters = level.getEntities((Entity) null, event.getEntity().getBoundingBox().inflate(64), (mob) -> mob instanceof Player || mob instanceof IMagicEntity);
                spellcasters.forEach((entity) -> {
                    LivingEntity livingEntity = (LivingEntity) entity;
                    var spellData = ClientMagicData.getSyncedSpellData(livingEntity);
                    //TODO: what is this, shouldnt there be an onClientCastTick?
                    if (spellData.isCasting()) {
                        if (spellData.getCastingSpellId().equals(XSpellRegistry.DEMON_HARVESTING.get().getSpellId())) {
                            CrimsonStarMagicCircle.ambientParticles(livingEntity, spellData);
                        }
                    }
                });
            }

        }
    }
}

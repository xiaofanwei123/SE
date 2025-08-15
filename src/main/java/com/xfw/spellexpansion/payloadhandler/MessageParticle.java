package com.xfw.spellexpansion.payloadhandler;

import com.xfw.spellexpansion.SpellExpansion;
import com.xfw.spellexpansion.entity.VoodooPoppetEntity;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public class MessageParticle implements CustomPacketPayload {
    private final Vec3 pos;

    public static final Type<MessageParticle> TYPE = new Type<>(SpellExpansion.id("particle"));
    public static final StreamCodec<RegistryFriendlyByteBuf, MessageParticle> STREAM_CODEC = CustomPacketPayload.codec(MessageParticle::write, MessageParticle::new);
    public MessageParticle(Vec3 pos) {
        this.pos = pos;
    }


    public MessageParticle(FriendlyByteBuf buf) {
        this.pos = buf.readVec3();
    }

    public void write(FriendlyByteBuf buf) {
        buf.writeVec3(this.pos);
    }

    public static void handle(MessageParticle packet, IPayloadContext context) {
        context.enqueueWork(() -> {
            VoodooPoppetEntity.hurtParticle(packet.pos,context.player().level());
        });
    }

    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}


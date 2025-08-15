package com.xfw.spellexpansion.payloadhandler;

import com.xfw.spellexpansion.SpellExpansion;
import com.xfw.spellexpansion.entity.VoodooPoppetEntity;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public class MessageParticleLine implements CustomPacketPayload {
    private final Vec3 entityPos;
    private final Vec3 targetPos;

    public static final Type<MessageParticleLine> TYPE = new Type<>(SpellExpansion.id("particle_line"));
    public static final StreamCodec<RegistryFriendlyByteBuf, MessageParticleLine> STREAM_CODEC = CustomPacketPayload.codec(MessageParticleLine::write, MessageParticleLine::new);
    public MessageParticleLine(Vec3 entityPos, Vec3 targetPos) {
        this.entityPos = entityPos;
        this.targetPos = targetPos;
    }


    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public MessageParticleLine(FriendlyByteBuf buf) {
        this.entityPos = buf.readVec3();
        this.targetPos = buf.readVec3();
    }

    public void write(FriendlyByteBuf buf) {
        buf.writeVec3(this.entityPos);
        buf.writeVec3(this.targetPos);
    }

    public static void handle(MessageParticleLine packet, IPayloadContext context) {
        context.enqueueWork(() -> {
            VoodooPoppetEntity.tickParticlesLine(packet.entityPos,packet.targetPos,context.player().level());
        });
    }
}
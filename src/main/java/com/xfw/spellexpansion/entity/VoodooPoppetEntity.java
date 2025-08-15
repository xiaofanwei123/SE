package com.xfw.spellexpansion.entity;

import com.sammy.malum.registry.common.MalumSpiritTypes;
import com.sammy.malum.visual_effects.SpiritLightSpecs;
import com.xfw.spellexpansion.payloadhandler.MessageParticle;
import com.xfw.spellexpansion.payloadhandler.MessageParticleLine;
import com.xfw.spellexpansion.registry.XEntityRegistry;
import io.redspace.ironsspellbooks.api.util.Utils;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.neoforge.network.PacketDistributor;
import org.jetbrains.annotations.Nullable;
import team.lodestar.lodestone.handlers.RenderHandler;
import team.lodestar.lodestone.systems.particle.ParticleEffectSpawner;
import team.lodestar.lodestone.systems.particle.builder.AbstractParticleBuilder;
import team.lodestar.lodestone.systems.particle.render_types.LodestoneWorldParticleRenderType;

import java.util.UUID;

public class VoodooPoppetEntity extends Mob {
    private int durationTick;

    @Nullable
    private LivingEntity owner;
    @Nullable
    private UUID ownerUUID;

    @Nullable
    private LivingEntity targetEntity;
    @Nullable
    private UUID targetUUID;

    public VoodooPoppetEntity(EntityType<VoodooPoppetEntity> type, Level world) {
        super(type, world);
        this.xpReward = 0;
        this.setCanPickUpLoot(false);
    }

    public VoodooPoppetEntity(Level level, double x, double y, double z, int durationTick, LivingEntity owner, LivingEntity target) {
        this(level);
        this.setOwner(owner);
        this.setDuration(durationTick);
        this.setTargetEntity(target);
        this.setPos(x, y, z);
    }

    public VoodooPoppetEntity(Level level) {
        this(XEntityRegistry.VOODOOPOPPETENTITY.get(), level);
    }

    public void setTargetEntity(@Nullable LivingEntity entity) {
        this.targetEntity = entity;
        this.targetUUID = entity == null ? null : entity.getUUID();
    }

    public @Nullable LivingEntity getTargetEntity() {
        if (this.targetEntity == null && this.targetUUID != null && this.level() instanceof ServerLevel) {
            Entity entity = ((ServerLevel) this.level()).getEntity(this.targetUUID);
            if (entity instanceof LivingEntity) {
                this.targetEntity = (LivingEntity) entity;
            }
        }
        return this.targetEntity;
    }

    public void setOwner(@Nullable LivingEntity entity) {
        this.owner = entity;
        this.ownerUUID = entity == null ? null : entity.getUUID();
    }

    @Nullable
    public LivingEntity getOwner() {
        if (this.owner == null && this.ownerUUID != null && this.level() instanceof ServerLevel) {
            Entity entity = ((ServerLevel) this.level()).getEntity(this.ownerUUID);
            if (entity instanceof LivingEntity) {
                this.owner = (LivingEntity) entity;
            }
        }
        return this.owner;
    }

    public int getDuration() {
        return this.durationTick;
    }

    public void setDuration(int durationTick) {
        this.durationTick = durationTick;
    }

    public void onSyncedDataUpdated(EntityDataAccessor<?> dataAccessor) {
        super.onSyncedDataUpdated(dataAccessor);
    }


    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);}

    public void addAdditionalSaveData(CompoundTag compoundTag) {
        super.addAdditionalSaveData(compoundTag);
        compoundTag.putInt("Duration", this.durationTick);
        if (this.ownerUUID != null) {
            compoundTag.putUUID("Owner", this.ownerUUID);
        }
        if (this.targetUUID != null) {
            compoundTag.putUUID("Target", this.targetUUID);
        }
    }

    public void readAdditionalSaveData(CompoundTag compoundTag) {
        super.readAdditionalSaveData(compoundTag);
        this.durationTick = compoundTag.getInt("Duration");
        if (compoundTag.hasUUID("Owner")) {
            this.ownerUUID = compoundTag.getUUID("Owner");
        }
        if (compoundTag.hasUUID("Target")) {
            this.targetUUID = compoundTag.getUUID("Target");
        }
    }

    public boolean isInvulnerableTo(DamageSource source) {
        return super.isInvulnerableTo(source) || source == this.damageSources().drown() || source == this.damageSources().inWall();
    }

    public boolean hurt(DamageSource source, float damage) {//受到伤害逻辑
        if (source == this.damageSources().fellOutOfWorld()) {//掉出世界直接remove
            this.remove(RemovalReason.KILLED);
            return true;
        }
        if(!this.level().isClientSide){
            if (source.getEntity() == this.getOwner() && this.getTargetEntity() instanceof LivingEntity entity) {
                entity.invulnerableTime=0;
                if(entity.hurt(source, damage)){
                    PacketDistributor.sendToAllPlayers(new MessageParticle(entity.getBoundingBox().getCenter()));
                }
                return false;
            }
        }
        else {
            Vec3 vec3 = this.getBoundingBox().getCenter();
            hurtParticle(vec3,this.level());
        }
        return false;
    }

    @OnlyIn(Dist.CLIENT)
    public static void hurtParticle(Vec3 vec3,Level level) {
        for (int i = 0; i < 5; ++i) {
            Vec3 pos = vec3.add(Utils.getRandomVec3(0.15F));
            Vec3 motion = vec3.subtract(pos).scale(-0.08F);
            ParticleEffectSpawner lightSpecs = SpiritLightSpecs.spiritLightSpecs(level, pos, MalumSpiritTypes.ELDRITCH_SPIRIT);
            lightSpecs.getBuilder().modifyData(AbstractParticleBuilder::getScaleData, (d) -> {
                        d.multiplyValue(3F);
                    })
                    .setRenderTarget(RenderHandler.LATE_DELAYED_RENDER)
                    .multiplyLifetime(5F)
                    .setRenderType(LodestoneWorldParticleRenderType.LUMITRANSPARENT)
                    .setMotion(motion);
            lightSpecs.spawnParticles();
        }
    }

    public boolean canBeAffected(MobEffectInstance effectInstance) {//受到药水效果逻辑
        if (!this.level().isClientSide) {
            if (getTargetEntity() instanceof LivingEntity entity && entity.addEffect(effectInstance)) {
                return false;
            }
        }
        return false;
    }

    public boolean isDeadOrDying() {
        return false;
    }

    protected void updateControlFlags() {
    }


    public void aiStep() {
        super.aiStep();
    }


    public void tick() {
        super.tick();

        Level level = this.level();
        BlockPos onPos = this.getOnPos();
        if (!level.isClientSide) {
            if (this.tickCount >= this.durationTick || this.getTargetEntity() == null || this.getTargetEntity().isRemoved() || this.getTargetEntity().isDeadOrDying()) {
                this.remove(RemovalReason.KILLED);
            }
            if (this.tickCount % 30 == 0) {
                if(this.getTargetEntity() instanceof LivingEntity entity){
                    PacketDistributor.sendToAllPlayers(new MessageParticleLine(this.getBoundingBox().getCenter(), entity.getBoundingBox().getCenter()));
                }
            }
        }
        this.setNoGravity(true);
        BlockState onState = level.getBlockState(onPos);
        onState.getBlock().stepOn(level, onPos, onState, this);
        if (level.isClientSide) {
            if(this.tickCount % 8 == 0){
                Vec3 vec3 = this.getBoundingBox().getCenter();
                Vec3 pos = vec3.add(Utils.getRandomVec3(0.2F));
                Vec3 motion = new Vec3(0, 0.08F, 0);//向上的火点
                ParticleEffectSpawner lightSpecs = SpiritLightSpecs.spiritLightSpecs(this.level(), pos, MalumSpiritTypes.UMBRAL_SPIRIT);
                lightSpecs.getBuilder().modifyData(AbstractParticleBuilder::getScaleData, (d) -> {
                    d.multiplyValue(1F);
                })
                .setRenderTarget(RenderHandler.LATE_DELAYED_RENDER)
                .multiplyLifetime(3F)
                .setRenderType(LodestoneWorldParticleRenderType.LUMITRANSPARENT)
                //.enableForcedSpawn()
                .setMotion(motion);
                lightSpecs.spawnParticles();
            }
        }
    }

    @OnlyIn(Dist.CLIENT)
    public static void tickParticlesLine(Vec3 entityPos, Vec3 targetPos, Level level) {
        double dx = targetPos.x - entityPos.x;
        double dy = targetPos.y - entityPos.y;
        double dz = targetPos.z - entityPos.z;
        double distance = entityPos.distanceTo(targetPos);
        int count = (int)(2F * distance);
        for (int i = 0; i < count; i++) {
            double t = (double) i / (count - 1);
            Vec3 pos = new Vec3(
                    entityPos.x + dx * t,
                    entityPos.y + dy * t,
                    entityPos.z + dz * t
            ).add(Utils.getRandomVec3(0.2F));
            Vec3 motion = new Vec3(0, 0.01F, 0);
            ParticleEffectSpawner lightSpecs = SpiritLightSpecs.spiritLightSpecs(level, pos, MalumSpiritTypes.UMBRAL_SPIRIT);
            lightSpecs.getBuilder().modifyData(AbstractParticleBuilder::getScaleData, (d) -> {
                        d.multiplyValue(1F);
                    })
                    .setRenderTarget(RenderHandler.LATE_DELAYED_RENDER)
                    .multiplyLifetime(3F)
                    .setRenderType(LodestoneWorldParticleRenderType.LUMITRANSPARENT)
                    //.enableForcedSpawn()
                    .setMotion(motion);
            lightSpecs.spawnParticles();
        }
    }


    public void setDeltaMovement(Vec3 motionIn) {
    }

    public void knockback(double strength, double x, double z) {
    }

    public boolean isPushedByFluid() {
        return false;
    }

    protected boolean isImmobile() {
        return true;
    }

    public boolean isIgnoringBlockTriggers() {
        return true;
    }

    public boolean isPushable() {
        return false;
    }

    protected void markHurt() {
    }

    public boolean causeFallDamage(float fallDistance, float multiplier, DamageSource damageSource) {
        return false;
    }

    protected void checkFallDamage(double y, boolean onGroundIn, BlockState state, BlockPos pos) {
    }

    public void setNoGravity(boolean ignored) {
        super.setNoGravity(true);
    }

    public boolean removeWhenFarAway(double distanceToClosestPlayer) {
        return false;
    }


    public SoundEvent getHurtSound(DamageSource ds) {
        return SoundEvents.ARMOR_STAND_HIT;
    }

    public Packet<ClientGamePacketListener> getAddEntityPacket(ServerEntity entity) {
        return new ClientboundAddEntityPacket(this, entity);
    }

    public static AttributeSupplier.Builder voodooPoppet() {
        return LivingEntity.createLivingAttributes().add(Attributes.ATTACK_DAMAGE, 0.0).add(Attributes.MAX_HEALTH, 10.0).add(Attributes.FOLLOW_RANGE, 40.0).add(Attributes.MOVEMENT_SPEED, 0.0);
    }

}

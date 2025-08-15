package com.xfw.spellexpansion.entity;

import com.sammy.malum.MalumMod;
import com.sammy.malum.registry.common.MalumMobEffects;
import com.sammy.malum.registry.common.MalumSpiritTypes;
import com.sammy.malum.visual_effects.SpiritLightSpecs;
import com.xfw.spellexpansion.registry.XEntityRegistry;
import com.xfw.spellexpansion.registry.XSpellRegistry;
import io.redspace.ironsspellbooks.damage.DamageSources;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.Vec3;
import team.lodestar.lodestone.handlers.RenderHandler;
import team.lodestar.lodestone.systems.particle.ParticleEffectSpawner;
import team.lodestar.lodestone.systems.particle.builder.AbstractParticleBuilder;
import team.lodestar.lodestone.systems.particle.render_types.LodestoneWorldParticleRenderType;

import javax.annotation.Nullable;
import java.util.UUID;

public class CrimsonStarMagicCircleEntity extends Entity {
    private static final EntityDataAccessor<Float> DATA_RADIUS = SynchedEntityData.defineId(CrimsonStarMagicCircleEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> DAMAGE = SynchedEntityData.defineId(CrimsonStarMagicCircleEntity.class, EntityDataSerializers.FLOAT);

    private static final float MAX_RADIUS = 32.0F;
    private int durationTick = 600;
    private float fadeTime;
    @Nullable
    private LivingEntity owner;
    @Nullable
    private UUID ownerUUID;

    public CrimsonStarMagicCircleEntity(EntityType<? extends CrimsonStarMagicCircleEntity> entityType, Level level) {
        super(entityType, level);
        this.noPhysics = true;
        this.setRadius(3.0F);
    }

    public CrimsonStarMagicCircleEntity(Level level, double x, double y, double z, float fadeTime, int durationTick, float radius, float damage, LivingEntity casterIn) {
        this(XEntityRegistry.CRIMSON_STAR_MAGIC_CIRCLE.get(), level);
        this.setOwner(casterIn);
        this.fadeTime = fadeTime;
        this.setDuration(durationTick);
        this.setRadius(radius);
        this.setDamage(damage);
        this.setPos(x, y, z);
    }

    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(DATA_RADIUS, 0.5F);
        builder.define(DAMAGE, 0F);
    }

    public void setRadius(float radius) {
        if (!this.level().isClientSide) {
            this.getEntityData().set(DATA_RADIUS, Mth.clamp(radius, 0.0F, 32.0F));
        }
    }

    public float getDamage() {
        return entityData.get(DAMAGE);
    }

    public void setDamage(float damage) {
        entityData.set(DAMAGE, damage);
    }

    public void refreshDimensions() {
        double d0 = this.getX();
        double d1 = this.getY();
        double d2 = this.getZ();
        super.refreshDimensions();
        this.setPos(d0, d1, d2);
    }

    public float getRadius() {
        return this.getEntityData().get(DATA_RADIUS);
    }

    public int getDuration() {
        return this.durationTick;
    }

    public void setDuration(int durationTick) {
        this.durationTick = durationTick;
    }

    public void tick() {
        super.tick();
        float f = this.getRadius();
        if (this.level().isClientSide) {
            int arcLen = Mth.ceil(this.getRadius() * Math.PI);
            if (this.tickCount % 2 == 0) {
                for (int j = 0; j < arcLen; ++j) {
                    float f2 = this.random.nextFloat() * ((float) Math.PI * 2F);
                    double d0 = this.getX() + (double) (Mth.cos(f2) * f) * 0.9;
                    double d2 = this.getY() + j;
                    double d4 = this.getZ() + (double) (Mth.sin(f2) * f) * 0.9;
                    Vec3 norm = new Vec3(0,0.5,0);//向上的火点
                    ParticleEffectSpawner lightSpecs = SpiritLightSpecs.spiritLightSpecs(this.level(), new Vec3(d0, d2, d4), MalumSpiritTypes.INFERNAL_SPIRIT);
                    lightSpecs.getBuilder().modifyData(AbstractParticleBuilder::getScaleData, (d) -> {
                        d.multiplyValue(3F);
                    })
                    .setRenderTarget(RenderHandler.LATE_DELAYED_RENDER).multiplyLifetime(2.5F)
                    .setRenderType(LodestoneWorldParticleRenderType.LUMITRANSPARENT)
                    .enableForcedSpawn()
                    .setMotion(norm);
                    lightSpecs.getBloomBuilder()
                    .setRenderTarget(RenderHandler.LATE_DELAYED_RENDER)
                    .multiplyLifetime(2.5F)
                    .setRenderType(LodestoneWorldParticleRenderType.LUMITRANSPARENT)
                    .setMotion(norm);
                    lightSpecs.spawnParticles();
                }
            }
            if (this.random.nextInt(24) == 0) {
                this.level().playLocalSound(this.getX() + 0.5D, this.getY() + 0.5D, this.getZ() + 0.5D, SoundEvents.BLAZE_BURN, this.getSoundSource(), 1.0F + this.random.nextFloat(), this.random.nextFloat() * 0.7F + 0.3F, false);
            }
        } else {
            if(this.tickCount < this.fadeTime){
                this.setRadius((getRadius() + getRadius()/this.fadeTime));
            }
            if (this.tickCount >= this.fadeTime * 2 + this.durationTick) {
                if(this.getRadius() > 2){
                    this.setRadius(getRadius() - getRadius()/this.fadeTime);
                }else {
                    this.discard();
                }
            }
            if(this.tickCount % 5 == 0){
                int t = MalumMod.RANDOM.nextBoolean() ? -1 : 1;
                Vec3 pos = new Vec3(this.getX()+(MalumMod.RANDOM.nextFloat()-0.5) * this.getRadius()*1.5,this.getY()+ 10 + t * 10, this.getZ()+(MalumMod.RANDOM.nextFloat()-0.5) * this.getRadius()*1.5);
                float velocity = 1.5F;//速度
                REntropicFlameBoltEntity entity = new REntropicFlameBoltEntity(this.level(), pos.x, pos.y, pos.z);
                if(this.owner!= null) entity.setData(this.owner, 10F,0);
                entity.setDeltaMovement(new Vec3(0,velocity * -t,0));
                this.level().addFreshEntity(entity);
            }
        }
        if (this.tickCount % 5 == 0) {
            for (LivingEntity livingentity : this.level().getEntitiesOfClass(LivingEntity.class, this.getBoundingBox())) {
                this.damage(livingentity);
            }
        }

        if (MalumMod.RANDOM.nextInt(24) == 0) {
            this.level().playLocalSound(this.getX() + 0.5D, this.getY() + 0.5D, this.getZ() + 0.5D, SoundEvents.BLAZE_BURN, this.getSoundSource(), 1.0F + this.random.nextFloat(), this.random.nextFloat() * 0.7F + 0.3F, false);
        }
    }

    protected void damage(LivingEntity entity) {
        LivingEntity caster = this.getOwner();
        if (entity.isAlive() && !entity.isInvulnerable() && entity != caster) {
            if (this.tickCount % 5 == 0) {
                boolean flag = DamageSources.applyDamage(entity, getDamage(), XSpellRegistry.DEMON_HARVESTING.get().getDamageSource(this, this.getOwner()));
                if (flag) {
                    MobEffectInstance effect = entity.getEffect(MalumMobEffects.SILENCED);
                    if(effect != null){
                        entity.addEffect(new MobEffectInstance(MalumMobEffects.SILENCED, 20*5,  effect.getAmplifier() + 1, true, true, true));
                    }
                    else {
                        entity.addEffect(new MobEffectInstance(MalumMobEffects.SILENCED, 20*5, 0, true, true, true));
                    }
                    entity.igniteForSeconds(5);
                }
            }
        }
    }

    public void setOwner(@Nullable LivingEntity entity) {
        this.owner = entity;
        this.ownerUUID = entity == null ? null : entity.getUUID();
    }

    @Nullable
    public LivingEntity getOwner() {
        if (this.owner == null && this.ownerUUID != null && this.level() instanceof ServerLevel) {
            Entity entity = ((ServerLevel)this.level()).getEntity(this.ownerUUID);
            if (entity instanceof LivingEntity) {
                this.owner = (LivingEntity)entity;
            }
        }

        return this.owner;
    }

    protected void readAdditionalSaveData(CompoundTag compoundTag) {
        this.tickCount = compoundTag.getInt("Age");
        this.durationTick = compoundTag.getInt("Duration");
        this.fadeTime = compoundTag.getFloat("FadeTime");
        this.setRadius(compoundTag.getFloat("Radius"));
        if (compoundTag.hasUUID("Owner")) {
            this.ownerUUID = compoundTag.getUUID("Owner");
        }
        this.setDamage(compoundTag.getFloat("damage"));
    }

    protected void addAdditionalSaveData(CompoundTag compoundTag) {
        compoundTag.putInt("Age", this.tickCount);
        compoundTag.putInt("Duration", this.durationTick);
        compoundTag.putFloat("FadeTime", this.fadeTime);
        compoundTag.putFloat("Radius", this.getRadius());
        if (this.ownerUUID != null) {
            compoundTag.putUUID("Owner", this.ownerUUID);
        }
        compoundTag.putFloat("damage", this.getDamage());

    }

    public void onSyncedDataUpdated(EntityDataAccessor<?> entityDataAccessor) {
        if (DATA_RADIUS.equals(entityDataAccessor)) {
            this.refreshDimensions();
        }
        super.onSyncedDataUpdated(entityDataAccessor);
    }


    public PushReaction getPistonPushReaction() {//活塞
        return PushReaction.IGNORE;
    }

    public Packet<ClientGamePacketListener> getAddEntityPacket(ServerEntity entity) {
        return new ClientboundAddEntityPacket(this,entity);
    }

    public EntityDimensions getDimensions(Pose pose) {
        return EntityDimensions.scalable(this.getRadius() * 1.8F, 20F);
    }
}

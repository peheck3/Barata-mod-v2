package com.baratas.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.ai.goal.LeapAtTargetGoal;
import net.minecraft.entity.ai.goal.LookAroundGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.entity.ai.goal.RevengeGoal;
import net.minecraft.entity.ai.goal.SwimGoal;
import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class JumpingCockroachEntity extends CockroachEntity {

    private int jumpCooldown = 0;

    public JumpingCockroachEntity(EntityType<? extends HostileEntity> entityType, World world) {
        super(entityType, world);
        this.experiencePoints = 7;
    }

    public static DefaultAttributeContainer.Builder createJumpingCockroachAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 14.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.35)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 4.5)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 24.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new LeapAtTargetGoal(this, 0.65F));
        this.goalSelector.add(2, new MeleeAttackGoal(this, 1.3D, false));
        this.goalSelector.add(5, new WanderAroundFarGoal(this, 1.0D));
        this.goalSelector.add(6, new LookAtEntityGoal(this, PlayerEntity.class, 14.0F));
        this.goalSelector.add(7, new LookAroundGoal(this));

        this.targetSelector.add(1, new RevengeGoal(this).setGroupRevenge());
        this.targetSelector.add(2, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.getWorld().isClient) {
            if (jumpCooldown > 0) {
                jumpCooldown--;
            }
            LivingEntity target = this.getTarget();
            if (target != null && target.isAlive() && this.isOnGround() && jumpCooldown == 0) {
                double distSq = this.squaredDistanceTo(target);
                if (distSq > 4.0D && distSq < 81.0D) {
                    Vec3d toTarget = target.getPos().subtract(this.getPos());
                    Vec3d horiz = new Vec3d(toTarget.x, 0.0, toTarget.z).normalize();
                    this.setVelocity(horiz.x * 0.85, 0.62, horiz.z * 0.85);
                    this.velocityDirty = true;
                    this.playSound(SoundEvents.ENTITY_SPIDER_AMBIENT, 0.6F, 1.8F);
                    this.jumpCooldown = 35 + this.random.nextInt(25);
                }
            }
        }
    }

    @Override
    public boolean handleFallDamage(float fallDistance, float damageMultiplier, DamageSource damageSource) {
        return false;
    }
}

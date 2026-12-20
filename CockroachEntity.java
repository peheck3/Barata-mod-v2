package com.baratas.entity;

import com.baratas.BaratasMod;
import net.minecraft.block.BlockState;
import net.minecraft.entity.EntityData;
import net.minecraft.entity.EntityGroup;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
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
import net.minecraft.nbt.NbtCompound;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Difficulty;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class CockroachEntity extends HostileEntity {

    public CockroachEntity(EntityType<? extends HostileEntity> entityType, World world) {
        super(entityType, world);
        this.experiencePoints = 4;
    }

    public static DefaultAttributeContainer.Builder createCockroachAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 10.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.36)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 2.5)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 20.0);
    }

    public static boolean canCockroachSpawn(EntityType<? extends HostileEntity> type,
                                            ServerWorldAccess world,
                                            SpawnReason spawnReason,
                                            BlockPos pos,
                                            Random random) {
        return world.getDifficulty() != Difficulty.PEACEFUL
                && HostileEntity.canSpawnInDark(type, world, spawnReason, pos, random);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(2, new MeleeAttackGoal(this, 1.25D, false));
        this.goalSelector.add(5, new WanderAroundFarGoal(this, 0.95D));
        this.goalSelector.add(6, new LookAtEntityGoal(this, PlayerEntity.class, 12.0F));
        this.goalSelector.add(7, new LookAroundGoal(this));

        this.targetSelector.add(1, new RevengeGoal(this).setGroupRevenge());
        this.targetSelector.add(2, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    @Nullable
    @Override
    public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason,
                                 @Nullable EntityData entityData, @Nullable NbtCompound entityNbt) {
        EntityData data = super.initialize(world, difficulty, spawnReason, entityData, entityNbt);

        // When small cockroaches spawn naturally, 35% chance to spawn 1-2 Giant Cockroaches alongside them!
        if (this.getClass() == CockroachEntity.class && spawnReason == SpawnReason.NATURAL && world.getRandom().nextFloat() < 0.35F) {
            int giantCount = 1 + world.getRandom().nextInt(2); // 1 or 2 giant roaches
            for (int i = 0; i < giantCount; i++) {
                GiantCockroachEntity giant = BaratasMod.GIANT_COCKROACH.create(world.toServerWorld());
                if (giant != null) {
                    double ox = (world.getRandom().nextDouble() - 0.5D) * 4.0D;
                    double oz = (world.getRandom().nextDouble() - 0.5D) * 4.0D;
                    giant.refreshPositionAndAngles(this.getX() + ox, this.getY(), this.getZ() + oz, world.getRandom().nextFloat() * 360.0F, 0.0F);
                    giant.initialize(world, difficulty, SpawnReason.REINFORCEMENT, null, null);
                    world.spawnEntity(giant);
                }
            }
        }
        return data;
    }

    public boolean isFlyingState() {
        return false;
    }

    public boolean isJumpingState() {
        return !this.isOnGround();
    }

    @Override
    public EntityGroup getGroup() {
        return EntityGroup.ARTHROPOD;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.ENTITY_SILVERFISH_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_SILVERFISH_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ENTITY_SILVERFISH_DEATH;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(SoundEvents.ENTITY_SPIDER_STEP, 0.15F, 1.6F);
    }
}

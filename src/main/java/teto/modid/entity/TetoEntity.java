package teto.modid.entity;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

import java.util.EnumSet;
import java.util.UUID;

public class TetoEntity extends PathfinderMob {

    private static final EntityDataAccessor<Boolean> WAITING =
            SynchedEntityData.defineId(
                    TetoEntity.class,
                    EntityDataSerializers.BOOLEAN
            );

    private UUID ownerUUID;

    public TetoEntity(
            EntityType<? extends PathfinderMob> entityType,
            Level level
    ) {
        super(entityType, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.28D)
                .add(Attributes.FOLLOW_RANGE, 32.0D);
    }

    @Override
    protected void defineSynchedData(
            SynchedEntityData.Builder builder
    ) {
        super.defineSynchedData(builder);
        builder.define(WAITING, false);
    }

    @Override
    protected void registerGoals() {

        this.goalSelector.addGoal(
                1,
                new FollowOwnerGoal()
        );

        this.goalSelector.addGoal(
                2,
                new LookAtPlayerGoal(
                        this,
                        Player.class,
                        8.0F
                )
        );
    }

    // Не позволяем Тето исчезать из-за удаления далёких мобов.
    @Override
    public boolean removeWhenFarAway(double distanceToClosestPlayer) {
        return false;
    }

    public void setOwner(Player player) {
        ownerUUID = player.getUUID();
    }

    public UUID getOwnerUUID() {
        return ownerUUID;
    }

    private Player getOwner() {
        return ownerUUID == null
                ? null
                : level().getPlayerByUUID(ownerUUID);
    }

    public boolean isWaiting() {
        return entityData.get(WAITING);
    }

    private void setWaiting(boolean waiting) {

        entityData.set(WAITING, waiting);

        if (waiting) {
            getNavigation().stop();
        }
    }

    // Переключение режима взаимодействием с Тето.
    @Override
    protected InteractionResult mobInteract(
            Player player,
            InteractionHand hand
    ) {

        if (level().isClientSide()) {
            return InteractionResult.SUCCESS;
        }

        // Управлять Тето может только её владелец.
        if (ownerUUID != null &&
                ownerUUID.equals(player.getUUID())) {

            setWaiting(!isWaiting());

            return InteractionResult.CONSUME;
        }

        return InteractionResult.PASS;
    }

    // Сохранение данных сущности.
    @Override
    public void addAdditionalSaveData(CompoundTag tag) {

        super.addAdditionalSaveData(tag);

        if (ownerUUID != null) {
            tag.putUUID("Owner", ownerUUID);
        }

        tag.putBoolean("Waiting", isWaiting());
    }

    // Загрузка данных сущности.
    @Override
    public void readAdditionalSaveData(CompoundTag tag) {

        super.readAdditionalSaveData(tag);

        ownerUUID = tag.hasUUID("Owner")
                ? tag.getUUID("Owner")
                : null;

        setWaiting(tag.getBoolean("Waiting"));
    }

    // AI следования за владельцем.
    private class FollowOwnerGoal extends Goal {

        private final PathNavigation navigation =
                TetoEntity.this.getNavigation();

        private Player owner;

        private int updateCountdown;

        public FollowOwnerGoal() {

            setFlags(
                    EnumSet.of(
                            Goal.Flag.MOVE,
                            Goal.Flag.LOOK
                    )
            );
        }

        @Override
        public boolean canUse() {

            if (isWaiting()) {
                return false;
            }

            owner = getOwner();

            return owner != null
                    && owner.isAlive()
                    && TetoEntity.this.distanceToSqr(owner) > 9.0D;
        }

        @Override
        public boolean canContinueToUse() {

            return !isWaiting()
                    && owner != null
                    && owner.isAlive()
                    && TetoEntity.this.distanceToSqr(owner) > 6.25D;
        }

        @Override
        public void start() {
            updateCountdown = 0;
        }

        @Override
        public void stop() {

            owner = null;
            navigation.stop();
        }

        @Override
        public void tick() {

            if (owner == null) {
                return;
            }

            TetoEntity.this.getLookControl().setLookAt(owner);

            if (--updateCountdown <= 0) {

                updateCountdown = 10;

                navigation.moveTo(owner, 1.15D);
            }
        }
    }
}
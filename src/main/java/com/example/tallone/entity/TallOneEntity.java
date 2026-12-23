package com.example.tallone.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

public class TallOneEntity extends Monster {

    private int chaseTicks = 0;

    public TallOneEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.setNoGravity(false);
        this.xpReward = 50;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 200.0)
                .add(Attributes.MOVEMENT_SPEED, 0.32)   // быстрее игрока
                .add(Attributes.ATTACK_DAMAGE, 8.0)
                .add(Attributes.FOLLOW_RANGE, 64.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0)
                .add(Attributes.ARMOR, 5.0);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.4, true));
        this.goalSelector.addGoal(2, new WaterAvoidingRandomStrollGoal(this, 1.0));
        this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 32.0f));

        this.targetSelector.addGoal(0, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public void tick() {
        super.tick();
        chaseTicks++;

        if (this.level().isClientSide) return;

        // Каждые 5 сек проверяем условия: телепорт в тени / исчезновение на свету
        if (chaseTicks % 100 == 0) {
            Player target = this.level().getNearestPlayer(this, 48.0);
            if (target != null) {
                teleportNearTarget(target);
                playAmbientSound();
            }
        }

        // Дезориентирующий звук при приближении
        if (chaseTicks % 60 == 0) {
            Player target = this.level().getNearestPlayer(this, 12.0);
            if (target != null) {
                this.level().playSound(null, this.blockPosition(),
                        SoundEvents.ENDERMAN_STARE, SoundSource.HOSTILE, 1.5f, 0.5f);
            }
        }

        // На свету (блок света > 10) монстр "растворяется"
        if (this.level().getMaxLocalRawBrightness(this.blockPosition()) > 10) {
            if (this.tickCount % 20 == 0) {
                this.hurt(this.damageSources().magic(), 4.0f);
            }
        }
    }

    private void teleportNearTarget(Player target) {
        // Ищем тёмную точку в радиусе 8-20 блоков от игрока, вне его поля зрения (сзади)
        for (int i = 0; i < 20; i++) {
            double angle = Math.toRadians(target.getYRot() + 180 + (random.nextInt(120) - 60));
            double dist = 10 + random.nextInt(10);
            double x = target.getX() + Math.cos(angle) * dist;
            double z = target.getZ() + Math.sin(angle) * dist;
            BlockPos pos = new BlockPos((int) x, (int) target.getY(), (int) z);

            if (this.level().getMaxLocalRawBrightness(pos) <= 4) {
                // находим поверхность
                for (int dy = 4; dy >= -4; dy--) {
                    BlockPos check = pos.above(dy);
                    if (this.level().getBlockState(check.below()).isSolid()
                            && this.level().isEmptyBlock(check)
                            && this.level().isEmptyBlock(check.above())) {
                        this.teleportTo(check.getX() + 0.5, check.getY(), check.getZ() + 0.5);
                        return;
                    }
                }
            }
        }
    }

    private void playTallOneSound(); {
        this.level().playSound(null, this.blockPosition(),
                SoundEvents.WARDEN_HEARTBEAT, SoundSource.HOSTILE, 2.0f, 0.4f);
    }

    @Override
    public boolean removeWhenFarAway(double dist) { return false; } // не деспавнится

    @Override
    public boolean fireImmune() { return true; }

    @Override
    public Vec3 getLookAngle() { return super.getLookAngle(); }
}
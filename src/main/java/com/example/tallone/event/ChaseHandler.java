package com.example.tallone.event;

import com.example.tallone.entity.TallOneEntity;
import com.example.tallone.registry.ModEntities;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import java.util.Random;

public class ChaseHandler {
    private int tick = 0;
    private final Random rng = new Random();

    @SubscribeEvent
    public void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        if (!(event.player instanceof ServerPlayer player)) return;
        if (++tick % 200 != 0) return;   // каждые 10 сек

        ServerLevel level = player.serverLevel();
        // Только ночью и в темноте
        if (level.getDayTime() % 24000 < 13000) return;
        if (level.getMaxLocalRawBrightness(player.blockPosition()) > 7) return;

        // Уже есть монстр рядом?
        boolean exists = !level.getEntitiesOfClass(TallOneEntity.class,
                player.getBoundingBox().inflate(64)).isEmpty();
        if (exists) return;

        // 15% шанс на спавн
        if (rng.nextInt(100) < 15) {
            TallOneEntity entity = ModEntities.TALL_ONE.get().create(level);
            if (entity != null) {
                double dx = player.getX() + (rng.nextDouble() - 0.5) * 40;
                double dz = player.getZ() + (rng.nextDouble() - 0.5) * 40;
                entity.moveTo(dx, player.getY(), dz, rng.nextFloat()*360, 0);
                level.addFreshEntity(entity);
                level.playSound(null, player.blockPosition(),
                        net.minecraft.sounds.SoundEvents.WARDEN_EMERGE,
                        net.minecraft.sounds.SoundSource.HOSTILE, 3.0f, 0.5f);
            }
        }
    }
}
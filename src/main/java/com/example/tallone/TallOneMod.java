package com.example.tallone;

import com.example.tallone.registry.ModEntities;
import com.mojang.logging.LogUtils;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(TallOneMod.MODID)
public class TallOneMod {
    public static final String MODID = "tallone";

    public TallOneMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModEntities.ENTITIES.register(bus);
        MinecraftForge.EVENT_BUS.register(new com.example.tallone.event.ChaseHandler());
    }
}
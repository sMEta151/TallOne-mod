package com.example.tallone.registry;

import com.example.tallone.TallOneMod;
import com.example.tallone.entity.TallOneEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, TallOneMod.MODID);

    public static final RegistryObject<EntityType<TallOneEntity>> TALL_ONE =
            ENTITIES.register("tall_one",
                () -> EntityType.Builder.of(TallOneEntity::new, MobCategory.MONSTER)
                        .sized(0.8f, 3.6f)          // высокий и узкий
                        .clientTrackingRange(128)
                        .build(new ResourceLocation(TallOneMod.MODID, "tall_one").toString()));
}
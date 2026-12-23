package com.example.tallone.entity;

import com.example.tallone.TallOneMod;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class TallOneRenderer extends MobRenderer<TallOneEntity, TallOneModel> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(TallOneMod.MODID, "textures/entity/tall_one.png");

    public TallOneRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new TallOneModel(ctx.bakeLayer(TallOneModel.LAYER)), 0.3f);
    }

    @Override
    public ResourceLocation getTextureLocation(TallOneEntity entity) {
        return TEXTURE;
    }
}
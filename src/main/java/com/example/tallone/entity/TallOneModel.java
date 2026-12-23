package com.example.tallone.entity;

import com.example.tallone.TallOneMod;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.monster.Monster;

public class TallOneModel extends HumanoidModel<TallOneEntity> {
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(new ResourceLocation(TallOneMod.MODID, "tall_one"), "main");

    public TallOneModel(ModelPart root) { super(root); }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = HumanoidModel.createMesh(CubeDeformation.NONE, 0.0f);
        PartDefinition root = mesh.getRoot();
        // Вытянутые конечности: стандарт * 2 по Y
        PartDefinition body = root.getChild("body");
        body.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(16,16).addBox(-4,-12, -2, 8, 12, 4),
                PartPose.offset(0, 12, 0));
        return LayerDefinition.create(mesh, 64, 64);
    }
}
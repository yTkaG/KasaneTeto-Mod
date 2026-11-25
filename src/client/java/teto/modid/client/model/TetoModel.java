
package teto.modid.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.util.Mth;

import teto.modid.entity.TetoEntity;

public class TetoModel extends EntityModel<TetoEntity> {

    private final ModelPart root;

    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart rightArm;
    private final ModelPart leftArm;
    private final ModelPart rightLeg;
    private final ModelPart leftLeg;

    public TetoModel(ModelPart root) {

        super(RenderType::entityCutoutNoCull);

        this.root = root;

        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.rightArm = root.getChild("right_arm");
        this.leftArm = root.getChild("left_arm");
        this.rightLeg = root.getChild("right_leg");
        this.leftLeg = root.getChild("left_leg");
    }

    public static LayerDefinition createBodyLayer() {

        MeshDefinition mesh = new MeshDefinition();

        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild(
                "head",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-4, -8, -4, 8, 8, 8),
                PartPose.offset(0, 0, 0)
        );

        root.addOrReplaceChild(
                "body",
                CubeListBuilder.create()
                        .texOffs(16, 16)
                        .addBox(-4, 0, -2, 8, 12, 4),
                PartPose.offset(0, 0, 0)
        );

        root.addOrReplaceChild(
                "right_arm",
                CubeListBuilder.create()
                        .texOffs(40, 16)
                        .addBox(-3, -2, -2, 4, 12, 4),
                PartPose.offset(-5, 2, 0)
        );

        root.addOrReplaceChild(
                "left_arm",
                CubeListBuilder.create()
                        .texOffs(40, 16)
                        .mirror()
                        .addBox(-1, -2, -2, 4, 12, 4),
                PartPose.offset(5, 2, 0)
        );

        root.addOrReplaceChild(
                "right_leg",
                CubeListBuilder.create()
                        .texOffs(0, 16)
                        .addBox(-2, 0, -2, 4, 12, 4),
                PartPose.offset(-2, 12, 0)
        );

        root.addOrReplaceChild(
                "left_leg",
                CubeListBuilder.create()
                        .texOffs(0, 16)
                        .mirror()
                        .addBox(-2, 0, -2, 4, 12, 4),
                PartPose.offset(2, 12, 0)
        );

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(
            TetoEntity entity,
            float limbSwing,
            float limbSwingAmount,
            float ageInTicks,
            float netHeadYaw,
            float headPitch
    ) {

        head.yRot = netHeadYaw * Mth.DEG_TO_RAD;
        head.xRot = headPitch * Mth.DEG_TO_RAD;

        rightArm.xRot =
                Mth.cos(limbSwing * 0.6662F + Mth.PI)
                        * 2.0F * limbSwingAmount * 0.5F;

        leftArm.xRot =
                Mth.cos(limbSwing * 0.6662F)
                        * 2.0F * limbSwingAmount * 0.5F;

        rightLeg.xRot =
                Mth.cos(limbSwing * 0.6662F)
                        * 1.4F * limbSwingAmount;

        leftLeg.xRot =
                Mth.cos(limbSwing * 0.6662F + Mth.PI)
                        * 1.4F * limbSwingAmount;

        body.yRot = 0.0F;
    }

    @Override
    public void renderToBuffer(
            PoseStack poseStack,
            VertexConsumer vertexConsumer,
            int packedLight,
            int packedOverlay,
            int color
    ) {

        root.render(
                poseStack,
                vertexConsumer,
                packedLight,
                packedOverlay,
                color
        );
    }
}

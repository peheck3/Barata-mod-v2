package com.baratas.client;

import com.baratas.BaratasMod;
import com.baratas.entity.CockroachEntity;
import net.minecraft.client.model.Dilation;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

public class RealisticCockroachModel<T extends CockroachEntity> extends SinglePartEntityModel<T> {

    public static final EntityModelLayer LAYER_LOCATION =
            new EntityModelLayer(new Identifier(BaratasMod.MOD_ID, "realistic_cockroach"), "main");

    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart leftAntennaBase;
    private final ModelPart leftAntennaTip;
    private final ModelPart rightAntennaBase;
    private final ModelPart rightAntennaTip;

    private final ModelPart abdomenMid;
    private final ModelPart abdomenRear;

    private final ModelPart leftWingOuter;
    private final ModelPart rightWingOuter;
    private final ModelPart leftWingInner;
    private final ModelPart rightWingInner;

    private final ModelPart legL1Upper, legL1Lower;
    private final ModelPart legL2Upper, legL2Lower;
    private final ModelPart legL3Upper, legL3Lower;
    private final ModelPart legR1Upper, legR1Lower;
    private final ModelPart legR2Upper, legR2Lower;
    private final ModelPart legR3Upper, legR3Lower;

    public RealisticCockroachModel(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.head = this.body.getChild("head");
        this.leftAntennaBase = this.head.getChild("left_antenna_base");
        this.leftAntennaTip = this.leftAntennaBase.getChild("left_antenna_tip");
        this.rightAntennaBase = this.head.getChild("right_antenna_base");
        this.rightAntennaTip = this.rightAntennaBase.getChild("right_antenna_tip");

        ModelPart abdomenFront = this.body.getChild("abdomen_front");
        this.abdomenMid = abdomenFront.getChild("abdomen_mid");
        this.abdomenRear = this.abdomenMid.getChild("abdomen_rear");

        this.leftWingOuter = this.body.getChild("left_wing_outer");
        this.rightWingOuter = this.body.getChild("right_wing_outer");
        this.leftWingInner = this.body.getChild("left_wing_inner");
        this.rightWingInner = this.body.getChild("right_wing_inner");

        this.legL1Upper = this.body.getChild("leg_l1_upper");
        this.legL1Lower = this.legL1Upper.getChild("leg_l1_lower");
        this.legL2Upper = this.body.getChild("leg_l2_upper");
        this.legL2Lower = this.legL2Upper.getChild("leg_l2_lower");
        this.legL3Upper = this.body.getChild("leg_l3_upper");
        this.legL3Lower = this.legL3Upper.getChild("leg_l3_lower");

        this.legR1Upper = this.body.getChild("leg_r1_upper");
        this.legR1Lower = this.legR1Upper.getChild("leg_r1_lower");
        this.legR2Upper = this.body.getChild("leg_r2_upper");
        this.legR2Lower = this.legR2Upper.getChild("leg_r2_lower");
        this.legR3Upper = this.body.getChild("leg_r3_upper");
        this.legR3Lower = this.legR3Upper.getChild("leg_r3_lower");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData root = modelData.getRoot();

        // Central thorax + curved pronotum shield
        ModelPartData body = root.addChild("body",
                ModelPartBuilder.create()
                        // Main thorax
                        .uv(0, 0).cuboid(-3.5F, -2.0F, -4.0F, 7.0F, 3.0F, 6.0F, new Dilation(0.0F))
                        // Domed pronotum shield over head/thorax
                        .uv(0, 2).cuboid(-4.0F, -2.6F, -6.2F, 8.0F, 1.4F, 4.5F, new Dilation(0.05F)),
                ModelTransform.pivot(0.0F, 20.5F, 0.0F));

        // Head tucked slightly under pronotum
        ModelPartData head = body.addChild("head",
                ModelPartBuilder.create()
                        .uv(32, 0).cuboid(-2.2F, -1.2F, -2.8F, 4.4F, 2.4F, 2.8F, new Dilation(0.0F))
                        // Compound eyes
                        .uv(52, 0).cuboid(-2.5F, -1.0F, -2.3F, 1.0F, 1.4F, 1.4F, new Dilation(0.05F))
                        .uv(52, 0).cuboid(1.5F, -1.0F, -2.3F, 1.0F, 1.4F, 1.4F, new Dilation(0.05F))
                        // Mandibles
                        .uv(34, 6).cuboid(-1.4F, 0.4F, -3.5F, 0.9F, 0.9F, 1.0F, new Dilation(0.0F))
                        .uv(34, 6).cuboid(0.5F, 0.4F, -3.5F, 0.9F, 0.9F, 1.0F, new Dilation(0.0F)),
                ModelTransform.of(0.0F, -0.3F, -4.2F, 0.25F, 0.0F, 0.0F));

        // Long segmented realistic antennae
        ModelPartData leftAntBase = head.addChild("left_antenna_base",
                ModelPartBuilder.create().uv(34, 40).cuboid(-0.25F, -0.25F, -7.0F, 0.5F, 0.5F, 7.0F),
                ModelTransform.of(1.1F, -0.5F, -2.4F, -0.25F, -0.38F, 0.0F));
        leftAntBase.addChild("left_antenna_tip",
                ModelPartBuilder.create().uv(34, 42).cuboid(-0.2F, -0.2F, -7.5F, 0.4F, 0.4F, 7.5F),
                ModelTransform.of(0.0F, 0.0F, -6.8F, 0.22F, -0.18F, 0.0F));

        ModelPartData rightAntBase = head.addChild("right_antenna_base",
                ModelPartBuilder.create().uv(34, 40).cuboid(-0.25F, -0.25F, -7.0F, 0.5F, 0.5F, 7.0F),
                ModelTransform.of(-1.1F, -0.5F, -2.4F, -0.25F, 0.38F, 0.0F));
        rightAntBase.addChild("right_antenna_tip",
                ModelPartBuilder.create().uv(34, 42).cuboid(-0.2F, -0.2F, -7.5F, 0.4F, 0.4F, 7.5F),
                ModelTransform.of(0.0F, 0.0F, -6.8F, 0.22F, 0.18F, 0.0F));

        // 3-segment tapered abdomen + rear cerci
        ModelPartData abdFront = body.addChild("abdomen_front",
                ModelPartBuilder.create().uv(0, 16).cuboid(-4.0F, -1.9F, 0.0F, 8.0F, 3.0F, 4.5F),
                ModelTransform.pivot(0.0F, 0.0F, 1.8F));

        ModelPartData abdMid = abdFront.addChild("abdomen_mid",
                ModelPartBuilder.create().uv(2, 18).cuboid(-3.6F, -1.6F, 0.0F, 7.2F, 2.6F, 4.2F),
                ModelTransform.pivot(0.0F, 0.1F, 4.2F));

        ModelPartData abdRear = abdMid.addChild("abdomen_rear",
                ModelPartBuilder.create()
                        .uv(4, 22).cuboid(-2.6F, -1.2F, 0.0F, 5.2F, 2.0F, 3.2F)
                        // Cerci (tail sensory spikes)
                        .uv(34, 44).cuboid(1.2F, -0.4F, 2.8F, 0.5F, 0.5F, 2.6F)
                        .uv(34, 44).cuboid(-1.7F, -0.4F, 2.8F, 0.5F, 0.5F, 2.6F),
                ModelTransform.pivot(0.0F, 0.2F, 4.0F));

        // Outer leathery wings (tegmina)
        body.addChild("left_wing_outer",
                ModelPartBuilder.create().uv(32, 16).cuboid(0.0F, -0.35F, 0.0F, 4.2F, 0.6F, 13.0F),
                ModelTransform.of(0.1F, -2.2F, -1.5F, 0.04F, 0.04F, 0.0F));
        body.addChild("right_wing_outer",
                ModelPartBuilder.create().uv(32, 16).mirrored().cuboid(-4.2F, -0.35F, 0.0F, 4.2F, 0.6F, 13.0F),
                ModelTransform.of(-0.1F, -2.2F, -1.5F, 0.04F, -0.04F, 0.0F));

        // Inner translucent flying wings
        body.addChild("left_wing_inner",
                ModelPartBuilder.create().uv(0, 36).cuboid(0.0F, -0.2F, 0.0F, 3.8F, 0.25F, 12.0F),
                ModelTransform.of(0.1F, -1.95F, -1.0F, 0.02F, 0.02F, 0.0F));
        body.addChild("right_wing_inner",
                ModelPartBuilder.create().uv(0, 36).mirrored().cuboid(-3.8F, -0.2F, 0.0F, 3.8F, 0.25F, 12.0F),
                ModelTransform.of(-0.1F, -1.95F, -1.0F, 0.02F, -0.02F, 0.0F));

        // 6 Articulated Spiny Legs (Upper Femur + Lower Tibia/Tarsus)
        addArticulatedLeg(body, "leg_l1", true,  3.2F,  0.4F, -2.8F,  0.55F, 5.2F, 5.8F);
        addArticulatedLeg(body, "leg_l2", true,  3.5F,  0.4F,  0.2F,  0.00F, 6.2F, 7.0F);
        addArticulatedLeg(body, "leg_l3", true,  3.4F,  0.4F,  3.2F, -0.60F, 7.4F, 8.6F);

        addArticulatedLeg(body, "leg_r1", false, -3.2F, 0.4F, -2.8F, -0.55F, 5.2F, 5.8F);
        addArticulatedLeg(body, "leg_r2", false, -3.5F, 0.4F,  0.2F,  0.00F, 6.2F, 7.0F);
        addArticulatedLeg(body, "leg_r3", false, -3.4F, 0.4F,  3.2F,  0.60F, 7.4F, 8.6F);

        return TexturedModelData.of(modelData, 64, 64);
    }

    private static void addArticulatedLeg(ModelPartData parent, String prefix, boolean isLeft,
                                          float px, float py, float pz, float yaw,
                                          float upperLen, float lowerLen) {
        float dir = isLeft ? 1.0F : -1.0F;
        float upperStart = isLeft ? 0.0F : -upperLen;
        float lowerStart = isLeft ? 0.0F : -lowerLen;

        // Femur rises outward at an insect-like upward knee angle
        ModelPartData upper = parent.addChild(prefix + "_upper",
                ModelPartBuilder.create()
                        .uv(34, 38).cuboid(upperStart, -0.55F, -0.55F, upperLen, 1.1F, 1.1F),
                ModelTransform.of(px, py, pz, 0.0F, yaw, isLeft ? -0.45F : 0.45F));

        // Tibia bends sharply downward to touch the ground
        upper.addChild(prefix + "_lower",
                ModelPartBuilder.create()
                        .uv(38, 46).cuboid(lowerStart, -0.4F, -0.4F, lowerLen, 0.8F, 0.8F),
                ModelTransform.of(dir * upperLen, 0.0F, 0.0F, 0.0F, 0.0F, isLeft ? 1.18F : -1.18F));
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }

    @Override
    public void setAngles(T entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        // Head slight look
        this.head.yaw = MathHelper.clamp(headYaw * ((float) Math.PI / 180.0F), -0.45F, 0.45F);
        this.head.pitch = 0.25F + MathHelper.clamp(headPitch * ((float) Math.PI / 180.0F), -0.35F, 0.35F);

        // Twitchy realistic antennae
        float antWave1 = MathHelper.sin(animationProgress * 0.45F) * 0.18F;
        float antWave2 = MathHelper.cos(animationProgress * 0.62F) * 0.22F;
        this.leftAntennaBase.pitch = -0.25F + antWave1;
        this.leftAntennaBase.yaw = -0.38F + antWave2 * 0.6F;
        this.leftAntennaTip.pitch = 0.22F - antWave2;

        this.rightAntennaBase.pitch = -0.25F - antWave1;
        this.rightAntennaBase.yaw = 0.38F - antWave2 * 0.6F;
        this.rightAntennaTip.pitch = 0.22F + antWave2;

        // Subtle abdomen breathing
        float breathe = MathHelper.sin(animationProgress * 0.18F) * 0.04F;
        this.abdomenMid.pitch = breathe;
        this.abdomenRear.pitch = breathe * 1.4F;

        // Tripod insect gait for 6 articulated legs
        float speed = 1.65F;
        float amp = Math.min(limbDistance, 1.0F) * 0.55F;
        float sA = MathHelper.sin(limbAngle * speed) * amp;
        float sB = MathHelper.sin(limbAngle * speed + (float) Math.PI) * amp;
        float liftA = Math.max(0.0F, MathHelper.cos(limbAngle * speed)) * amp * 0.5F;
        float liftB = Math.max(0.0F, MathHelper.cos(limbAngle * speed + (float) Math.PI)) * amp * 0.5F;

        // Tripod A: L1, R2, L3 | Tripod B: R1, L2, R3
        this.legL1Upper.yaw =  0.55F + sA;
        this.legL1Upper.roll = -0.45F - liftA;
        this.legL1Lower.roll =  1.18F + liftA * 0.7F;

        this.legR2Upper.yaw =  0.00F - sA;
        this.legR2Upper.roll =  0.45F + liftA;
        this.legR2Lower.roll = -1.18F - liftA * 0.7F;

        this.legL3Upper.yaw = -0.60F + sA;
        this.legL3Upper.roll = -0.45F - liftA;
        this.legL3Lower.roll =  1.18F + liftA * 0.7F;

        this.legR1Upper.yaw = -0.55F - sB;
        this.legR1Upper.roll =  0.45F + liftB;
        this.legR1Lower.roll = -1.18F - liftB * 0.7F;

        this.legL2Upper.yaw =  0.00F + sB;
        this.legL2Upper.roll = -0.45F - liftB;
        this.legL2Lower.roll =  1.18F + liftB * 0.7F;

        this.legR3Upper.yaw =  0.60F - sB;
        this.legR3Upper.roll =  0.45F + liftB;
        this.legR3Lower.roll = -1.18F - liftB * 0.7F;

        // Wing animation (frenetic buzzing when flying!)
        if (entity.isFlyingState()) {
            float flap = MathHelper.sin(animationProgress * 2.6F) * 0.52F;
            this.leftWingOuter.yaw = 0.78F;
            this.leftWingOuter.pitch = 0.25F + flap * 0.35F;
            this.leftWingOuter.roll = -0.35F + flap * 0.6F;

            this.rightWingOuter.yaw = -0.78F;
            this.rightWingOuter.pitch = 0.25F + flap * 0.35F;
            this.rightWingOuter.roll = 0.35F - flap * 0.6F;

            this.leftWingInner.yaw = 1.05F;
            this.leftWingInner.pitch = 0.15F;
            this.leftWingInner.roll = -0.2F + flap;

            this.rightWingInner.yaw = -1.05F;
            this.rightWingInner.pitch = 0.15F;
            this.rightWingInner.roll = 0.2F - flap;
        } else {
            // Folded flat on the back
            this.leftWingOuter.yaw = 0.04F;
            this.leftWingOuter.pitch = 0.04F;
            this.leftWingOuter.roll = 0.0F;

            this.rightWingOuter.yaw = -0.04F;
            this.rightWingOuter.pitch = 0.04F;
            this.rightWingOuter.roll = 0.0F;

            this.leftWingInner.yaw = 0.02F;
            this.leftWingInner.pitch = 0.02F;
            this.leftWingInner.roll = 0.0F;

            this.rightWingInner.yaw = -0.02F;
            this.rightWingInner.pitch = 0.02F;
            this.rightWingInner.roll = 0.0F;
        }
    }
}

package net.zywiolak.bonedrake.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

public class BoneDrakeModel extends EntityModel<EnderDragonEntity> {

    public static final EntityModelLayer MODEL_LAYER = new EntityModelLayer(
            Identifier.of("bonedrake", "bonedrake"), "main"
    );

    private final ModelPart root;
    private final ModelPart Head2;
    private final ModelPart Horns;
    private final ModelPart Jaw2;
    private final ModelPart Tooths;
    private final ModelPart Tooth1;
    private final ModelPart Tooth2;
    private final ModelPart Eyes;
    private final ModelPart Neck;
    private final ModelPart MyNeck6;
    private final ModelPart MyNeck7;
    private final ModelPart MyNeck8;
    private final ModelPart Neck9;
    private final ModelPart Neck10;
    private final ModelPart Tail13;
    private final ModelPart Tail14;
    private final ModelPart Tail15;
    private final ModelPart Tail16;
    private final ModelPart Tail17;
    private final ModelPart Tail18;
    private final ModelPart Tail19;
    private final ModelPart Tail20;
    private final ModelPart Tail21;
    private final ModelPart Tail22;
    private final ModelPart Tail23;
    private final ModelPart Tail24;
    private final ModelPart Body2;
    private final ModelPart Chest1;
    private final ModelPart Chest2;
    private final ModelPart Chest3;
    private final ModelPart Chest4;
    private final ModelPart Chest5;
    private final ModelPart Chest6;
    private final ModelPart Chest7;
    private final ModelPart Chest8;
    private final ModelPart Chest9;
    private final ModelPart Chest10;
    private final ModelPart Chest11;
    private final ModelPart Shoulders;
    private final ModelPart R_FullArm;
    private final ModelPart R_Arm;
    private final ModelPart R_FrontFoot;
    private final ModelPart R_LowerArm;
    private final ModelPart L_FullArm;
    private final ModelPart L_FrontFoot;
    private final ModelPart L_LowerArm;
    private final ModelPart L_Arm;
    private final ModelPart L_FullLeg;
    private final ModelPart L_Leg;
    private final ModelPart L_Leg_1;
    private final ModelPart L_Leg_2;
    private final ModelPart L_Leg_3;
    private final ModelPart L_Sheen;
    private final ModelPart L_Sheen_2;
    private final ModelPart L_Sheen_1;
    private final ModelPart L_Foot;
    private final ModelPart Toes;
    private final ModelPart L_MidFoot;
    private final ModelPart R_FullLeg;
    private final ModelPart R_Leg;
    private final ModelPart R_Leg_1;
    private final ModelPart R_Leg_2;
    private final ModelPart R_Leg_3;
    private final ModelPart R_Sheen;
    private final ModelPart R_Sheen_2;
    private final ModelPart R_Sheen_1;
    private final ModelPart R_Foot;
    private final ModelPart Toes2;
    private final ModelPart L_Wing;
    private final ModelPart L_Wing_Tip;
    private final ModelPart R_Wing;
    private final ModelPart R_Wing_Tip;
    private final ModelPart[] tailParts;

    public BoneDrakeModel(ModelPart root) {
        this.root = root;
        this.Head2 = root.getChild("Head2");
        this.Horns = this.Head2.getChild("Horns");
        this.Jaw2 = this.Head2.getChild("Jaw2");
        this.Tooths = this.Head2.getChild("Tooths");
        this.Tooth1 = this.Tooths.getChild("Tooth1");
        this.Tooth2 = this.Tooths.getChild("Tooth2");
        this.Eyes = this.Head2.getChild("Eyes");
        this.Neck = root.getChild("Neck");
        this.MyNeck6 = this.Neck.getChild("MyNeck6");
        this.MyNeck7 = this.Neck.getChild("MyNeck7");
        this.MyNeck8 = this.Neck.getChild("MyNeck8");
        this.Neck9 = this.Neck.getChild("Neck9");
        this.Neck10 = this.Neck.getChild("Neck10");
        this.Tail13 = root.getChild("Tail13");
        this.Tail14 = root.getChild("Tail14");
        this.Tail15 = root.getChild("Tail15");
        this.Tail16 = root.getChild("Tail16");
        this.Tail17 = root.getChild("Tail17");
        this.Tail18 = root.getChild("Tail18");
        this.Tail19 = root.getChild("Tail19");
        this.Tail20 = root.getChild("Tail20");
        this.Tail21 = root.getChild("Tail21");
        this.Tail22 = root.getChild("Tail22");
        this.Tail23 = root.getChild("Tail23");
        this.Tail24 = root.getChild("Tail24");
        this.Body2 = root.getChild("Body2");
        this.Chest1 = this.Body2.getChild("Chest1");
        this.Chest2 = this.Body2.getChild("Chest2");
        this.Chest3 = this.Body2.getChild("Chest3");
        this.Chest4 = this.Body2.getChild("Chest4");
        this.Chest5 = this.Body2.getChild("Chest5");
        this.Chest6 = this.Body2.getChild("Chest6");
        this.Chest7 = this.Body2.getChild("Chest7");
        this.Chest8 = this.Body2.getChild("Chest8");
        this.Chest9 = this.Body2.getChild("Chest9");
        this.Chest10 = this.Body2.getChild("Chest10");
        this.Chest11 = this.Body2.getChild("Chest11");
        this.Shoulders = this.Body2.getChild("Shoulders");
        this.R_FullArm = root.getChild("R_FullArm");
        this.R_Arm = this.R_FullArm.getChild("R_Arm");
        this.R_FrontFoot = this.R_FullArm.getChild("R_FrontFoot");
        this.R_LowerArm = this.R_FullArm.getChild("R_LowerArm");
        this.L_FullArm = root.getChild("L_FullArm");
        this.L_FrontFoot = this.L_FullArm.getChild("L_FrontFoot");
        this.L_LowerArm = this.L_FullArm.getChild("L_LowerArm");
        this.L_Arm = this.L_FullArm.getChild("L_Arm");
        this.L_FullLeg = root.getChild("L_FullLeg");
        this.L_Leg = this.L_FullLeg.getChild("L_Leg");
        this.L_Leg_1 = this.L_Leg.getChild("L_Leg_1");
        this.L_Leg_2 = this.L_Leg.getChild("L_Leg_2");
        this.L_Leg_3 = this.L_Leg.getChild("L_Leg_3");
        this.L_Sheen = this.L_FullLeg.getChild("L_Sheen");
        this.L_Sheen_2 = this.L_Sheen.getChild("L_Sheen_2");
        this.L_Sheen_1 = this.L_Sheen.getChild("L_Sheen_1");
        this.L_Foot = this.L_FullLeg.getChild("L_Foot");
        this.Toes = this.L_Foot.getChild("Toes");
        this.L_MidFoot = this.L_Foot.getChild("L_MidFoot");
        this.R_FullLeg = root.getChild("R_FullLeg");
        this.R_Leg = this.R_FullLeg.getChild("R_Leg");
        this.R_Leg_1 = this.R_Leg.getChild("R_Leg_1");
        this.R_Leg_2 = this.R_Leg.getChild("R_Leg_2");
        this.R_Leg_3 = this.R_Leg.getChild("R_Leg_3");
        this.R_Sheen = this.R_FullLeg.getChild("R_Sheen");
        this.R_Sheen_2 = this.R_Sheen.getChild("R_Sheen_2");
        this.R_Sheen_1 = this.R_Sheen.getChild("R_Sheen_1");
        this.R_Foot = this.R_FullLeg.getChild("R_Foot");
        this.Toes2 = this.R_Foot.getChild("Toes2");
        this.L_Wing = root.getChild("L_Wing");
        this.L_Wing_Tip = root.getChild("L_Wing_Tip");
        this.R_Wing = root.getChild("R_Wing");
        this.R_Wing_Tip = root.getChild("R_Wing_Tip");
        this.tailParts = new ModelPart[]{
                this.Tail13, this.Tail14, this.Tail15, this.Tail16,
                this.Tail17, this.Tail18, this.Tail19, this.Tail20,
                this.Tail21, this.Tail22, this.Tail23, this.Tail24
        };
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData partData = modelData.getRoot();

        // --- Head2 ---
        ModelPartData Head2 = partData.addChild("Head2", ModelPartBuilder.create()
                .uv(0, 0).cuboid(-9.0702F, -11.9766F, -5.9298F, 15.0F, 10.0F, 15.0F)
                .uv(4, 1).cuboid(-7.6398F, -5.9766F, -17.5916F, 11.0F, 4.0F, 13.0F),
                ModelTransform.pivot(0.25F, 24.35F, -0.25F));

        ModelPartData Horns = Head2.addChild("Horns", ModelPartBuilder.create()
                .uv(8, 6).cuboid(5.9063F, -11.697F, 1.9766F, 2.0F, 3.0F, 6.0F)
                .uv(7, 5).mirrored().cuboid(1.9063F, -15.8595F, 1.9766F, 6.0F, 4.0F, 8.0F).mirrored(false)
                .uv(9, 6).mirrored().cuboid(5.8829F, -19.8127F, 4.3485F, 4.0F, 4.0F, 12.0F).mirrored(false)
                .uv(13, 10).mirrored().cuboid(3.7087F, -22.5682F, 12.8478F, 4.0F, 3.0F, 9.0F).mirrored(false)
                .uv(11, 8).cuboid(9.2548F, -19.8127F, 10.6736F, 3.0F, 4.0F, 6.0F)
                .uv(13, 9).cuboid(8.0806F, -23.3588F, 18.5799F, 2.0F, 3.0F, 6.0F)
                .uv(12, 9).cuboid(9.6502F, -24.9401F, 22.7307F, 3.0F, 3.0F, 5.0F)
                .uv(8, 6).cuboid(-12.0806F, -11.697F, 1.9766F, 2.0F, 3.0F, 6.0F)
                .uv(7, 5).cuboid(-12.1274F, -15.8595F, 1.9766F, 6.0F, 4.0F, 8.0F)
                .uv(13, 10).cuboid(-11.511F, -22.5682F, 12.8478F, 4.0F, 3.0F, 9.0F)
                .uv(9, 6).cuboid(-13.6853F, -19.8127F, 4.3485F, 4.0F, 4.0F, 12.0F)
                .uv(11, 8).cuboid(-16.6384F, -19.8127F, 10.6736F, 3.0F, 4.0F, 6.0F)
                .uv(13, 9).cuboid(-13.6619F, -23.3588F, 18.5799F, 2.0F, 3.0F, 6.0F)
                .uv(12, 9).cuboid(-17.0338F, -24.9401F, 22.7307F, 3.0F, 3.0F, 5.0F),
                ModelTransform.pivot(0.0F, 0.0F, 0.0F));

        ModelPartData Jaw2 = Head2.addChild("Jaw2", ModelPartBuilder.create()
                .uv(2, 0).cuboid(-5.6632F, -3.7906F, -7.9063F, 11.0F, 3.0F, 15.0F)
                .uv(4, 1).cuboid(-4.2445F, -3.7906F, -17.394F, 8.0F, 3.0F, 10.0F),
                ModelTransform.pivot(-1.9766F, 1.9766F, 1.9766F));

        ModelPartData Tooths = Head2.addChild("Tooths", ModelPartBuilder.create(),
                ModelTransform.pivot(-1.9766F, -2.7672F, 1.9766F));

        ModelPartData Tooth1 = Tooths.addChild("Tooth1", ModelPartBuilder.create()
                .uv(11, 6).cuboid(-1.6164F, -6.3602F, 1.3836F, 3.0F, 3.0F, 2.0F)
                .uv(13, 6).cuboid(0.1859F, -4.7789F, 1.7789F, 1.0F, 3.0F, 1.0F),
                ModelTransform.pivot(3.1625F, 6.918F, -20.5565F));

        ModelPartData Tooth2 = Tooths.addChild("Tooth2", ModelPartBuilder.create()
                .uv(11, 6).cuboid(-1.6164F, -6.3602F, 1.3836F, 3.0F, 3.0F, 2.0F)
                .uv(13, 6).cuboid(-0.8023F, -4.7789F, 1.7789F, 1.0F, 3.0F, 1.0F),
                ModelTransform.pivot(-3.1625F, 6.918F, -20.5565F));

        ModelPartData Eyes = Head2.addChild("Eyes", ModelPartBuilder.create()
                .uv(8, 4).cuboid(-4.9883F, -8.0F, 0.1977F, 4.0F, 8.0F, 4.0F)
                .uv(8, 4).cuboid(2.1274F, -8.0F, 0.1977F, 4.0F, 8.0F, 4.0F),
                ModelTransform.pivot(-2.7672F, -6.7204F, -9.8829F));

        // --- Neck ---
        ModelPartData NeckPart = partData.addChild("Neck", ModelPartBuilder.create(),
                ModelTransform.pivot(-1.7266F, 20.3968F, 13.7838F));

        NeckPart.addChild("MyNeck6", ModelPartBuilder.create()
                .uv(8, 5).cuboid(-2.2211F, -5.9532F, -2.9649F, 4.0F, 2.0F, 4.0F)
                .uv(3, 2).cuboid(-3.8375F, -4.0234F, -4.1508F, 7.0F, 6.0F, 6.0F)
                .uv(5, 3).cuboid(-2.6281F, -3.8141F, 1.7789F, 5.0F, 5.0F, 1.0F),
                ModelTransform.pivot(0.0F, 0.0F, 0.0F));

        NeckPart.addChild("MyNeck7", ModelPartBuilder.create()
                .uv(8, 5).cuboid(-2.2211F, -5.9532F, -2.9649F, 4.0F, 2.0F, 4.0F)
                .uv(3, 2).cuboid(-3.8375F, -4.0234F, -4.1508F, 7.0F, 6.0F, 6.0F)
                .uv(5, 3).cuboid(-2.6281F, -3.8141F, 1.7789F, 5.0F, 5.0F, 1.0F),
                ModelTransform.pivot(0.0F, 0.0F, 7.1157F));

        NeckPart.addChild("MyNeck8", ModelPartBuilder.create()
                .uv(8, 5).cuboid(-2.2211F, -5.9532F, -2.9649F, 4.0F, 2.0F, 4.0F)
                .uv(3, 2).cuboid(-3.8375F, -4.0234F, -4.1508F, 7.0F, 6.0F, 6.0F)
                .uv(5, 3).cuboid(-2.6281F, -3.8141F, 1.7789F, 5.0F, 5.0F, 1.0F),
                ModelTransform.pivot(0.0F, 0.0F, 14.2314F));

        NeckPart.addChild("Neck9", ModelPartBuilder.create()
                .uv(8, 5).cuboid(-2.2211F, -5.9532F, -2.9649F, 4.0F, 2.0F, 4.0F)
                .uv(3, 2).cuboid(-3.8375F, -4.0234F, -4.1508F, 7.0F, 6.0F, 6.0F)
                .uv(5, 3).cuboid(-2.6281F, -3.8141F, 1.7789F, 5.0F, 5.0F, 1.0F),
                ModelTransform.pivot(0.0F, 0.0F, 21.3471F));

        NeckPart.addChild("Neck10", ModelPartBuilder.create()
                .uv(8, 5).cuboid(-2.2211F, -5.9532F, -2.9649F, 4.0F, 2.0F, 4.0F)
                .uv(3, 2).cuboid(-3.8375F, -4.0234F, -4.1508F, 7.0F, 6.0F, 6.0F)
                .uv(5, 3).cuboid(-2.6281F, -3.8141F, 1.7789F, 5.0F, 5.0F, 1.0F),
                ModelTransform.pivot(0.0F, 0.0F, 28.2652F));

        // --- Tail segments ---
        partData.addChild("Tail13", ModelPartBuilder.create()
                .uv(9, 5).cuboid(-1.6164F, -5.9532F, -2.9649F, 3.0F, 2.0F, 4.0F)
                .uv(4, 2).cuboid(-4.2445F, -4.0234F, -4.1508F, 8.0F, 6.0F, 6.0F)
                .uv(6, 3).cuboid(-2.0234F, -3.8141F, 1.7789F, 4.0F, 5.0F, 1.0F),
                ModelTransform.pivot(-1.7266F, 20.3968F, 123.2866F));

        partData.addChild("Tail14", ModelPartBuilder.create()
                .uv(9, 5).cuboid(-1.6164F, -5.9532F, -2.9649F, 3.0F, 2.0F, 4.0F)
                .uv(4, 2).cuboid(-3.6398F, -4.0234F, -4.1508F, 7.0F, 6.0F, 6.0F)
                .uv(6, 3).cuboid(-2.0234F, -3.8141F, 1.7789F, 4.0F, 5.0F, 1.0F),
                ModelTransform.pivot(-1.7266F, 20.3968F, 130.4023F));

        partData.addChild("Tail15", ModelPartBuilder.create()
                .uv(9, 5).cuboid(-1.6164F, -5.9532F, -2.9649F, 3.0F, 2.0F, 4.0F)
                .uv(4, 2).cuboid(-3.8375F, -4.0234F, -4.1508F, 7.0F, 6.0F, 6.0F)
                .uv(6, 3).cuboid(-2.0234F, -3.8141F, 1.7789F, 4.0F, 5.0F, 1.0F),
                ModelTransform.pivot(-1.7266F, 20.3968F, 137.518F));

        partData.addChild("Tail16", ModelPartBuilder.create()
                .uv(9, 5).cuboid(-1.6164F, -5.9532F, -2.9649F, 3.0F, 2.0F, 4.0F)
                .uv(4, 2).cuboid(-3.8375F, -4.0234F, -4.1508F, 7.0F, 6.0F, 6.0F)
                .uv(6, 3).cuboid(-2.0234F, -3.8141F, 1.7789F, 4.0F, 5.0F, 1.0F),
                ModelTransform.pivot(-1.7266F, 20.3968F, 144.6337F));

        partData.addChild("Tail17", ModelPartBuilder.create()
                .uv(9, 5).cuboid(-1.6164F, -5.9532F, -2.9649F, 3.0F, 2.0F, 4.0F)
                .uv(4, 2).cuboid(-3.0351F, -4.0234F, -4.1508F, 6.0F, 6.0F, 6.0F)
                .uv(6, 3).cuboid(-2.0234F, -3.8141F, 1.7789F, 4.0F, 5.0F, 1.0F),
                ModelTransform.pivot(-1.7266F, 20.3968F, 151.5518F));

        partData.addChild("Tail18", ModelPartBuilder.create()
                .uv(9, 5).cuboid(-1.6164F, -5.9532F, -2.9649F, 3.0F, 2.0F, 4.0F)
                .uv(5, 2).cuboid(-3.2328F, -4.0234F, -4.1508F, 6.0F, 6.0F, 6.0F)
                .uv(6, 3).cuboid(-2.0234F, -3.8141F, 1.7789F, 4.0F, 5.0F, 1.0F),
                ModelTransform.pivot(-1.7266F, 20.3968F, 158.6675F));

        partData.addChild("Tail19", ModelPartBuilder.create()
                .uv(9, 5).cuboid(-1.6164F, -5.9532F, -2.9649F, 3.0F, 2.0F, 4.0F)
                .uv(5, 2).cuboid(-2.4304F, -4.0234F, -4.1508F, 5.0F, 6.0F, 6.0F)
                .uv(6, 3).cuboid(-2.0234F, -3.8141F, 1.7789F, 4.0F, 5.0F, 1.0F),
                ModelTransform.pivot(-1.7266F, 20.3968F, 165.7832F));

        partData.addChild("Tail20", ModelPartBuilder.create()
                .uv(9, 5).cuboid(-1.6164F, -5.9532F, -2.9649F, 3.0F, 2.0F, 4.0F)
                .uv(5, 2).cuboid(-2.8258F, -4.0234F, -4.1508F, 5.0F, 6.0F, 6.0F)
                .uv(7, 3).cuboid(-2.2211F, -3.8141F, 1.7789F, 4.0F, 5.0F, 1.0F),
                ModelTransform.pivot(-1.7266F, 20.3968F, 172.8989F));

        partData.addChild("Tail21", ModelPartBuilder.create()
                .uv(9, 5).cuboid(-1.6164F, -5.9532F, -2.9649F, 3.0F, 2.0F, 4.0F)
                .uv(5, 2).cuboid(-2.8258F, -4.0234F, -4.1508F, 5.0F, 6.0F, 6.0F)
                .uv(7, 3).cuboid(-1.4187F, -3.8141F, 1.7789F, 3.0F, 5.0F, 1.0F),
                ModelTransform.pivot(-1.7266F, 20.3968F, 180.0146F));

        partData.addChild("Tail22", ModelPartBuilder.create()
                .uv(9, 5).cuboid(-1.6164F, -5.9532F, -2.9649F, 3.0F, 2.0F, 4.0F)
                .uv(5, 2).cuboid(-2.0234F, -4.0234F, -4.1508F, 4.0F, 6.0F, 6.0F)
                .uv(8, 3).cuboid(-1.4187F, -3.8141F, 1.7789F, 3.0F, 5.0F, 1.0F),
                ModelTransform.pivot(-1.7266F, 20.3968F, 186.9327F));

        partData.addChild("Tail23", ModelPartBuilder.create()
                .uv(10, 5).cuboid(-1.0117F, -5.9532F, -2.9649F, 2.0F, 2.0F, 4.0F)
                .uv(5, 2).cuboid(-2.2211F, -4.0234F, -4.1508F, 4.0F, 6.0F, 6.0F)
                .uv(8, 3).cuboid(-1.6164F, -3.8141F, 1.7789F, 3.0F, 5.0F, 1.0F),
                ModelTransform.pivot(-1.7266F, 20.3968F, 193.8507F));

        partData.addChild("Tail24", ModelPartBuilder.create()
                .uv(10, 5).cuboid(-1.0117F, -5.9532F, -2.9649F, 2.0F, 2.0F, 4.0F)
                .uv(5, 2).cuboid(-1.4187F, -4.0234F, -4.1508F, 3.0F, 6.0F, 6.0F),
                ModelTransform.pivot(-1.7266F, 20.3968F, 200.7688F));

        // --- Body2 ---
        ModelPartData Body2Part = partData.addChild("Body2", ModelPartBuilder.create(),
                ModelTransform.pivot(-1.7266F, 20.3968F, 50.3506F));

        Body2Part.addChild("Chest1", ModelPartBuilder.create()
                .uv(8, 5).cuboid(-2.4304F, -5.9532F, -3.9532F, 5.0F, 2.0F, 4.0F)
                .uv(11, 7).cuboid(-2.8258F, -8.9298F, -2.9649F, 5.0F, 3.0F, 3.0F)
                .uv(3, 2).cuboid(-5.2562F, -4.0234F, -5.1391F, 10.0F, 6.0F, 6.0F)
                .uv(5, 3).cuboid(-4.2445F, 1.5344F, -3.7555F, 8.0F, 4.0F, 5.0F)
                .uv(5, 2).cuboid(-3.2328F, 16.1846F, -1.9766F, 6.0F, 2.0F, 34.0F)
                .uv(6, 2).cuboid(-2.0234F, 18.3705F, -1.9766F, 4.0F, 1.0F, 34.0F)
                .uv(10, 6).cuboid(-2.0234F, 16.394F, 31.2301F, 4.0F, 1.0F, 6.0F)
                .uv(11, 6).cuboid(-1.6164F, 17.5799F, 31.2301F, 3.0F, 1.0F, 6.0F)
                .uv(6, 3).cuboid(-3.2328F, 5.208F, -1.9766F, 6.0F, 11.0F, 3.0F)
                .uv(5, 3).cuboid(-2.6281F, -3.8141F, 0.7906F, 5.0F, 5.0F, 3.0F),
                ModelTransform.pivot(0.0F, 0.0F, 0.0F));

        Body2Part.addChild("Chest2", ModelPartBuilder.create()
                .uv(8, 5).cuboid(-2.4304F, -5.9532F, -3.9532F, 5.0F, 2.0F, 4.0F)
                .uv(11, 7).cuboid(-2.8258F, -8.9298F, -2.9649F, 5.0F, 3.0F, 3.0F)
                .uv(3, 2).cuboid(-5.2562F, -4.0234F, -5.1391F, 10.0F, 6.0F, 6.0F)
                .uv(4, 3).cuboid(4.2548F, -3.2094F, -3.9532F, 8.0F, 4.0F, 4.0F)
                .uv(4, 3).cuboid(3.1846F, 0.3485F, -3.9532F, 15.0F, 4.0F, 4.0F)
                .uv(6, 3).cuboid(-0.303F, 12.208F, -3.9532F, 9.0F, 4.0F, 4.0F)
                .uv(5, 3).cuboid(-2.6281F, -3.8141F, 0.7906F, 5.0F, 5.0F, 2.0F)
                .uv(4, 3).mirrored().cuboid(-17.7672F, 0.3485F, -3.9532F, 15.0F, 4.0F, 4.0F).mirrored(false)
                .uv(7, 3).mirrored().cuboid(-9.0F, 12.208F, -3.9532F, 9.0F, 4.0F, 4.0F).mirrored(false)
                .uv(4, 3).mirrored().cuboid(-12.7438F, -3.2094F, -3.9532F, 8.0F, 4.0F, 4.0F).mirrored(false),
                ModelTransform.pivot(0.0F, 0.0F, 7.9064F));

        Body2Part.addChild("Chest3", ModelPartBuilder.create()
                .uv(8, 5).cuboid(-2.4304F, -5.9532F, -3.9532F, 5.0F, 2.0F, 4.0F)
                .uv(11, 7).cuboid(-2.8258F, -8.9298F, -2.9649F, 5.0F, 3.0F, 3.0F)
                .uv(3, 2).cuboid(-5.2562F, -4.0234F, -5.1391F, 10.0F, 6.0F, 6.0F)
                .uv(4, 3).cuboid(4.2548F, -3.2094F, -3.9532F, 8.0F, 4.0F, 4.0F)
                .uv(4, 3).cuboid(3.1846F, 0.3485F, -3.9532F, 15.0F, 4.0F, 4.0F)
                .uv(6, 3).cuboid(-0.303F, 12.208F, -3.9532F, 9.0F, 4.0F, 4.0F)
                .uv(5, 3).cuboid(-2.6281F, -3.8141F, 0.7906F, 5.0F, 5.0F, 2.0F)
                .uv(4, 3).mirrored().cuboid(-17.7672F, 0.3485F, -3.9532F, 15.0F, 4.0F, 4.0F).mirrored(false)
                .uv(7, 3).mirrored().cuboid(-9.0F, 12.208F, -3.9532F, 9.0F, 4.0F, 4.0F).mirrored(false)
                .uv(4, 3).mirrored().cuboid(-12.7438F, -3.2094F, -3.9532F, 8.0F, 4.0F, 4.0F).mirrored(false),
                ModelTransform.pivot(0.0F, 0.0F, 15.8127F));

        Body2Part.addChild("Chest4", ModelPartBuilder.create()
                .uv(8, 5).cuboid(-2.4304F, -5.9532F, -3.9532F, 5.0F, 2.0F, 4.0F)
                .uv(11, 7).cuboid(-2.8258F, -8.9298F, -2.9649F, 5.0F, 3.0F, 3.0F)
                .uv(3, 2).cuboid(-5.2562F, -4.0234F, -5.1391F, 10.0F, 6.0F, 6.0F)
                .uv(4, 3).cuboid(4.2548F, -3.2094F, -3.9532F, 8.0F, 4.0F, 4.0F)
                .uv(4, 3).cuboid(3.1846F, 0.3485F, -3.9532F, 15.0F, 4.0F, 4.0F)
                .uv(6, 3).cuboid(-0.303F, 12.208F, -3.9532F, 9.0F, 4.0F, 4.0F)
                .uv(5, 3).cuboid(-2.6281F, -3.8141F, 0.7906F, 5.0F, 5.0F, 2.0F)
                .uv(4, 3).mirrored().cuboid(-17.7672F, 0.3485F, -3.9532F, 15.0F, 4.0F, 4.0F).mirrored(false)
                .uv(7, 3).mirrored().cuboid(-9.0F, 12.208F, -3.9532F, 9.0F, 4.0F, 4.0F).mirrored(false)
                .uv(4, 3).mirrored().cuboid(-12.7438F, -3.2094F, -3.9532F, 8.0F, 4.0F, 4.0F).mirrored(false),
                ModelTransform.pivot(0.0F, 0.0F, 23.9167F));

        Body2Part.addChild("Chest5", ModelPartBuilder.create()
                .uv(8, 5).cuboid(-2.4304F, -5.9532F, -3.9532F, 5.0F, 2.0F, 4.0F)
                .uv(11, 7).cuboid(-2.8258F, -8.9298F, -2.9649F, 5.0F, 3.0F, 3.0F)
                .uv(3, 2).cuboid(-5.2562F, -4.0234F, -5.1391F, 10.0F, 6.0F, 6.0F)
                .uv(4, 3).cuboid(4.2548F, -3.2094F, -3.9532F, 8.0F, 4.0F, 4.0F)
                .uv(4, 3).cuboid(3.1846F, 0.3485F, -3.9532F, 15.0F, 4.0F, 4.0F)
                .uv(6, 3).cuboid(-0.303F, 12.208F, -3.9532F, 9.0F, 4.0F, 4.0F)
                .uv(5, 3).cuboid(-2.6281F, -3.8141F, 0.7906F, 5.0F, 5.0F, 1.0F)
                .uv(4, 3).mirrored().cuboid(-17.7672F, 0.3485F, -3.9532F, 15.0F, 4.0F, 4.0F).mirrored(false)
                .uv(7, 3).mirrored().cuboid(-9.0F, 12.208F, -3.9532F, 9.0F, 4.0F, 4.0F).mirrored(false)
                .uv(4, 3).mirrored().cuboid(-12.7438F, -3.2094F, -3.9532F, 8.0F, 4.0F, 4.0F).mirrored(false),
                ModelTransform.pivot(0.0F, 0.0F, 31.6254F));

        Body2Part.addChild("Chest6", ModelPartBuilder.create()
                .uv(8, 5).cuboid(-2.2211F, -5.9532F, -2.9649F, 4.0F, 2.0F, 4.0F)
                .uv(11, 7).cuboid(-1.6164F, -8.9298F, -1.9766F, 3.0F, 3.0F, 3.0F)
                .uv(3, 2).cuboid(-5.2562F, -4.0234F, -4.1508F, 10.0F, 6.0F, 6.0F)
                .uv(5, 3).cuboid(-2.6281F, -3.8141F, 1.7789F, 5.0F, 5.0F, 1.0F),
                ModelTransform.pivot(0.0F, 0.0F, 37.7528F));

        Body2Part.addChild("Chest7", ModelPartBuilder.create()
                .uv(8, 5).cuboid(-2.2211F, -5.9532F, -2.9649F, 4.0F, 2.0F, 4.0F)
                .uv(3, 2).cuboid(-3.8375F, -4.0234F, -4.1508F, 7.0F, 6.0F, 6.0F)
                .uv(5, 3).cuboid(-2.6281F, -3.8141F, 1.7789F, 5.0F, 5.0F, 1.0F),
                ModelTransform.pivot(0.0F, 0.0F, 44.8685F));

        Body2Part.addChild("Chest8", ModelPartBuilder.create()
                .uv(8, 5).cuboid(-2.2211F, -5.9532F, -2.9649F, 4.0F, 2.0F, 4.0F)
                .uv(3, 2).cuboid(-3.8375F, -4.0234F, -4.1508F, 7.0F, 6.0F, 6.0F)
                .uv(5, 3).cuboid(-2.6281F, -3.8141F, 1.7789F, 5.0F, 5.0F, 1.0F),
                ModelTransform.pivot(0.0F, 0.0F, 51.9842F));

        Body2Part.addChild("Chest9", ModelPartBuilder.create()
                .uv(8, 5).cuboid(-2.2211F, -5.9532F, -2.9649F, 4.0F, 2.0F, 4.0F)
                .uv(3, 2).cuboid(-3.8375F, -4.0234F, -4.1508F, 7.0F, 6.0F, 6.0F)
                .uv(5, 3).cuboid(-2.6281F, -3.8141F, 1.7789F, 5.0F, 5.0F, 1.0F),
                ModelTransform.pivot(0.0F, 0.0F, 51.9842F));

        Body2Part.addChild("Chest10", ModelPartBuilder.create()
                .uv(8, 5).cuboid(-2.2211F, -5.9532F, -2.9649F, 4.0F, 2.0F, 4.0F)
                .uv(3, 2).cuboid(-3.8375F, -4.0234F, -4.1508F, 7.0F, 6.0F, 6.0F)
                .uv(5, 3).cuboid(-2.6281F, -3.8141F, 1.7789F, 5.0F, 5.0F, 1.0F),
                ModelTransform.pivot(0.0F, 0.0F, 58.9023F));

        Body2Part.addChild("Chest11", ModelPartBuilder.create()
                .uv(3, 2).cuboid(-12.1405F, -6.0F, -3.9532F, 24.0F, 6.0F, 6.0F)
                .uv(5, 3).cuboid(-2.6281F, -5.7906F, 1.9766F, 5.0F, 5.0F, 1.0F)
                .uv(5, 3).cuboid(-4.0468F, -0.6515F, -3.9532F, 8.0F, 5.0F, 6.0F),
                ModelTransform.pivot(0.0F, 1.9766F, 65.8203F));

        Body2Part.addChild("Shoulders", ModelPartBuilder.create()
                .uv(2, 2).mirrored().cuboid(-3.303F, -5.9532F, -3.1625F, 12.0F, 2.0F, 7.0F).mirrored(false)
                .uv(2, 2).mirrored().cuboid(-0.303F, -4.1859F, 3.1625F, 9.0F, 3.0F, 7.0F).mirrored(false)
                .uv(2, 2).mirrored().cuboid(-8.303F, -4.1859F, -3.1625F, 17.0F, 3.0F, 7.0F).mirrored(false)
                .uv(2, 2).cuboid(21.7411F, -4.1859F, -3.1625F, 17.0F, 3.0F, 7.0F)
                .uv(2, 2).cuboid(21.0441F, -4.1859F, 3.1625F, 9.0F, 3.0F, 7.0F)
                .uv(2, 2).cuboid(20.416F, -5.9532F, -3.1625F, 12.0F, 2.0F, 7.0F),
                ModelTransform.pivot(-15.0221F, -1.7789F, 4.7438F));

        // --- R_FullArm ---
        ModelPartData R_FullArmPart = partData.addChild("R_FullArm", ModelPartBuilder.create(),
                ModelTransform.pivot(-18.3299F, 29.2915F, 55.885F));

        R_FullArmPart.addChild("R_Arm", ModelPartBuilder.create()
                .uv(12, 6).mirrored().cuboid(-1.6164F, -8.3616F, -1.7789F, 3.0F, 22.0F, 4.0F).mirrored(false)
                .uv(8, 5).mirrored().cuboid(-3.8375F, -9.9063F, -2.5696F, 7.0F, 2.0F, 5.0F).mirrored(false)
                .uv(9, 5).mirrored().cuboid(-2.8257F, 13.615F, -2.5696F, 5.0F, 2.0F, 5.0F).mirrored(false)
                .uv(10, 5).mirrored().cuboid(-1.6164F, 15.394F, -1.9766F, 3.0F, 2.0F, 4.0F).mirrored(false)
                .uv(10, 5).mirrored().cuboid(-1.6164F, -11.0923F, -1.9766F, 3.0F, 2.0F, 4.0F).mirrored(false),
                ModelTransform.pivot(0.0F, 0.0F, 0.0F));

        R_FullArmPart.addChild("R_FrontFoot", ModelPartBuilder.create()
                .uv(7, 4).mirrored().cuboid(-16.511F, 69.9477F, 100.4106F, 9.0F, 2.0F, 10.0F).mirrored(false)
                .uv(12, 7).mirrored().cuboid(-15.0923F, 67.3899F, 104.7591F, 6.0F, 1.0F, 5.0F).mirrored(false)
                .uv(16, 7).mirrored().cuboid(-16.6267F, 70.1571F, 93.6902F, 2.0F, 1.0F, 5.0F).mirrored(false)
                .uv(16, 8).mirrored().cuboid(-16.4291F, 69.3665F, 95.2715F, 2.0F, 1.0F, 4.0F).mirrored(false)
                .uv(8, 5).mirrored().cuboid(-16.511F, 67.9711F, 101.9918F, 9.0F, 2.0F, 8.0F).mirrored(false)
                .uv(15, 8).mirrored().cuboid(-17.2314F, 68.5758F, 96.8527F, 3.0F, 1.0F, 3.0F).mirrored(false)
                .uv(16, 7).mirrored().cuboid(-13.0689F, 70.1571F, 93.6902F, 2.0F, 1.0F, 5.0F).mirrored(false)
                .uv(16, 8).mirrored().cuboid(-12.8712F, 69.3665F, 95.2715F, 2.0F, 1.0F, 4.0F).mirrored(false)
                .uv(15, 8).mirrored().cuboid(-13.6736F, 68.5758F, 96.8527F, 3.0F, 1.0F, 3.0F).mirrored(false)
                .uv(15, 6).mirrored().cuboid(-13.2665F, 70.9477F, 92.1089F, 2.0F, 1.0F, 6.0F).mirrored(false)
                .uv(15, 6).mirrored().cuboid(-16.8244F, 70.9477F, 92.1089F, 2.0F, 1.0F, 6.0F).mirrored(false)
                .uv(15, 6).mirrored().cuboid(-9.9063F, 70.9477F, 92.1089F, 2.0F, 1.0F, 6.0F).mirrored(false)
                .uv(16, 7).mirrored().cuboid(-9.7087F, 70.1571F, 93.6902F, 2.0F, 1.0F, 5.0F).mirrored(false)
                .uv(16, 8).mirrored().cuboid(-9.511F, 69.3665F, 95.2715F, 2.0F, 1.0F, 4.0F).mirrored(false)
                .uv(15, 8).mirrored().cuboid(-10.3134F, 68.5758F, 96.8527F, 3.0F, 1.0F, 3.0F).mirrored(false),
                ModelTransform.pivot(12.4525F, -23.5214F, -108.7122F));

        R_FullArmPart.addChild("R_LowerArm", ModelPartBuilder.create()
                .uv(14, 8).mirrored().cuboid(-2.0117F, -7.5227F, -0.9883F, 3.0F, 1.0F, 2.0F).mirrored(false)
                .uv(13, 7).mirrored().cuboid(-4.7789F, -6.3615F, -1.3836F, 3.0F, 20.0F, 3.0F).mirrored(false)
                .uv(13, 7).mirrored().cuboid(-3.7789F, -8.7087F, -1.3836F, 2.0F, 1.0F, 3.0F).mirrored(false)
                .uv(14, 8).mirrored().cuboid(-4.7789F, 13.2197F, -1.3836F, 3.0F, 2.0F, 3.0F).mirrored(false)
                .uv(13, 7).mirrored().cuboid(-4.7789F, -7.5227F, -1.3836F, 3.0F, 1.0F, 3.0F).mirrored(false)
                .uv(13, 7).mirrored().cuboid(-1.0117F, -6.3615F, -0.9883F, 2.0F, 20.0F, 2.0F).mirrored(false)
                .uv(13, 7).mirrored().cuboid(-1.0117F, -8.7087F, -0.9883F, 2.0F, 1.0F, 2.0F).mirrored(false)
                .uv(14, 8).mirrored().cuboid(-2.0117F, 13.2197F, -0.9883F, 3.0F, 2.0F, 2.0F).mirrored(false),
                ModelTransform.pivot(2.1743F, 26.8816F, 0.0F));

        // --- L_FullArm ---
        ModelPartData L_FullArmPart = partData.addChild("L_FullArm", ModelPartBuilder.create(),
                ModelTransform.pivot(14.8767F, 29.2915F, 55.885F));

        L_FullArmPart.addChild("L_FrontFoot", ModelPartBuilder.create()
                .uv(7, 4).cuboid(7.208F, 69.9477F, 100.4106F, 9.0F, 2.0F, 10.0F)
                .uv(12, 7).cuboid(8.6267F, 67.3899F, 104.7591F, 6.0F, 1.0F, 5.0F)
                .uv(16, 7).cuboid(14.6033F, 70.1571F, 93.6902F, 2.0F, 1.0F, 5.0F)
                .uv(16, 8).cuboid(14.801F, 69.3665F, 95.2715F, 2.0F, 1.0F, 4.0F)
                .uv(8, 5).cuboid(7.208F, 67.9711F, 101.9918F, 9.0F, 2.0F, 8.0F)
                .uv(15, 8).cuboid(13.9986F, 68.5758F, 96.8527F, 3.0F, 1.0F, 3.0F)
                .uv(16, 7).cuboid(11.0455F, 70.1571F, 93.6902F, 2.0F, 1.0F, 5.0F)
                .uv(16, 8).cuboid(11.2431F, 69.3665F, 95.2715F, 2.0F, 1.0F, 4.0F)
                .uv(15, 8).cuboid(10.4408F, 68.5758F, 96.8527F, 3.0F, 1.0F, 3.0F)
                .uv(15, 6).cuboid(10.8478F, 70.9477F, 92.1089F, 2.0F, 1.0F, 6.0F)
                .uv(15, 6).cuboid(14.4057F, 70.9477F, 92.1089F, 2.0F, 1.0F, 6.0F)
                .uv(15, 6).cuboid(7.4876F, 70.9477F, 92.1089F, 2.0F, 1.0F, 6.0F)
                .uv(16, 7).cuboid(7.6853F, 70.1571F, 93.6902F, 2.0F, 1.0F, 5.0F)
                .uv(16, 8).cuboid(7.8829F, 69.3665F, 95.2715F, 2.0F, 1.0F, 4.0F)
                .uv(15, 8).cuboid(7.0806F, 68.5758F, 96.8527F, 3.0F, 1.0F, 3.0F),
                ModelTransform.pivot(-12.4525F, -23.5214F, -108.7122F));

        L_FullArmPart.addChild("L_LowerArm", ModelPartBuilder.create()
                .uv(14, 8).cuboid(-1.4187F, -7.5227F, -0.9883F, 3.0F, 1.0F, 2.0F)
                .uv(13, 7).cuboid(1.5462F, -6.3615F, -1.3836F, 3.0F, 20.0F, 3.0F)
                .uv(13, 7).cuboid(1.7555F, -8.7087F, -1.3836F, 2.0F, 1.0F, 3.0F)
                .uv(14, 8).cuboid(1.9415F, 13.2197F, -1.3836F, 3.0F, 2.0F, 3.0F)
                .uv(13, 7).cuboid(1.5462F, -7.5227F, -1.3836F, 3.0F, 1.0F, 3.0F)
                .uv(13, 7).cuboid(-1.0117F, -6.3615F, -0.9883F, 2.0F, 20.0F, 2.0F)
                .uv(13, 7).cuboid(-1.0117F, -8.7087F, -0.9883F, 2.0F, 1.0F, 2.0F)
                .uv(14, 8).cuboid(-1.4187F, 13.2197F, -0.9883F, 3.0F, 2.0F, 2.0F),
                ModelTransform.pivot(-2.1743F, 26.8816F, 0.0F));

        L_FullArmPart.addChild("L_Arm", ModelPartBuilder.create()
                .uv(12, 6).cuboid(-1.6164F, -8.3616F, -1.7789F, 3.0F, 22.0F, 4.0F)
                .uv(8, 5).cuboid(-3.8375F, -9.9063F, -2.5696F, 7.0F, 2.0F, 5.0F)
                .uv(9, 5).cuboid(-2.8258F, 13.615F, -2.5696F, 5.0F, 2.0F, 5.0F)
                .uv(10, 5).cuboid(-1.6164F, 15.394F, -1.9766F, 3.0F, 2.0F, 4.0F)
                .uv(10, 5).cuboid(-1.6164F, -11.0923F, -1.9766F, 3.0F, 2.0F, 4.0F),
                ModelTransform.pivot(0.0F, 0.0F, 0.0F));

        // --- L_FullLeg ---
        ModelPartData L_FullLegPart = partData.addChild("L_FullLeg", ModelPartBuilder.create(),
                ModelTransform.pivot(6.1798F, 43.8017F, 95.931F));

        ModelPartData L_LegPart = L_FullLegPart.addChild("L_Leg", ModelPartBuilder.create(),
                ModelTransform.pivot(0.0F, 0.0F, 0.0F));

        L_LegPart.addChild("L_Leg_1", ModelPartBuilder.create()
                .uv(12, 8).cuboid(-2.2211F, -19.4868F, 23.7978F, 4.0F, 3.0F, 2.0F)
                .uv(8, 5).cuboid(-4.8492F, -21.1032F, 19.4493F, 9.0F, 6.0F, 5.0F)
                .uv(13, 8).cuboid(-2.2211F, -1.4187F, 2.5202F, 4.0F, 3.0F, 2.0F)
                .uv(8, 5).cuboid(-4.8492F, -3.0351F, -1.8283F, 9.0F, 6.0F, 5.0F)
                .uv(8, 3).cuboid(-2.8258F, -20.8938F, -2.6885F, 5.0F, 5.0F, 22.0F),
                ModelTransform.pivot(0.0F, 0.0F, 0.0F));

        L_LegPart.addChild("L_Leg_2", ModelPartBuilder.create()
                .uv(15, 9).cuboid(-1.6164F, -2.2562F, 11.113F, 3.0F, 3.0F, 1.0F)
                .uv(12, 6).cuboid(-3.2328F, -3.0702F, 8.1481F, 6.0F, 5.0F, 3.0F)
                .uv(16, 10).cuboid(-2.2211F, 35.2507F, -9.5178F, 4.0F, 3.0F, 1.0F)
                .uv(11, 6).cuboid(-2.4304F, 34.239F, -12.4827F, 5.0F, 5.0F, 3.0F)
                .uv(8, 2).cuboid(-1.6164F, -2.2562F, -25.2562F, 3.0F, 3.0F, 34.0F),
                ModelTransform.of(2.7672F, 2.074F, 12.7056F, -2.8711F, 0.0F, 0.0F));

        L_LegPart.addChild("L_Leg_3", ModelPartBuilder.create()
                .uv(16, 9).cuboid(-1.2094F, -1.8491F, 11.113F, 2.0F, 2.0F, 1.0F)
                .uv(14, 6).cuboid(-1.4187F, -2.0585F, 8.1481F, 3.0F, 3.0F, 3.0F)
                .uv(13, 6).cuboid(-2.1945F, 35.0393F, -7.3143F, 4.0F, 3.0F, 3.0F)
                .uv(14, 7).cuboid(1.9914F, 35.0393F, -5.7331F, 1.0F, 3.0F, 1.0F)
                .uv(10, 3).cuboid(-1.0117F, -1.6515F, -30.593F, 2.0F, 2.0F, 38.0F),
                ModelTransform.of(-2.5707F, 2.0924F, 12.6391F, -2.8709F, 0.0336F, 0.0093F));

        ModelPartData L_SheenPart = L_FullLegPart.addChild("L_Sheen", ModelPartBuilder.create(),
                ModelTransform.pivot(2.866F, 36.881F, 42.5754F));

        L_SheenPart.addChild("L_Sheen_2", ModelPartBuilder.create()
                .uv(8, 4).cuboid(1.459F, -17.8843F, -9.8829F, 2.0F, 25.0F, 2.0F)
                .uv(8, 4).cuboid(2.2497F, 7.0689F, -9.8829F, 2.0F, 4.0F, 2.0F)
                .uv(8, 4).cuboid(2.2497F, -21.394F, -9.8829F, 2.0F, 4.0F, 2.0F)
                .uv(8, 4).cuboid(2.2497F, 7.0689F, -9.8829F, 2.0F, 4.0F, 2.0F)
                .uv(8, 4).cuboid(1.459F, -17.8843F, -9.8829F, 2.0F, 25.0F, 2.0F)
                .uv(8, 4).cuboid(2.2497F, -21.394F, -9.8829F, 2.0F, 4.0F, 2.0F),
                ModelTransform.pivot(0.0F, 0.0F, 0.0F));

        L_SheenPart.addChild("L_Sheen_1", ModelPartBuilder.create()
                .uv(6, 3).cuboid(-2.0234F, -10.023F, -4.1408F, 4.0F, 15.0F, 5.0F)
                .uv(8, 4).cuboid(-1.6164F, 5.1396F, -3.1525F, 3.0F, 3.0F, 9.0F)
                .uv(9, 5).cuboid(-1.6164F, 8.3021F, 2.9749F, 3.0F, 3.0F, 2.0F)
                .uv(8, 5).cuboid(-2.0234F, -18.8357F, -0.9783F, 4.0F, 8.0F, 2.0F),
                ModelTransform.pivot(1.0871F, -27.5101F, 1.7689F));

        ModelPartData L_FootPart = L_FullLegPart.addChild("L_Foot", ModelPartBuilder.create(),
                ModelTransform.pivot(-7.9063F, -22.2189F, -94.2044F));

        L_FootPart.addChild("Toes", ModelPartBuilder.create()
                .uv(13, 5).cuboid(15.5916F, 70.9477F, 87.3651F, 2.0F, 1.0F, 9.0F)
                .uv(14, 6).cuboid(15.9869F, 70.1571F, 88.9464F, 2.0F, 1.0F, 8.0F)
                .uv(14, 7).cuboid(15.1846F, 69.3665F, 90.5276F, 3.0F, 1.0F, 7.0F)
                .uv(14, 8).cuboid(15.3822F, 67.7852F, 93.6902F, 3.0F, 1.0F, 5.0F)
                .uv(13, 7).cuboid(15.3822F, 68.5758F, 92.1089F, 3.0F, 1.0F, 7.0F)
                .uv(13, 5).cuboid(11.0455F, 70.9477F, 87.3651F, 2.0F, 1.0F, 9.0F)
                .uv(14, 6).cuboid(11.4408F, 70.1571F, 88.9464F, 2.0F, 1.0F, 8.0F)
                .uv(14, 7).cuboid(10.6385F, 69.3665F, 90.5276F, 3.0F, 1.0F, 7.0F)
                .uv(14, 8).cuboid(10.8361F, 67.7852F, 93.6902F, 3.0F, 1.0F, 5.0F)
                .uv(13, 7).cuboid(10.8361F, 68.5758F, 92.1089F, 3.0F, 1.0F, 7.0F)
                .uv(13, 5).cuboid(6.4993F, 70.9477F, 87.3651F, 2.0F, 1.0F, 9.0F)
                .uv(14, 6).cuboid(6.8946F, 70.1571F, 88.9464F, 2.0F, 1.0F, 8.0F)
                .uv(14, 7).cuboid(6.0923F, 69.3665F, 90.5276F, 3.0F, 1.0F, 7.0F)
                .uv(14, 8).cuboid(6.29F, 67.7852F, 93.6902F, 3.0F, 1.0F, 5.0F)
                .uv(13, 7).cuboid(6.29F, 68.5758F, 92.1089F, 3.0F, 1.0F, 7.0F),
                ModelTransform.pivot(0.0F, 0.0F, 0.0F));

        L_FootPart.addChild("L_MidFoot", ModelPartBuilder.create()
                .uv(5, 3).cuboid(6.9986F, 69.9477F, 98.8293F, 10.0F, 2.0F, 12.0F)
                .uv(5, 2).cuboid(8.4174F, 67.9477F, 111.2818F, 7.0F, 4.0F, 8.0F)
                .uv(9, 6).cuboid(6.9986F, 67.3899F, 103.1778F, 10.0F, 1.0F, 8.0F)
                .uv(6, 4).cuboid(6.9986F, 67.9711F, 100.4106F, 10.0F, 2.0F, 11.0F),
                ModelTransform.pivot(0.0F, 0.0F, 0.0F));

        // --- R_FullLeg ---
        ModelPartData R_FullLegPart = partData.addChild("R_FullLeg", ModelPartBuilder.create(),
                ModelTransform.pivot(-9.6329F, 43.8017F, 95.931F));

        ModelPartData R_LegPart = R_FullLegPart.addChild("R_Leg", ModelPartBuilder.create(),
                ModelTransform.pivot(0.0F, 0.0F, 0.0F));

        R_LegPart.addChild("R_Leg_1", ModelPartBuilder.create()
                .uv(13, 8).mirrored().cuboid(-2.2211F, -1.4187F, 2.5202F, 4.0F, 3.0F, 2.0F).mirrored(false)
                .uv(8, 3).mirrored().cuboid(-2.8258F, -20.8938F, -2.6885F, 5.0F, 5.0F, 22.0F).mirrored(false)
                .uv(8, 5).mirrored().cuboid(-4.8492F, -3.0351F, -1.8283F, 9.0F, 6.0F, 5.0F).mirrored(false)
                .uv(8, 5).mirrored().cuboid(-4.8492F, -21.1032F, 19.4493F, 9.0F, 6.0F, 5.0F).mirrored(false)
                .uv(12, 8).mirrored().cuboid(-2.2211F, -19.4868F, 23.7978F, 4.0F, 3.0F, 2.0F).mirrored(false),
                ModelTransform.pivot(0.0F, 0.0F, 0.0F));

        R_LegPart.addChild("R_Leg_2", ModelPartBuilder.create()
                .uv(8, 2).mirrored().cuboid(-1.6164F, -2.2562F, -25.2562F, 3.0F, 3.0F, 34.0F).mirrored(false)
                .uv(15, 9).mirrored().cuboid(-1.6164F, -2.2562F, 11.113F, 3.0F, 3.0F, 1.0F).mirrored(false)
                .uv(12, 6).mirrored().cuboid(-3.2328F, -3.0702F, 8.1481F, 6.0F, 5.0F, 3.0F).mirrored(false)
                .uv(16, 10).mirrored().cuboid(-2.2211F, 35.2507F, -9.5178F, 4.0F, 3.0F, 1.0F).mirrored(false)
                .uv(11, 6).mirrored().cuboid(-2.4304F, 34.239F, -12.4827F, 5.0F, 5.0F, 3.0F).mirrored(false),
                ModelTransform.of(-2.7672F, 2.074F, 12.7056F, -2.8711F, 0.0F, 0.0F));

        R_LegPart.addChild("R_Leg_3", ModelPartBuilder.create()
                .uv(16, 9).cuboid(-1.2094F, -1.8491F, 11.113F, 2.0F, 2.0F, 1.0F)
                .uv(14, 6).cuboid(-1.4187F, -2.0585F, 8.1481F, 3.0F, 3.0F, 3.0F)
                .uv(15, 7).cuboid(-2.8055F, 35.0393F, -5.7331F, 1.0F, 3.0F, 1.0F)
                .uv(10, 3).cuboid(-1.0117F, -1.6515F, -30.593F, 2.0F, 2.0F, 38.0F)
                .uv(13, 6).cuboid(-2.2476F, 35.0393F, -7.3143F, 4.0F, 3.0F, 3.0F),
                ModelTransform.of(2.5708F, 2.0924F, 12.6391F, -2.8709F, -0.0336F, -0.0093F));

        ModelPartData R_SheenPart = R_FullLegPart.addChild("R_Sheen", ModelPartBuilder.create(),
                ModelTransform.pivot(-2.866F, 36.881F, 42.5754F));

        R_SheenPart.addChild("R_Sheen_2", ModelPartBuilder.create()
                .uv(8, 4).mirrored().cuboid(-3.8778F, -17.8843F, -9.8829F, 2.0F, 25.0F, 2.0F).mirrored(false)
                .uv(8, 4).mirrored().cuboid(-3.8778F, 7.0689F, -9.8829F, 2.0F, 4.0F, 2.0F).mirrored(false)
                .uv(8, 4).mirrored().cuboid(-3.8778F, -21.394F, -9.8829F, 2.0F, 4.0F, 2.0F).mirrored(false)
                .uv(8, 4).mirrored().cuboid(-3.8778F, 7.0689F, -9.8829F, 2.0F, 4.0F, 2.0F).mirrored(false)
                .uv(8, 4).mirrored().cuboid(-3.8778F, -17.8843F, -9.8829F, 2.0F, 25.0F, 2.0F).mirrored(false)
                .uv(8, 4).mirrored().cuboid(-3.8778F, -21.394F, -9.8829F, 2.0F, 4.0F, 2.0F).mirrored(false),
                ModelTransform.pivot(0.0F, 0.0F, 0.0F));

        R_SheenPart.addChild("R_Sheen_1", ModelPartBuilder.create()
                .uv(6, 3).mirrored().cuboid(-2.0234F, -10.023F, -4.1408F, 4.0F, 15.0F, 5.0F).mirrored(false)
                .uv(8, 4).mirrored().cuboid(-1.6164F, 5.1396F, -3.1525F, 3.0F, 3.0F, 9.0F).mirrored(false)
                .uv(9, 5).mirrored().cuboid(-1.6164F, 8.3021F, 2.9749F, 3.0F, 3.0F, 2.0F).mirrored(false)
                .uv(8, 5).mirrored().cuboid(-2.0234F, -18.8357F, -0.9783F, 4.0F, 8.0F, 2.0F).mirrored(false),
                ModelTransform.pivot(-1.0871F, -27.5101F, 1.7689F));

        ModelPartData R_FootPart = R_FullLegPart.addChild("R_Foot", ModelPartBuilder.create(),
                ModelTransform.pivot(7.9063F, -22.2189F, -94.2044F));

        R_FootPart.addChild("Toes2", ModelPartBuilder.create()
                .uv(13, 5).mirrored().cuboid(-18.0103F, 70.9477F, 87.3651F, 2.0F, 1.0F, 9.0F).mirrored(false)
                .uv(14, 6).mirrored().cuboid(-17.615F, 70.1571F, 88.9464F, 2.0F, 1.0F, 8.0F).mirrored(false)
                .uv(14, 7).mirrored().cuboid(-18.4174F, 69.3665F, 90.5276F, 3.0F, 1.0F, 7.0F).mirrored(false)
                .uv(14, 8).mirrored().cuboid(-18.2197F, 67.7852F, 93.6902F, 3.0F, 1.0F, 5.0F).mirrored(false)
                .uv(13, 7).mirrored().cuboid(-18.2197F, 68.5758F, 92.1089F, 3.0F, 1.0F, 7.0F).mirrored(false)
                .uv(13, 5).mirrored().cuboid(-13.4642F, 70.9477F, 87.3651F, 2.0F, 1.0F, 9.0F).mirrored(false)
                .uv(14, 6).mirrored().cuboid(-13.0689F, 70.1571F, 88.9464F, 2.0F, 1.0F, 8.0F).mirrored(false)
                .uv(14, 7).mirrored().cuboid(-13.8712F, 69.3665F, 90.5276F, 3.0F, 1.0F, 7.0F).mirrored(false)
                .uv(14, 8).mirrored().cuboid(-13.6736F, 67.7852F, 93.6902F, 3.0F, 1.0F, 5.0F).mirrored(false)
                .uv(13, 7).mirrored().cuboid(-13.6736F, 68.5758F, 92.1089F, 3.0F, 1.0F, 7.0F).mirrored(false)
                .uv(13, 5).mirrored().cuboid(-8.9181F, 70.9477F, 87.3651F, 2.0F, 1.0F, 9.0F).mirrored(false)
                .uv(14, 6).mirrored().cuboid(-8.5227F, 70.1571F, 88.9464F, 2.0F, 1.0F, 8.0F).mirrored(false)
                .uv(14, 7).mirrored().cuboid(-9.3251F, 69.3665F, 90.5276F, 3.0F, 1.0F, 7.0F).mirrored(false)
                .uv(14, 8).mirrored().cuboid(-9.1274F, 67.7852F, 93.6902F, 3.0F, 1.0F, 5.0F).mirrored(false)
                .uv(13, 7).mirrored().cuboid(-9.1274F, 68.5758F, 92.1089F, 3.0F, 1.0F, 7.0F).mirrored(false)
                .uv(5, 3).mirrored().cuboid(-17.511F, 69.9477F, 98.8293F, 10.0F, 2.0F, 12.0F).mirrored(false)
                .uv(5, 2).mirrored().cuboid(-16.0923F, 67.9477F, 111.2818F, 7.0F, 4.0F, 8.0F).mirrored(false)
                .uv(9, 6).mirrored().cuboid(-17.511F, 67.3899F, 103.1778F, 10.0F, 1.0F, 8.0F).mirrored(false)
                .uv(6, 4).mirrored().cuboid(-17.511F, 67.9711F, 100.4106F, 10.0F, 2.0F, 11.0F).mirrored(false),
                ModelTransform.pivot(0.0F, 0.0F, 0.0F));

        // --- L_Wing ---
        ModelPartData L_WingPart = partData.addChild("L_Wing", ModelPartBuilder.create()
                .uv(4, 3).mirrored().cuboid(0.1391F, -9.7438F, -3.1625F, 5.0F, 5.0F, 5.0F).mirrored(false)
                .uv(4, 3).mirrored().cuboid(51.5304F, -9.7438F, -3.1625F, 5.0F, 5.0F, 5.0F).mirrored(false)
                .uv(5, 4).mirrored().cuboid(5.3444F, -8.5344F, -1.9766F, 50.0F, 3.0F, 3.0F).mirrored(false),
                ModelTransform.pivot(6.1798F, 19.4085F, 62.4078F));

        L_WingPart.addChild("cube_r1", ModelPartBuilder.create()
                .uv(5, 5).mirrored().cuboid(-33.9091F, -1.0117F, -0.7906F, 60.0F, 2.0F, 2.0F).mirrored(false),
                ModelTransform.of(53.862F, -6.9181F, 28.0675F, 0.0F, 1.5708F, 0.0F));

        L_WingPart.addChild("cube_r2", ModelPartBuilder.create()
                .uv(6, 5).mirrored().cuboid(-25.9091F, -1.0117F, 1.9594F, 52.0F, 2.0F, 2.0F).mirrored(false),
                ModelTransform.of(32.1195F, -6.9181F, 17.9869F, 0.0F, 0.7854F, 0.0F));

        // --- L_Wing_Tip ---
        partData.addChild("L_Wing_Tip", ModelPartBuilder.create()
                .uv(3, 5).mirrored().cuboid(-49.9091F, -1.0117F, -0.7906F, 76.0F, 2.0F, 2.0F).mirrored(false)
                .uv(6, 5).mirrored().cuboid(-19.4307F, -1.0117F, -19.667F, 98.0F, 2.0F, 2.0F).mirrored(false),
                ModelTransform.pivot(80.5982F, 12.4905F, 80.5924F));

        // --- R_Wing ---
        partData.addChild("R_Wing", ModelPartBuilder.create()
                .uv(4, 3).cuboid(-5.0F, -9.7438F, -3.1625F, 5.0F, 5.0F, 5.0F)
                .uv(4, 3).cuboid(-56.3912F, -9.7438F, -3.1625F, 5.0F, 5.0F, 5.0F)
                .uv(5, 4).cuboid(-55.1391F, -8.5344F, -1.9766F, 50.0F, 3.0F, 3.0F)
                .uv(6, 5).cuboid(-58.0286F, -7.9298F, 17.1963F, 52.0F, 2.0F, 2.0F)
                .uv(5, 5).cuboid(-79.8647F, -7.9298F, 27.2769F, 60.0F, 2.0F, 2.0F),
                ModelTransform.pivot(-9.6329F, 19.4085F, 62.4078F));

        // --- R_Wing_Tip ---
        partData.addChild("R_Wing_Tip", ModelPartBuilder.create()
                .uv(3, 5).cuboid(-26.19F, -1.0117F, -0.7906F, 76.0F, 2.0F, 2.0F)
                .uv(6, 5).cuboid(-78.926F, -1.0117F, -19.667F, 98.0F, 2.0F, 2.0F),
                ModelTransform.pivot(-84.0514F, 12.4905F, 80.5924F));

        return TexturedModelData.of(modelData, 256, 256);
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, int color) {
        Head2.render(matrices, vertices, light, overlay, color);
        Neck.render(matrices, vertices, light, overlay, color);
        Tail13.render(matrices, vertices, light, overlay, color);
        Tail14.render(matrices, vertices, light, overlay, color);
        Tail15.render(matrices, vertices, light, overlay, color);
        Tail16.render(matrices, vertices, light, overlay, color);
        Tail17.render(matrices, vertices, light, overlay, color);
        Tail18.render(matrices, vertices, light, overlay, color);
        Tail19.render(matrices, vertices, light, overlay, color);
        Tail20.render(matrices, vertices, light, overlay, color);
        Tail21.render(matrices, vertices, light, overlay, color);
        Tail22.render(matrices, vertices, light, overlay, color);
        Tail23.render(matrices, vertices, light, overlay, color);
        Tail24.render(matrices, vertices, light, overlay, color);
        Body2.render(matrices, vertices, light, overlay, color);
        R_FullArm.render(matrices, vertices, light, overlay, color);
        L_FullArm.render(matrices, vertices, light, overlay, color);
        L_FullLeg.render(matrices, vertices, light, overlay, color);
        R_FullLeg.render(matrices, vertices, light, overlay, color);
        L_Wing.render(matrices, vertices, light, overlay, color);
        L_Wing_Tip.render(matrices, vertices, light, overlay, color);
        R_Wing.render(matrices, vertices, light, overlay, color);
        R_Wing_Tip.render(matrices, vertices, light, overlay, color);
    }

    @Override
    public void setAngles(EnderDragonEntity entity, float limbAngle, float limbDistance,
                          float animationProgress, float headYaw, float headPitch) {

        // ── Wing flapping ──
        float flapSpeed = 0.15F;
        float flapAngle = MathHelper.sin(animationProgress * flapSpeed) * 0.45F;

        this.L_Wing.roll = -flapAngle;
        this.R_Wing.roll = flapAngle;

        // Wing tips lag behind the main wing with more amplitude
        float tipAngle = MathHelper.sin(animationProgress * flapSpeed - 0.8F) * 0.6F;
        this.L_Wing_Tip.roll = -tipAngle;
        this.R_Wing_Tip.roll = tipAngle;

        // ── Neck undulation ── each segment waves with progressive phase offset
        ModelPart[] neckParts = { this.MyNeck6, this.MyNeck7, this.MyNeck8, this.Neck9, this.Neck10 };
        for (int i = 0; i < neckParts.length; i++) {
            neckParts[i].yaw = MathHelper.sin(animationProgress * 0.08F + i * 0.5F) * 0.06F;
            neckParts[i].pitch = MathHelper.sin(animationProgress * 0.06F + i * 0.4F) * 0.03F;
        }

        // ── Head follows neck tip + responds to headYaw/headPitch ──
        this.Head2.yaw = headYaw * ((float) Math.PI / 180.0F) * 0.3F
                + MathHelper.sin(animationProgress * 0.08F + neckParts.length * 0.5F) * 0.06F;
        this.Head2.pitch = headPitch * ((float) Math.PI / 180.0F) * 0.3F
                + MathHelper.sin(animationProgress * 0.06F + neckParts.length * 0.4F) * 0.03F;

        // ── Jaw breathing ──
        this.Jaw2.pitch = MathHelper.sin(animationProgress * 0.1F) * 0.04F;

        // ── Tail undulation ── serpentine wave along all tail segments
        for (int i = 0; i < tailParts.length; i++) {
            tailParts[i].yaw = MathHelper.sin(animationProgress * 0.07F + i * 0.35F) * 0.08F;
            tailParts[i].pitch = MathHelper.sin(animationProgress * 0.05F + i * 0.25F) * 0.02F;
        }

        // ── Body gentle bob synced to wingbeats ──
        this.Body2.pitch = MathHelper.sin(animationProgress * flapSpeed) * 0.015F;

        // ── Legs tuck / dangle while flying ──
        float legDangle = MathHelper.sin(animationProgress * flapSpeed) * 0.05F;
        this.L_FullLeg.pitch = 0.2F + legDangle;
        this.R_FullLeg.pitch = 0.2F + legDangle;

        // Front arms hang slightly
        float armDangle = MathHelper.sin(animationProgress * flapSpeed - 0.3F) * 0.04F;
        this.L_FullArm.pitch = 0.15F + armDangle;
        this.R_FullArm.pitch = 0.15F + armDangle;
    }
}

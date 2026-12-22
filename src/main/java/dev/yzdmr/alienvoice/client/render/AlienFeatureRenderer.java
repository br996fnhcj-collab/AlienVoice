package dev.yzdmr.alienvoice.client.render;

import dev.yzdmr.alienvoice.client.VoiceStateClient;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public final class AlienFeatureRenderer extends FeatureRenderer<PlayerEntityRenderState, PlayerEntityModel> {
    private static final Identifier WHITE_TEXTURE = Identifier.of("minecraft", "textures/misc/white.png");
    private static final RenderLayer LAYER = RenderLayers.entitySolid(WHITE_TEXTURE);

    private static final int SKIN_GREEN = 0xFF55D477;
    private static final int BODY_GREEN = 0xFF4BC66E;
    private static final int BLACK = 0xFF05070A;

    private static final ModelPart PARTS = createParts();

    public AlienFeatureRenderer(FeatureRendererContext<PlayerEntityRenderState, PlayerEntityModel> context) {
        super(context);
    }

    @Override
    public void render(MatrixStack matrices, OrderedRenderCommandQueue queue, int light,
                       PlayerEntityRenderState state, float limbAngle, float limbDistance) {
        if (state.invisible || state.spectator) return;

        PlayerEntityModel model = getContextModel();

        renderOnPart(model.head, PARTS.getChild("alien_head"), matrices, queue, light, SKIN_GREEN);
        renderOnPart(model.head, PARTS.getChild("left_eye"), matrices, queue, light, BLACK);
        renderOnPart(model.head, PARTS.getChild("right_eye"), matrices, queue, light, BLACK);

        ModelPart mouth = VoiceStateClient.isSpeaking(state.id)
                ? PARTS.getChild("mouth_open") : PARTS.getChild("mouth_closed");
        renderOnPart(model.head, mouth, matrices, queue, light, BLACK);

        renderOnPart(model.body, PARTS.getChild("torso"), matrices, queue, light, BODY_GREEN);
        renderOnPart(model.leftArm, PARTS.getChild("left_arm"), matrices, queue, light, BODY_GREEN);
        renderOnPart(model.rightArm, PARTS.getChild("right_arm"), matrices, queue, light, BODY_GREEN);
        renderOnPart(model.leftLeg, PARTS.getChild("left_leg"), matrices, queue, light, BODY_GREEN);
        renderOnPart(model.rightLeg, PARTS.getChild("right_leg"), matrices, queue, light, BODY_GREEN);
    }

    private static void renderOnPart(ModelPart anchor, ModelPart overlay, MatrixStack matrices,
                                     OrderedRenderCommandQueue queue, int light, int color) {
        matrices.push();
        anchor.applyTransform(matrices);
        queue.submitModelPart(overlay, matrices, LAYER, light, OverlayTexture.DEFAULT_UV,
                null, color, null);
        matrices.pop();
    }

    private static ModelPart createParts() {
        ModelData data = new ModelData();
        var root = data.getRoot();

        root.addChild("alien_head", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-4.45F, -8.45F, -4.45F, 8.9F, 8.9F, 8.9F), ModelTransform.NONE);

        root.addChild("left_eye", ModelPartBuilder.create().uv(0, 20)
                .cuboid(-2.65F, -5.65F, -4.92F, 1.7F, 2.35F, 0.55F), ModelTransform.NONE);
        root.addChild("right_eye", ModelPartBuilder.create().uv(8, 20)
                .cuboid(0.95F, -5.65F, -4.92F, 1.7F, 2.35F, 0.55F), ModelTransform.NONE);

        root.addChild("mouth_closed", ModelPartBuilder.create().uv(16, 20)
                .cuboid(-1.15F, -2.35F, -4.94F, 2.3F, 0.65F, 0.55F), ModelTransform.NONE);
        root.addChild("mouth_open", ModelPartBuilder.create().uv(16, 20)
                .cuboid(-1.25F, -3.05F, -4.94F, 2.5F, 2.05F, 0.6F), ModelTransform.NONE);

        root.addChild("torso", ModelPartBuilder.create().uv(0, 28)
                .cuboid(-4.2F, -2.2F, -2.2F, 8.4F, 12.4F, 4.4F), ModelTransform.NONE);
        root.addChild("left_arm", ModelPartBuilder.create().uv(0, 28)
                .cuboid(-2.15F, -2.1F, -2.15F, 4.3F, 12.3F, 4.3F), ModelTransform.NONE);
        root.addChild("right_arm", ModelPartBuilder.create().uv(0, 28)
                .cuboid(-2.15F, -2.1F, -2.15F, 4.3F, 12.3F, 4.3F), ModelTransform.NONE);
        root.addChild("left_leg", ModelPartBuilder.create().uv(0, 28)
                .cuboid(-2.1F, -0.2F, -2.1F, 4.2F, 12.3F, 4.2F), ModelTransform.NONE);
        root.addChild("right_leg", ModelPartBuilder.create().uv(0, 28)
                .cuboid(-2.1F, -0.2F, -2.1F, 4.2F, 12.3F, 4.2F), ModelTransform.NONE);

        return TexturedModelData.of(data, 64, 64).createModel();
    }
}

package de.knifemod.mixin;

import de.knifemod.KnifeClient;
import de.knifemod.KnifeMod;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public class HeldItemRendererMixin {
    @Inject(method = "renderFirstPersonItem", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/render/item/HeldItemRenderer;renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/render/model/json/ModelTransformationMode;ZLnet/minecraft/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V"))
    private void knifemod$inspect(AbstractClientPlayerEntity player, float tickDelta, float pitch, Hand hand,
            float swingProgress, ItemStack item, float equipProgress, MatrixStack matrices,
            VertexConsumerProvider vertexConsumers, int light, CallbackInfo ci) {
        if (hand != Hand.MAIN_HAND || KnifeClient.inspectTicks <= 0 || !KnifeMod.KNIVES.contains(item.getItem())) return;
        float p = 1f - (KnifeClient.inspectTicks - tickDelta) / KnifeClient.DURATION;
        p = MathHelper.clamp(p, 0f, 1f);
        float a = MathHelper.clamp(MathHelper.sin(p * MathHelper.PI) * 2f, 0f, 1f); // rein, halten, raus
        matrices.translate(-0.35f * a, 0.15f * a, -0.1f * a);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(70f * a * MathHelper.sin(p * MathHelper.TAU)));
        matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(25f * a));
    }
}

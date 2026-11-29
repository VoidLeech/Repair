package ch.voidlee.repair.mixin.client.crash_fixes;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.systems.RenderSystem;
import net.createmod.ponder.foundation.PonderTooltipHandler;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// https://github.com/Creators-of-Create/Ponder/commit/c2ce0e20ce8938b325f12ccf5eaacb2595ccef49
@Mixin(PonderTooltipHandler.class)
public abstract class PonderTooltipHandlerMixin {
    @Inject(method = "makeProgressBar", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;getInstance()Lnet/minecraft/client/Minecraft;", remap = true), remap = false, cancellable = true)
    private static void create_repair$mainThreadOnly(float progress, CallbackInfoReturnable<Component> cir, @Local(name = "holdW") MutableComponent holdW) {
        if (progress > 0 && RenderSystem.isOnRenderThread()) {
            return;
        }
        cir.setReturnValue(holdW);
    }
}
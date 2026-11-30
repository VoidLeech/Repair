package ch.voidlee.repair.mixin.bug_fixes;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Cancellable;
import com.llamalad7.mixinextras.sugar.Local;
import com.simibubi.create.content.kinetics.belt.transport.BeltFunnelInteractionHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// https://github.com/Creators-of-Create/Create/pull/9891
@Mixin(BeltFunnelInteractionHandler.class)
public abstract class BeltFunnelInteractionHandlerMixin {
    @ModifyExpressionValue(method = "checkForFunnels", at = @At(value = "INVOKE", target = "Lcom/simibubi/create/foundation/blockEntity/behaviour/inventory/VersionedInventoryTrackerBehaviour;stillWaiting(Lcom/simibubi/create/foundation/blockEntity/behaviour/inventory/InvManipulationBehaviour;)Z"), remap = false)
    private static boolean create_repair$dontSpillNearVaults(boolean original, @Local(name = "blocking") boolean blocking, @Cancellable CallbackInfoReturnable<Boolean> cir) {
        if (original && blocking) {
            cir.setReturnValue(true);
        }
        return original;
    }
}
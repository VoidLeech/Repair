package ch.voidlee.repair.mixin.bug_fixes.dupes.voiding;

import com.simibubi.create.foundation.fluid.FluidHelper;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

// https://github.com/Creators-of-Create/Create/pull/10351
@Mixin(FluidHelper.class)
public abstract class FluidHelperMixin {
    @ModifyArg(method = "tryFillItemFromBE", at = @At(value = "INVOKE", target = "Lcom/simibubi/create/content/fluids/transfer/GenericItemFilling;getRequiredAmountForItem(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/item/ItemStack;Lnet/minecraftforge/fluids/FluidStack;)I"), remap = false)
    private static ItemStack create_repair$correctCapability(ItemStack item) {
        return item.copyWithCount(1);
    }
}
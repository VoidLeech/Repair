package ch.voidlee.repair.mixin.bug_fixes.filter_inconsistencies;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.simibubi.create.content.logistics.filter.AttributeFilterMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// https://github.com/Creators-of-Create/Create/pull/9294
@Mixin(AttributeFilterMenu.class)
public abstract class AttributeFilterMenuMixin {
    @ModifyExpressionValue(method = "saveData(Lnet/minecraft/world/item/ItemStack;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/nbt/ListTag;isEmpty()Z", remap = true), remap = false)
    private boolean create_repair$dontTrim(boolean original) {
        return false;
    }
}
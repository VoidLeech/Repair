package ch.voidlee.repair.mixin.bug_fixes.strict_requirements.filter;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.simibubi.create.content.logistics.filter.FilterItemStack;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// https://github.com/Creators-of-Create/Create/pull/10844
@Mixin(FilterItemStack.class)
public abstract class FilterItemStackMixin {
    @WrapWithCondition(method = "of(Lnet/minecraft/world/item/ItemStack;)Lcom/simibubi/create/content/logistics/filter/FilterItemStack;", at = @At(value = "INVOKE", target = "Lcom/simibubi/create/content/logistics/filter/FilterItemStack;trimFilterTag(Lnet/minecraft/world/item/ItemStack;)V"), remap = false)
    private static boolean create_repair$noNeedToTrimTheseAnymore(ItemStack filter) {
        return false;
    }
}
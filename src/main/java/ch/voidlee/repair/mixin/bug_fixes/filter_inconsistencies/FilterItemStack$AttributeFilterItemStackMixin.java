package ch.voidlee.repair.mixin.bug_fixes.filter_inconsistencies;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.simibubi.create.content.logistics.filter.FilterItemStack;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// https://github.com/Creators-of-Create/Create/pull/9294
@Mixin(FilterItemStack.AttributeFilterItemStack.class)
public abstract class FilterItemStack$AttributeFilterItemStackMixin extends FilterItemStack{
    protected FilterItemStack$AttributeFilterItemStackMixin(ItemStack filter) {
        super(filter);
    }

    @ModifyExpressionValue(method = "test(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/item/ItemStack;Z)Z", at = @At(value = "INVOKE", target = "Ljava/util/List;isEmpty()Z"), remap = false)
    private boolean create_repair$noSuper(boolean original) {
        return false;
    }
}
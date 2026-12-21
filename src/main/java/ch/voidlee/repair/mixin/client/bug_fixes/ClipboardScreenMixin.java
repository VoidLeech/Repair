package ch.voidlee.repair.mixin.client.bug_fixes;

import com.simibubi.create.content.equipment.clipboard.ClipboardScreen;
import net.createmod.catnip.gui.AbstractSimiScreen;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(ClipboardScreen.class)
public abstract class ClipboardScreenMixin extends AbstractSimiScreen {
    @Shadow
    public ItemStack item;

    @ModifyArg(method = "send", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;setTag(Lnet/minecraft/nbt/CompoundTag;)V", remap = true), remap = false)
    private CompoundTag create_repair$doNotLoseNonClipboardData(CompoundTag tag) {
        CompoundTag rest = item.getTag().copy();
        rest.remove("Pages");
        rest.remove("Type");
        rest.remove("PreviouslyOpenedPage");
        rest.remove("CopiedValues");
        rest.remove("Readonly");
        if (rest.isEmpty()) {
            return tag;
        }
        return rest;
    }
}
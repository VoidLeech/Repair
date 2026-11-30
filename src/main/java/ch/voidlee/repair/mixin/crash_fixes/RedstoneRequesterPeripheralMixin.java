package ch.voidlee.repair.mixin.crash_fixes;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.sugar.Local;
import com.simibubi.create.compat.computercraft.implementation.peripherals.RedstoneRequesterPeripheral;
import com.simibubi.create.compat.computercraft.implementation.peripherals.SyncedPeripheral;
import com.simibubi.create.content.logistics.BigItemStack;
import com.simibubi.create.content.logistics.redstoneRequester.RedstoneRequesterBlockEntity;
import dan200.computercraft.api.lua.IArguments;
import dan200.computercraft.api.lua.LuaException;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

// https://github.com/Creators-of-Create/Create/pull/10277
@Mixin(RedstoneRequesterPeripheral.class)
public abstract class RedstoneRequesterPeripheralMixin extends SyncedPeripheral<RedstoneRequesterBlockEntity> {
    public RedstoneRequesterPeripheralMixin(RedstoneRequesterBlockEntity blockEntity) {
        super(blockEntity);
    }

    @Definition(id = "count", local = @Local(type = int.class, name = "count"))
    @Expression("count>256")
    @Inject(method = "generateOrder", at = @At("MIXINEXTRAS:EXPRESSION"), remap = false)
    private void create_repair$noNegativeOrders(IArguments arguments, CallbackInfoReturnable<List<BigItemStack>> cir, @Local(name = "itemName") String itemName, @Local(name = "count") int count) throws LuaException {
        if (count < 1) {
            throw new LuaException("Count for item " + itemName + " must be positive");
        }
    }
}
package ch.voidlee.repair.mixin.bug_fixes;

import com.llamalad7.mixinextras.sugar.Local;
import com.simibubi.create.content.redstone.smartObserver.SmartObserverBlockEntity;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

// https://github.com/Creators-of-Create/Create/pull/10026
@Mixin(SmartObserverBlockEntity.class)
public abstract class SmartObserverBlockEntityMixin extends SmartBlockEntity {
    public SmartObserverBlockEntityMixin(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @ModifyArg(method = "tick", at = @At(value = "INVOKE", target = "Lcom/simibubi/create/foundation/blockEntity/behaviour/filtering/FilteringBehaviour;test(Lnet/minecraft/world/item/ItemStack;)Z", ordinal = 0), remap = false)
    private ItemStack create_repair$shulkerWithNbt(ItemStack stack, @Local(name = "block") Block block, @Local(name = "targetPos") BlockPos targetPos) {
        if (block instanceof ShulkerBoxBlock
                && level.getBlockEntity(targetPos) instanceof ShulkerBoxBlockEntity shulkerBoxBlockEntity
                && !shulkerBoxBlockEntity.isEmpty()) {
            shulkerBoxBlockEntity.saveToItem(stack);
            if (shulkerBoxBlockEntity.hasCustomName()) {
                stack.setHoverName(shulkerBoxBlockEntity.getCustomName());
            }
        }
        return stack;
    }
}
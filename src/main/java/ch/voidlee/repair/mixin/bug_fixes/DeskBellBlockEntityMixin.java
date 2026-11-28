package ch.voidlee.repair.mixin.bug_fixes;

import com.simibubi.create.content.redstone.deskBell.DeskBellBlockEntity;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// https://github.com/Creators-of-Create/Create/pull/10151
@Mixin(DeskBellBlockEntity.class)
public abstract class DeskBellBlockEntityMixin extends SmartBlockEntity {
    @Shadow(remap = false)
    int blockStateTimer;

    public DeskBellBlockEntityMixin(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @Inject(method = "write", at = @At("TAIL"), remap = false)
    private void create_repair$writeTimer(CompoundTag tag, boolean clientPacket, CallbackInfo ci) {
        tag.putInt("Timer", blockStateTimer);
    }

    @Inject(method = "read", at = @At("TAIL"), remap = false)
    private void create_repair$readTimer(CompoundTag tag, boolean clientPacket, CallbackInfo ci) {
        blockStateTimer = tag.getInt("Timer");
    }
}
package ch.voidlee.repair.mixin.bug_fixes.redstone_misreading;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.simibubi.create.content.redstone.link.RedstoneLinkBlock;
import com.simibubi.create.content.redstone.link.RedstoneLinkBlockEntity;
import com.simibubi.create.foundation.block.IBE;
import com.simibubi.create.foundation.block.WrenchableDirectionalBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// https://github.com/Creators-of-Create/Create/commit/c09e7a396d1a979ccd8637fd85551fa54132c33a
@Mixin(RedstoneLinkBlock.class)
public abstract class RedstoneLinkBlockMixin extends WrenchableDirectionalBlock implements IBE<RedstoneLinkBlockEntity> {
    public RedstoneLinkBlockMixin(Properties properties) {
        super(properties);
    }

    @ModifyExpressionValue(method = "updateTransmittedSignal", at = @At(value = "INVOKE", target = "Lcom/simibubi/create/content/redstone/link/RedstoneLinkBlock;getPower(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;)I"), remap = false)
    private int create_repair$differentPower1(int original, @Local(argsOnly = true) Level level, @Local(argsOnly = true) BlockPos pos) {
        return level.getBestNeighborSignal(pos);
    }

    @ModifyExpressionValue(method = "lambda$toggleMode$2", at = @At(value = "INVOKE", target = "Lcom/simibubi/create/content/redstone/link/RedstoneLinkBlock;getPower(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;)I"), remap = false)
    private int create_repair$differentPower2(int original, @Local(argsOnly = true) Level level, @Local(argsOnly = true) BlockPos pos) {
        return level.getBestNeighborSignal(pos);
    }
}
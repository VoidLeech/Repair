package ch.voidlee.repair.mixin.bug_fixes.redstone_misreading;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.simibubi.create.api.schematic.requirement.SpecialBlockItemRequirement;
import com.simibubi.create.content.equipment.wrench.IWrenchable;
import com.simibubi.create.content.redstone.nixieTube.DoubleFaceAttachedBlock;
import com.simibubi.create.content.redstone.nixieTube.NixieTubeBlock;
import com.simibubi.create.content.redstone.nixieTube.NixieTubeBlockEntity;
import com.simibubi.create.foundation.block.IBE;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// https://github.com/Creators-of-Create/Create/commit/4af17b2a420107e70aac3149680a20c7be4f268b
@Mixin(NixieTubeBlock.class)
public abstract class NixieTubeBlockMixin extends DoubleFaceAttachedBlock implements IBE<NixieTubeBlockEntity>,
        IWrenchable, SimpleWaterloggedBlock, SpecialBlockItemRequirement {
    public NixieTubeBlockMixin(Properties properties) {
        super(properties);
    }

    @ModifyExpressionValue(method = "updateDisplayedRedstoneValue(Lcom/simibubi/create/content/redstone/nixieTube/NixieTubeBlockEntity;Z)V", at = @At(value = "INVOKE", target = "Lcom/simibubi/create/content/redstone/nixieTube/NixieTubeBlock;getPower(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;)I"), remap = false)
    private static int create_repair$differentPower(int original, @Local(argsOnly = true) NixieTubeBlockEntity be) {
        return be.getLevel().getBestNeighborSignal(be.getBlockPos());
    }
}
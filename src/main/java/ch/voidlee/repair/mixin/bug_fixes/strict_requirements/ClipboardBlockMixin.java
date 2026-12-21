package ch.voidlee.repair.mixin.bug_fixes.strict_requirements;

import ch.voidlee.repair.implementation.RepairItemRequirement;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.api.schematic.requirement.SpecialBlockItemRequirement;
import com.simibubi.create.content.equipment.clipboard.ClipboardBlock;
import com.simibubi.create.content.equipment.clipboard.ClipboardBlockEntity;
import com.simibubi.create.content.schematics.requirement.ItemRequirement;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;

import java.util.List;

// https://github.com/Creators-of-Create/Create/pull/10740
@Mixin(ClipboardBlock.class)
public abstract class ClipboardBlockMixin implements SpecialBlockItemRequirement {
    @Override
    public ItemRequirement getRequiredItems(BlockState state, @Nullable BlockEntity blockEntity) {
        ItemStack clipboardStack = (blockEntity instanceof ClipboardBlockEntity cbe) ? cbe.dataContainer : new ItemStack(AllBlocks.CLIPBOARD);
        return new ItemRequirement(List.of(new RepairItemRequirement.PartialStrictNbtStackRequirement(
              clipboardStack, ItemRequirement.ItemUseType.CONSUME, List.of("Pages", "Type", "PreviouslyOpenedPage", "CopiedValues", "Readonly")
        )));
    }
}
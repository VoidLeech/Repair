package ch.voidlee.repair.mixin.bug_fixes.strict_requirements.filter;

import ch.voidlee.repair.implementation.RepairFilterItemExtension;
import ch.voidlee.repair.implementation.RepairItemRequirement;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.simibubi.create.content.logistics.filter.FilterItemStack;
import com.simibubi.create.content.schematics.requirement.ItemRequirement;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueSettingsBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.filtering.FilteringBehaviour;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;

// https://github.com/Creators-of-Create/Create/pull/10844
@Mixin(FilteringBehaviour.class)
public abstract class FilteringBehaviourMixin extends BlockEntityBehaviour implements ValueSettingsBehaviour {
    @Shadow(remap = false)
    protected FilterItemStack filter;

    @Shadow(remap = false)
    public abstract ItemStack getFilter();

    public FilteringBehaviourMixin(SmartBlockEntity be) {
        super(be);
    }

    @ModifyReturnValue(method = "getRequiredItems", at = @At("RETURN"), remap = false)
    private ItemRequirement create_repair$nowWithRequirements(ItemRequirement original) {
        if (!filter.isFilterItem()) {
            return original;
        }
        List<String> paths = ((RepairFilterItemExtension)getFilter().getItem()).create_repair$getNbtPaths();
        if (paths == null) {
            return original;
        }
        return new ItemRequirement(new RepairItemRequirement.PartialStrictNbtStackRequirement(getFilter(), ItemRequirement.ItemUseType.CONSUME, paths));
    }
}
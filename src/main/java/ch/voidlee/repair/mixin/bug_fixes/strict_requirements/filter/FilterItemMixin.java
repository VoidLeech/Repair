package ch.voidlee.repair.mixin.bug_fixes.strict_requirements.filter;

import ch.voidlee.repair.implementation.RepairFilterItemExtension;
import com.simibubi.create.content.logistics.filter.FilterItem;
import com.simibubi.create.foundation.recipe.ItemCopyingRecipe;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;

// https://github.com/Creators-of-Create/Create/pull/10844
@Mixin(FilterItem.class)
public abstract class FilterItemMixin extends Item implements MenuProvider, ItemCopyingRecipe.SupportsItemCopying,
    /* implement default */                                   RepairFilterItemExtension {
    public FilterItemMixin(Properties pProperties) {
        super(pProperties);
    }
}
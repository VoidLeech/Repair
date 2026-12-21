package ch.voidlee.repair.mixin.bug_fixes.strict_requirements.filter;

import com.simibubi.create.content.logistics.filter.ListFilterItem;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;

import java.util.List;

// https://github.com/Creators-of-Create/Create/pull/10844
@Mixin(ListFilterItem.class)
public abstract class ListFilterItemMixin extends FilterItemMixin {
    public ListFilterItemMixin(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public @Nullable List<String> create_repair$getNbtPaths() {
        return List.of("Items", "RespectNBT", "Blacklist");
    }
}
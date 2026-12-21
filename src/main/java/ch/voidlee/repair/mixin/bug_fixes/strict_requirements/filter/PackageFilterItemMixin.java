package ch.voidlee.repair.mixin.bug_fixes.strict_requirements.filter;

import com.simibubi.create.content.logistics.filter.PackageFilterItem;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;

import java.util.List;

// https://github.com/Creators-of-Create/Create/pull/10844
@Mixin(PackageFilterItem.class)
public abstract class PackageFilterItemMixin extends FilterItemMixin {
    public PackageFilterItemMixin(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public @Nullable List<String> create_repair$getNbtPaths() {
        // Because the package filter calls super when saving, it saves the empty item handler
        return List.of("Address", "Items");
    }
}
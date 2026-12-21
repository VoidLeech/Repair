package ch.voidlee.repair.mixin.bug_fixes.strict_requirements.filter;

import com.simibubi.create.content.logistics.filter.AttributeFilterItem;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;

import java.util.List;

// https://github.com/Creators-of-Create/Create/pull/10844
@Mixin(AttributeFilterItem.class)
public abstract class AttributeFilterItemMixin extends FilterItemMixin {
    public AttributeFilterItemMixin(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public @Nullable List<String> create_repair$getNbtPaths() {
        return List.of("WhiteListMode", "MatchedAttributes");
    }
}
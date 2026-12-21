package ch.voidlee.repair.implementation;

import com.simibubi.create.content.schematics.requirement.ItemRequirement;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;

import java.util.List;

// https://github.com/Creators-of-Create/Create/pull/10740
public class RepairItemRequirement {
    public static class PartialStrictNbtStackRequirement extends ItemRequirement.StrictNbtStackRequirement {
        private final List<String> excludedNbt;

        public PartialStrictNbtStackRequirement(ItemStack stack, ItemRequirement.ItemUseType usage, List<String> excludedNbt) {
            super(copyWithoutIgnoredNbt(stack, excludedNbt), usage);
            this.excludedNbt = excludedNbt;
        }

        @Override
        public boolean matches(ItemStack other) {
            return super.matches(copyWithoutIgnoredNbt(other, excludedNbt));
        }

        private static ItemStack copyWithoutIgnoredNbt(ItemStack stack, List<String> excludedNbt) {
            ItemStack ret = stack.copy();
            CompoundTag nbt = ret.getTag();
            if (nbt != null) {
                // TODO do this recursively if other mods wishing to use this api show up while they're storing values in nested objects
                for (String path : excludedNbt) {
                    if (nbt.contains(path)) {
                        nbt.remove(path);
                    }
                }
                // Normalize fresh stacks and stacks that only had filter nbt set
                if (nbt.isEmpty()) {
                    ret.setTag(null);
                }
            }
            return ret;
        }
    }
}

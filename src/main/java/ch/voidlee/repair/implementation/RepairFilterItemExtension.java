package ch.voidlee.repair.implementation;

import ch.voidlee.repair.Repair;
import org.jetbrains.annotations.Nullable;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

// https://github.com/Creators-of-Create/Create/pull/10844
public interface RepairFilterItemExtension {
    static final Set<Class> FILTERS_NOT_IMPLEMENTING_THIS = new HashSet<>();
    /**
     * For safe printing of filters via schematic.
     * @return The nbt keys stored on your filter item that are stored as a result of saving the filter
     * (e.g. calling super.saveData in your filter's menu's saveData method will save a ghost inventory with the key "Items" even if you don't use the ghost inventory)
     * (typically) used in determining whether something matches the filter.
     */
    default @Nullable List<String> create_repair$getNbtPaths() {
        Class instance = this.getClass();
        if (FILTERS_NOT_IMPLEMENTING_THIS.add(instance)) {
            Repair.LOGGER.warn("Class {} does not implement Create Repair's RepairFilterItemExtension and thus remains vulnerable to exploits, please report this to the author.", instance.getName());
        }
        return null;
    }
}

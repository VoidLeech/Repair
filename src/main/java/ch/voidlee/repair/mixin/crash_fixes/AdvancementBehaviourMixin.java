package ch.voidlee.repair.mixin.crash_fixes;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.simibubi.create.foundation.advancement.AdvancementBehaviour;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.IntArrayTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.NumericTag;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import java.util.UUID;

@Mixin(AdvancementBehaviour.class)
public abstract class AdvancementBehaviourMixin {
    @Shadow(remap = false)
    private UUID playerId;

    @WrapOperation(method = "read", at = @At(value = "INVOKE", target = "Lnet/minecraft/nbt/CompoundTag;getUUID(Ljava/lang/String;)Ljava/util/UUID;", remap = true), remap = false)
    private UUID create_repair$readOwnerStoredAsList(CompoundTag nbt, String key, Operation<UUID> original) {
        if (!(nbt.get(key) instanceof ListTag list)) {
            return original.call(nbt, key);
        }

        int[] parts = new int[4];
        if (list.size() != parts.length) {
            return playerId;
        }
        for (int i = 0; i < parts.length; i++) {
            if (!(list.get(i) instanceof NumericTag number)) {
                return playerId;
            }
            parts[i] = number.getAsInt();
        }
        return NbtUtils.loadUUID(new IntArrayTag(parts));
    }
}

package ch.voidlee.repair.mixin.bug_fixes;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.simibubi.create.content.contraptions.actors.seat.SeatEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Cod;
import net.minecraft.world.entity.animal.Pufferfish;
import net.minecraft.world.entity.animal.Salmon;
import net.minecraft.world.entity.animal.TropicalFish;
import net.minecraft.world.level.Level;
import net.minecraftforge.entity.IEntityAdditionalSpawnData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// https://github.com/Creators-of-Create/Create/pull/10143
@Mixin(SeatEntity.class)
public abstract class SeatEntityMixin extends Entity implements IEntityAdditionalSpawnData {
    public SeatEntityMixin(EntityType<?> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    @ModifyExpressionValue(method = "getCustomEntitySeatOffset", at = @At(value = "CONSTANT", args = "doubleValue=0.0"), remap = false)
    private static double create_repair$fishOffsets(double original, @Local(argsOnly = true) Entity entity) {
        // Values don't actually match PR due to version differences in passenger position calculation. Just kinda eyeballed these to look similar.
        if (entity instanceof Cod)
            return 2 / 7f;
        if (entity instanceof TropicalFish)
            return 1 / 5f;
        if (entity instanceof Pufferfish)
            return 2 / 9f;
        if (entity instanceof Salmon)
            return 1 / 5f;
        return original;
    }
}
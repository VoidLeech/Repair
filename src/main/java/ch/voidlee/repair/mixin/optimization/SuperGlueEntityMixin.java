package ch.voidlee.repair.mixin.optimization;

import com.simibubi.create.api.schematic.requirement.SpecialEntityItemRequirement;
import com.simibubi.create.content.contraptions.glue.SuperGlueEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraftforge.entity.IEntityAdditionalSpawnData;
import org.spongepowered.asm.mixin.Mixin;

// https://github.com/Creators-of-Create/Create/commit/e0e17d31dc4b1f4845067c5aaed960c7ef931003
@Mixin(SuperGlueEntity.class)
public abstract class SuperGlueEntityMixin extends Entity implements IEntityAdditionalSpawnData, SpecialEntityItemRequirement {
    public SuperGlueEntityMixin(EntityType<?> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    @Override
    public boolean ignoreExplosion() {
        return true;
    }
}
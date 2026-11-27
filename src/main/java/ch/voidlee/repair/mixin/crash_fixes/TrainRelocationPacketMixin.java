package ch.voidlee.repair.mixin.crash_fixes;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.simibubi.create.content.trains.entity.Train;
import com.simibubi.create.content.trains.entity.TrainRelocationPacket;
import com.simibubi.create.foundation.networking.SimplePacketBase;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import java.util.UUID;

// https://github.com/Creators-of-Create/Create/pull/10721
@Mixin(TrainRelocationPacket.class)
public abstract class TrainRelocationPacketMixin extends SimplePacketBase {
    @Shadow(remap = false)
    UUID trainId;

    @WrapOperation(method = "lambda$handle$3", at = @At(value = "FIELD", target = "Lcom/simibubi/create/content/trains/entity/Train;id:Ljava/util/UUID;", opcode = Opcodes.GETFIELD), remap = false)
    private UUID create_repair$nullTrain(Train instance, Operation<UUID> original) {
        return trainId;
    }
}
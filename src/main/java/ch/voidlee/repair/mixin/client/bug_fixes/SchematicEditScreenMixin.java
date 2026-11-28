package ch.voidlee.repair.mixin.client.bug_fixes;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.simibubi.create.content.schematics.client.SchematicEditScreen;
import net.createmod.catnip.gui.AbstractSimiScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// https://github.com/Creators-of-Create/Create/pull/10696
@Mixin(SchematicEditScreen.class)
public abstract class SchematicEditScreenMixin extends AbstractSimiScreen {
    @ModifyExpressionValue(method = "keyPressed", at = @At(value = "INVOKE", target = "Ljava/lang/String;replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", remap = false))
    private String create_repair$setString(String original, @Local(name = "coords") LocalRef<String> coords) {
        coords.set(original);
        return original;
    }
}
package dev.leetech.gtbridge.mixin;

import dev.leetech.gtbridge.GTKubeJSCompat;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "com.gregtechceu.gtceu.data.recipe.GTRecipes$KJSCallWrapper", remap = false)
public abstract class KJSCallWrapperMixin {
    @Inject(method = "recipeEventHasListeners()Z", at = @At("HEAD"), cancellable = true, remap = false)
    private static void gtbridge$recipeEventHasListeners(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(GTKubeJSCompat.hasListeners());
    }
}

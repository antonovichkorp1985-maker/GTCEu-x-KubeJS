package dev.leetech.gtbridge.mixin;

import dev.leetech.gtbridge.GTKubeJSCompat;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "com.gregtechceu.gtceu.integration.kjs.GTKubeJSPlugin", remap = false)
public abstract class GTKubeJSPluginMixin {
    @Inject(method = "registerRecipeFactories", at = @At("HEAD"), cancellable = true, remap = false)
    private void gtbridge$guardRegisterRecipeFactories(CallbackInfo ci) {
        if (!GTKubeJSCompat.hasLegacyRecipeComponentApi()) {
            GTKubeJSCompat.logSkippedRecipeSchemaOnce();
            ci.cancel();
        }
    }

    @Inject(method = "registerRecipeSchemas", at = @At("HEAD"), cancellable = true, remap = false)
    private void gtbridge$guardRegisterRecipeSchemas(CallbackInfo ci) {
        if (!GTKubeJSCompat.hasLegacyRecipeComponentApi()) {
            GTKubeJSCompat.logSkippedRecipeSchemaOnce();
            ci.cancel();
        }
    }
}

package dev.leetech.gtbridge;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Field;
import java.util.concurrent.atomic.AtomicBoolean;

public final class GTKubeJSCompat {
    private static final Logger LOGGER = LoggerFactory.getLogger("GTBridge");
    private static final AtomicBoolean LOGGED_RECIPE_SCHEMA_SKIP = new AtomicBoolean(false);
    private static volatile Boolean cachedLegacyRecipeApi;

    private GTKubeJSCompat() {}

    /**
     * Reroutes GTCEu 7.0.2 KJSCallWrapper.recipeEventHasListeners() across KubeJS 7.1 and 7.2+.
     */
    public static boolean hasListeners() {
        Object recipes = lookup("dev.latvian.mods.kubejs.plugin.builtin.event.ServerEvents");
        if (recipes == null) {
            recipes = lookup("dev.latvian.mods.kubejs.bindings.event.ServerEvents");
        }
        if (recipes == null) {
            return false;
        }
        try {
            Object result = recipes.getClass().getMethod("hasListeners").invoke(recipes);
            return Boolean.TRUE.equals(result);
        } catch (ReflectiveOperationException ignored) {
            return false;
        }
    }

    /**
     * Returns true only when KubeJS exposes the 7.1 RecipeComponent ABI that GTCEu 7.0.2
     * GTRecipeComponents expects (SizedIngredientComponent.NESTED and SizedFluidIngredientComponent.NESTED
     * as RecipeComponent instances rather than KubeJS 7.2 RecipeComponentType).
     */
    public static boolean hasLegacyRecipeComponentApi() {
        Boolean cached = cachedLegacyRecipeApi;
        if (cached != null) {
            return cached;
        }
        boolean compatible = checkLegacyRecipeComponentApi();
        cachedLegacyRecipeApi = compatible;
        return compatible;
    }

    private static boolean checkLegacyRecipeComponentApi() {
        try {
            Class<?> sizedClass = Class.forName("dev.latvian.mods.kubejs.recipe.component.SizedIngredientComponent");
            Field sizedNested = sizedClass.getField("NESTED");
            if (!sizedClass.isAssignableFrom(sizedNested.getType())) {
                return false;
            }
            Class<?> fluidClass = Class.forName("dev.latvian.mods.kubejs.recipe.component.SizedFluidIngredientComponent");
            Field fluidNested = fluidClass.getField("NESTED");
            return fluidClass.isAssignableFrom(fluidNested.getType());
        } catch (ReflectiveOperationException ignored) {
            return false;
        }
    }

    public static void logSkippedRecipeSchemaOnce() {
        if (LOGGED_RECIPE_SCHEMA_SKIP.compareAndSet(false, true)) {
            LOGGER.warn(
                "[GTBridge] Detected KubeJS 7.2+ RecipeComponentType ABI (SizedIngredientComponent.NESTED removed). " +
                "Skipping GTCEu 7.0.2 legacy KubeJS recipe schema/factory registration to prevent world-creation crash."
            );
        }
    }

    private static Object lookup(String className) {
        try {
            return Class.forName(className).getField("RECIPES").get(null);
        } catch (ReflectiveOperationException ignored) {
            return null;
        }
    }
}

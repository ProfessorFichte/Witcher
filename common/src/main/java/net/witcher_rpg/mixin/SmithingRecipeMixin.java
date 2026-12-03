package net.witcher_rpg.mixin;

import net.minecraft.item.ItemStack;
import net.minecraft.recipe.SmithingTransformRecipe;
import net.minecraft.recipe.input.SmithingRecipeInput;
import net.minecraft.registry.RegistryWrapper;
import net.witcher_rpg.compat.jewelry.JewelrySmithingSupport;
import net.witcher_rpg.compat.jewelry.JewelrySocketFeature;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SmithingTransformRecipe.class)
public abstract class SmithingRecipeMixin {

    @Inject(method = "craft", at = @At("RETURN"))
    private void preserveWitcherComponents(SmithingRecipeInput input, RegistryWrapper.WrapperLookup lookup, CallbackInfoReturnable<ItemStack> cir) {
        if (!JewelrySocketFeature.isJewelryPresent()) return;
        ItemStack result = cir.getReturnValue();
        if (result.isEmpty() || input.base().isEmpty()) return;

        JewelrySmithingSupport.transferSockets(input.base(), result);
    }
}

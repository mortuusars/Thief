package io.github.mortuusars.thief.mixin.carryon_compat;

// CarryOn isn't out on the current version (at the time of writing this)
//@Mixin(PickupHandler.class)
public abstract class PickupHandlerMixin {
    /*@ModifyReturnValue(method = "tryPickupEntity", at = @At("RETURN"), require = 0)
    private static boolean onTryPickupEntity(boolean pickedUp, @Local(argsOnly = true) ServerPlayer player, @Local(argsOnly = true) Entity entity) {
        if (pickedUp && entity instanceof LivingEntity target) {
            ServerEvents.onEntityPickedUp(player, target);
        }
        return pickedUp;
    }*/
}

package madoku.craft.mixin.attributes;

import madoku.craft.java.attributes.HungerAPIManager;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Applies Madoku nutrition after the 1.21.1 item food pipeline completes. */
@Mixin(Item.class)
public abstract class FoodPropertiesNutritionMixin {
	@Inject(method = "finishUsingItem", at = @At("RETURN"))
	private void madokuCraft$applyMadokuNutrition(
		ItemStack stack,
		Level level,
		LivingEntity entity,
		CallbackInfoReturnable<ItemStack> cir
	) {
		if (level == null || level.isClientSide() || !(entity instanceof ServerPlayer serverPlayer) || stack == null) {
			return;
		}
		FoodProperties food = stack.get(DataComponents.FOOD);
		if (food != null) {
			HungerAPIManager.onFoodConsumed(serverPlayer, Math.max(0, food.nutrition()));
		}
	}
}

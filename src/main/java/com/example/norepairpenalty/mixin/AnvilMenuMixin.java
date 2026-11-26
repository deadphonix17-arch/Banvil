package com.example.norepairpenalty.mixin;

import net.minecraft.world.inventory.AnvilMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(AnvilMenu.class)
public abstract class AnvilMenuMixin {

	/**
	 * Vanilla sets this to the number of repair-material items consumed during
	 * createResult(). It is reset to 0 at the start of every calculation, and stays 0
	 * for enchant-combining, book application and rename-only operations.
	 */
	@Shadow
	private int repairItemCountCost;

	/**
	 * createResult() calls calculateIncreasedRepairCost(n) (2n + 1) once, to compute the
	 * result's new prior-work penalty. For a genuine material repair we hand back the
	 * unchanged value; otherwise we run the vanilla formula.
	 */
	@Redirect(
		method = "createResult",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/inventory/AnvilMenu;calculateIncreasedRepairCost(I)I"
		)
	)
	private int norepairpenalty$skipPenaltyOnRepair(int currentCost) {
		if (this.repairItemCountCost > 0) {
			return currentCost;
		}
		return AnvilMenu.calculateIncreasedRepairCost(currentCost);
	}
}

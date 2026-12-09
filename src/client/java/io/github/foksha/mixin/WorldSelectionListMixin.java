package io.github.foksha.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.gui.screens.worldselection.WorldSelectionList;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(WorldSelectionList.class)
abstract class WorldSelectionListMixin {
	@Shadow @Final private WorldSelectionList.EntryType entryType;

	// Singleplayer auto-opens world creation here; Realms uses the same check to show its no-worlds message.
	@ModifyExpressionValue(
		method = "handleNewLevels(Ljava/util/List;)V",
		at = @At(value = "INVOKE", target = "Ljava/util/List;isEmpty()Z")
	)
	private boolean forceSelectWorld$shouldHandleEmptyList(boolean isEmpty) {
		return isEmpty && this.entryType != WorldSelectionList.EntryType.SINGLEPLAYER;
	}
}

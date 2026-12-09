package io.github.foksha.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.gui.screens.worldselection.WorldSelectionList;
import net.minecraft.world.level.storage.LevelStorageSource;
import net.minecraft.world.level.storage.LevelSummary;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;

@Mixin(WorldSelectionList.class)
public class WorldSelectionListMixin {
    @WrapOperation(method = "loadLevels", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/storage/LevelStorageSource$LevelCandidates;isEmpty()Z"))
	private boolean forceOpenScreen(LevelStorageSource.LevelCandidates instance, Operation<Boolean> original) {
		return false;
	}

    @WrapOperation(method = "handleNewLevels", at = @At(value = "INVOKE", target = "Ljava/util/List;isEmpty()Z"))
    private boolean forceOpenScreen(List<LevelSummary> instance, Operation<Boolean> original) {
        return false;
    }
}

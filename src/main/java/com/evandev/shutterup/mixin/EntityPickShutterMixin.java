package com.evandev.shutterup.mixin;

import com.evandev.shutterup.block.ShutterBlock;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class EntityPickShutterMixin {
    @Inject(method = "pick", at = @At("RETURN"), cancellable = true)
    private void shutterup$pickOpenLeaves(double distance, float partialTicks, boolean hitFluids, CallbackInfoReturnable<HitResult> cir) {
        Entity self = (Entity) (Object) this;
        Vec3 start = self.getEyePosition(partialTicks);
        Vec3 end = start.add(self.getViewVector(partialTicks).scale(distance));
        BlockHitResult leaf = ShutterBlock.clipOpenLeaves(self.level(), start, end);
        if (leaf == null) return;
        HitResult current = cir.getReturnValue();
        if (current != null && current.getType() != HitResult.Type.MISS
                && current.getLocation().distanceToSqr(start) <= leaf.getLocation().distanceToSqr(start)) return;
        cir.setReturnValue(leaf);
    }
}

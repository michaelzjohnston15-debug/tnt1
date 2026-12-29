package com.mikecraft.everythingistnt.mixin;

import net.minecraft.entity.TntEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.network.ServerPlayerInteractionManager;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ServerPlayerInteractionManager.class)
public abstract class ServerPlayerInteractionManagerMixin {
    @Shadow @Final protected ServerPlayerEntity player;

    @Inject(method = "tryBreakBlock", at = @At("RETURN"))
    private void everythingIsTnt$spawnPrimedTnt(BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        // Vanilla has already completed the break and spawned its normal drops.
        if (!cir.getReturnValueZ()) {
            return;
        }

        ServerWorld world = player.getServerWorld();
        TntEntity tnt = new TntEntity(
                world,
                pos.getX() + 0.5,
                pos.getY() + 0.5,
                pos.getZ() + 0.5,
                player
        );
        world.spawnEntity(tnt);
    }
}

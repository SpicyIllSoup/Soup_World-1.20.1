package net.spicyillsoup.soupworld.mixin;

import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.biome.MultiNoiseBiomeSource;
import net.spicyillsoup.soupworld.world.BeachRiverSeparator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MultiNoiseBiomeSource.class)
public abstract class MultiNoiseBiomeSourceMixin {

    @Shadow
    public abstract Holder<Biome> getNoiseBiome(Climate.TargetPoint point);

    @Inject(
            method = "getNoiseBiome(IIILnet/minecraft/world/level/biome/Climate$Sampler;)Lnet/minecraft/core/Holder;",
            at = @At("RETURN"),
            cancellable = true
    )
    private void soupworld$separateBeachesFromRivers(int x, int y, int z, Climate.Sampler sampler,
                                                     CallbackInfoReturnable<Holder<Biome>> cir) {
        cir.setReturnValue(BeachRiverSeparator.apply(cir.getReturnValue(), x, y, z, sampler, this::getNoiseBiome));
    }
}
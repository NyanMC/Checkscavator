package page.chromanyan.checkscavator.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import page.chromanyan.checkscavator.init.ModAttributes;

@Mixin(MultiPlayerGameMode.class)
public abstract class MultiPlayerGameModeMixin {

    @Final
    @Shadow
    private Minecraft minecraft;

    @ModifyConstant(method = "continueDestroyBlock", constant = @Constant(intValue = 5))
    private int destroyDelay(int original) {
        assert minecraft.player != null;
        AttributeInstance breakCooldown = minecraft.player.getAttributes().getInstance(ModAttributes.BREAK_COOLDOWN);
        if (breakCooldown == null) return original;
        return Math.round((float) breakCooldown.getValue());
    }

}

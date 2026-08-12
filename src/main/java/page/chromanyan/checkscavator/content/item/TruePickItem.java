package page.chromanyan.checkscavator.content.item;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import page.chromanyan.checkscavator.Checkscavator;

import java.util.List;

public class TruePickItem extends PickaxeItem {

    public TruePickItem() {
        super(Tiers.GOLD, new Item.Properties().attributes(PickaxeItem.createAttributes(Tiers.GOLD, 1.0F, -2.8F)));
    }

    @Override
    public void appendHoverText(@NotNull ItemStack itemStack, @NotNull TooltipContext tooltipContext, @NotNull List<Component> componentList, @NotNull TooltipFlag tooltipFlag) {
        componentList.add(Component.translatable("tooltip.checkscavator.true_pick").withStyle(ChatFormatting.BLUE));

        super.appendHoverText(itemStack, tooltipContext, componentList, tooltipFlag);
    }

    @Override
    public boolean mineBlock(@NotNull ItemStack itemStack, @NotNull Level level, @NotNull BlockState blockState, @NotNull BlockPos blockPos, @NotNull LivingEntity livingEntity) {
        if (!super.mineBlock(itemStack, level, blockState, blockPos, livingEntity)) return false;
        if (!(livingEntity instanceof Player player)) return false;
        BlockPos initialPos = level.getChunkAt(blockPos).getPos().getWorldPosition();

        for (int x = initialPos.getX(); x < initialPos.getX() + 16; x++) {
            for (int z = initialPos.getZ(); z < initialPos.getZ() + 16; z++) {
                BlockPos curPos = new BlockPos(x, blockPos.getY(), z); // blockpos, not initialpos. otherwise we break at y=0 (bad)
                BlockState curBlockState = level.getBlockState(curPos);

                if (curBlockState.getDestroySpeed(level, curPos) == -1.0F) continue;

                level.destroyBlock(curPos, true, livingEntity);
            }
        }

        itemStack.shrink(1);

        return true;
    }

    @Override
    public boolean isFoil(@NotNull ItemStack p_41453_) {
        return true;
    }
}

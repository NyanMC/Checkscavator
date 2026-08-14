package page.chromanyan.checkscavator.content.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*
    Yoinked from myself: https://github.com/NyanMC/MeaningfulMaterials/blob/1.20.1/src/main/java/com/chromanyan/meaningfulmaterials/content/block/InferniumOreBlock.java
 */
public class InferniumOreBlock extends Block {

    public InferniumOreBlock(@SuppressWarnings("unused") Properties p_49795_) {
        super(BlockBehaviour.Properties.of()
                .mapColor(MapColor.COLOR_ORANGE)
                .requiresCorrectToolForDrops()
                .strength(4.5F, 6.0F));
    }

    @Override
    public void playerDestroy(@NotNull Level pLevel, @NotNull Player pPlayer, @NotNull BlockPos pPos, @NotNull BlockState pState, @Nullable BlockEntity pBlockEntity, @NotNull ItemStack pTool) {
        super.playerDestroy(pLevel, pPlayer, pPos, pState, pBlockEntity, pTool);

        // badRespawnPointExplosion is technically wrong but the actual explosion damage source requires an entity or explosion object which we do not have
        pLevel.explode(null, null, null, pPos.getCenter(), 2, true, Level.ExplosionInteraction.BLOCK);
    }
}

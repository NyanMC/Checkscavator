package page.chromanyan.checkscavator.init;

import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import page.chromanyan.checkscavator.Checkscavator;
import page.chromanyan.checkscavator.content.block.CosmiteOreBlock;
import page.chromanyan.checkscavator.content.block.InferniumOreBlock;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Checkscavator.MODID);

    public static final DeferredBlock<InferniumOreBlock> INFERNIUM_ORE = BLOCKS.registerBlock("infernium_ore", InferniumOreBlock::new);
    public static final DeferredBlock<CosmiteOreBlock> COSMITE_ORE = BLOCKS.registerBlock("cosmite_ore", CosmiteOreBlock::new);
}

package page.chromanyan.checkscavator.init;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import page.chromanyan.checkscavator.Checkscavator;
import page.chromanyan.checkscavator.content.item.TruePickItem;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Checkscavator.MODID);

    public static final DeferredItem<Item> TRUE_PICK = ITEMS.register("true_pick", TruePickItem::new);
    public static final DeferredItem<BlockItem> INFERNIUM_ORE = ITEMS.registerSimpleBlockItem(ModBlocks.INFERNIUM_ORE, new Item.Properties().fireResistant());
    public static final DeferredItem<BlockItem> COSMITE_ORE = ITEMS.registerSimpleBlockItem(ModBlocks.COSMITE_ORE, new Item.Properties());
}

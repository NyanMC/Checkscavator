package page.chromanyan.checkscavator.event;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeModificationEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import page.chromanyan.checkscavator.init.ModAttributes;

@EventBusSubscriber
public class CheckscavatorEvents {

    @SubscribeEvent
    public static void modifyDefaultAttributes(EntityAttributeModificationEvent event) {
        event.add(EntityType.PLAYER, ModAttributes.BREAK_COOLDOWN);
    }

    @SubscribeEvent
    public static void blockBreak(BlockEvent.BreakEvent event) {
        Player player = event.getPlayer();
        BlockState state = event.getState();
        if (!(player.getMainHandItem().isCorrectToolForDrops(state) || state.getDestroySpeed(player.level(), event.getPos()) == 0.0F)) {
            //event.setCanceled(true);
        }
    }
}

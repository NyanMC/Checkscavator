package page.chromanyan.checkscavator.event;

import net.minecraft.world.entity.EntityType;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeModificationEvent;
import page.chromanyan.checkscavator.init.ModAttributes;

@EventBusSubscriber
public class CheckscavatorEvents {

    @SubscribeEvent
    public static void modifyDefaultAttributes(EntityAttributeModificationEvent event) {
        event.add(EntityType.PLAYER, ModAttributes.BREAK_COOLDOWN);
    }
}

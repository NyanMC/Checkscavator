package page.chromanyan.checkscavator.init;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.neoforged.neoforge.registries.DeferredRegister;
import page.chromanyan.checkscavator.Checkscavator;

public class ModAttributes {
    public static final DeferredRegister<Attribute> ATTRIBUTES = DeferredRegister.create(BuiltInRegistries.ATTRIBUTE, Checkscavator.MODID);

    public static final Holder<Attribute> BREAK_COOLDOWN = ATTRIBUTES.register("break_cooldown", () -> new RangedAttribute(
            "attribute.checkscavator.break_cooldown",
            5,
            0,
            10
    ).setSyncable(true).setSentiment(Attribute.Sentiment.NEGATIVE));
}

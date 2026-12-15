package fuzs.hoppergadgetry.common.init;

import fuzs.hoppergadgetry.common.world.entity.vehicle.MinecartChute;
import fuzs.hoppergadgetry.common.world.entity.vehicle.MinecartGratedHopper;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntityTypes {
    public static final Holder.Reference<EntityType<MinecartGratedHopper>> GRATED_HOPPER_MINECART_ENTITY_TYPE = ModRegistry.REGISTRIES.registerEntityType(
            "grated_hopper_minecart",
            () -> EntityType.Builder.<MinecartGratedHopper>of(MinecartGratedHopper::new, MobCategory.MISC)
                    .sized(0.98F, 0.7F)
                    .clientTrackingRange(8));
    public static final Holder.Reference<EntityType<MinecartChute>> CHUTE_MINECART_ENTITY_TYPE = ModRegistry.REGISTRIES.registerEntityType(
            "chute_minecart",
            () -> EntityType.Builder.<MinecartChute>of(MinecartChute::new, MobCategory.MISC)
                    .sized(0.98F, 0.7F)
                    .clientTrackingRange(8));

    public static void bootstrap() {
        // NO-OP
    }
}

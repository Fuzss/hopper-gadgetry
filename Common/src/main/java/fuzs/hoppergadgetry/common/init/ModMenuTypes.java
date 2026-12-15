package fuzs.hoppergadgetry.common.init;

import fuzs.hoppergadgetry.common.world.inventory.DuctMenu;
import fuzs.hoppergadgetry.common.world.inventory.GratedHopperMenu;
import net.minecraft.core.Holder;
import net.minecraft.world.inventory.MenuType;

public class ModMenuTypes {
    public static final Holder.Reference<MenuType<GratedHopperMenu>> GRATED_HOPPER_MENU_TYPE = ModRegistry.REGISTRIES.registerMenuType(
            "grated_hopper",
            GratedHopperMenu::new);
    public static final Holder.Reference<MenuType<DuctMenu>> DUCT_MENU_TYPE = ModRegistry.REGISTRIES.registerMenuType(
            "duct",
            DuctMenu::new);

    public static void bootstrap() {
        // NO-OP
    }
}

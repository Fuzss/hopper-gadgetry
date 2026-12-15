package fuzs.hoppergadgetry.common.init;

import fuzs.hoppergadgetry.common.HopperGadgetry;
import fuzs.puzzleslib.common.api.init.v4.registrar.RegistryManager;
import net.minecraft.core.Holder;
import net.minecraft.world.item.CreativeModeTab;

public class ModRegistry {
    static final RegistryManager REGISTRIES = RegistryManager.from(HopperGadgetry.MOD_ID);
    public static final Holder.Reference<CreativeModeTab> CREATIVE_MODE_TAB = REGISTRIES.registerCreativeModeTab(
            ModItems.DUCT_ITEM);

    public static void bootstrap() {
        ModBlocks.bootstrap();
        ModItems.bootstrap();
        ModEntityTypes.bootstrap();
        ModBlockEntityTypes.bootstrap();
        ModMenuTypes.bootstrap();
    }
}

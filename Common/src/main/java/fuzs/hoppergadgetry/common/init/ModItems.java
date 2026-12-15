package fuzs.hoppergadgetry.common.init;

import net.minecraft.core.Holder;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

public class ModItems {
    public static final Holder.Reference<Item> CHUTE_ITEM = ModRegistry.REGISTRIES.registerBlockItem(
            ModBlocks.CHUTE_BLOCK,
            () -> new Item.Properties().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS));
    public static final Holder.Reference<Item> DUCT_ITEM = ModRegistry.REGISTRIES.registerBlockItem(
            ModBlocks.DUCT_BLOCK,
            () -> new Item.Properties().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS));
    public static final Holder.Reference<Item> GRATED_HOPPER_ITEM = ModRegistry.REGISTRIES.registerBlockItem(
            ModBlocks.GRATED_HOPPER_BLOCK);
    public static final Holder.Reference<Item> GRATED_HOPPER_MINECART_ITEM = ModRegistry.REGISTRIES.registerMinecartItem(
            "grated_hopper_minecart",
            ModEntityTypes.GRATED_HOPPER_MINECART_ENTITY_TYPE);
    public static final Holder.Reference<Item> CHUTE_MINECART_ITEM = ModRegistry.REGISTRIES.registerMinecartItem(
            "chute_minecart",
            ModEntityTypes.CHUTE_MINECART_ENTITY_TYPE);

    public static void bootstrap() {
        // NO-OP
    }
}

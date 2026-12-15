package fuzs.hoppergadgetry.common.client;

import fuzs.hoppergadgetry.common.HopperGadgetry;
import fuzs.hoppergadgetry.common.client.gui.screens.inventory.HopperLikeScreen;
import fuzs.hoppergadgetry.common.init.ModEntityTypes;
import fuzs.hoppergadgetry.common.init.ModMenuTypes;
import fuzs.puzzleslib.common.api.client.core.v1.ClientModConstructor;
import fuzs.puzzleslib.common.api.client.core.v1.context.BuiltInClientContentContext;
import fuzs.puzzleslib.common.api.client.core.v1.context.LayerDefinitionsContext;
import fuzs.puzzleslib.common.api.client.init.v2.model.ModelLayerFactory;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.object.cart.MinecartModel;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MinecartRenderer;
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecart;

public class HopperGadgetryClient implements ClientModConstructor {
    static final ModelLayerFactory MODEL_LAYERS = ModelLayerFactory.from(HopperGadgetry.MOD_ID);
    public static final ModelLayerLocation GRATED_HOPPER_MINECART = MODEL_LAYERS.registerModelLayer(
            "grated_hopper_minecart");
    public static final ModelLayerLocation CHUTE_MINECART = MODEL_LAYERS.registerModelLayer("chute_minecart");

    @Override
    public void onRegisterBuiltInClientContent(BuiltInClientContentContext context) {
        context.registerEntityRenderer(ModEntityTypes.GRATED_HOPPER_MINECART_ENTITY_TYPE,
                getMinecartRendererProvider(GRATED_HOPPER_MINECART));
        context.registerEntityRenderer(ModEntityTypes.CHUTE_MINECART_ENTITY_TYPE,
                getMinecartRendererProvider(CHUTE_MINECART));
        context.registerMenuScreen(ModMenuTypes.GRATED_HOPPER_MENU_TYPE,
                HopperLikeScreen.create(HopperLikeScreen.GRATED_HOPPER_LOCATION,
                        HopperLikeScreen.GRATED_HOPPER_IMAGE_HEIGHT));
        context.registerMenuScreen(ModMenuTypes.DUCT_MENU_TYPE,
                HopperLikeScreen.create(HopperLikeScreen.DUCT_LOCATION, HopperLikeScreen.DUCT_IMAGE_HEIGHT));
    }

    @SuppressWarnings("unchecked")
    private static <T extends AbstractMinecart> EntityRendererProvider<T> getMinecartRendererProvider(ModelLayerLocation modelLayerLocation) {
        return (EntityRendererProvider.Context context) -> (EntityRenderer<T, ?>) new MinecartRenderer(context,
                modelLayerLocation);
    }

    @Override
    public void onRegisterLayerDefinitions(LayerDefinitionsContext context) {
        context.registerLayerDefinition(GRATED_HOPPER_MINECART, MinecartModel::createBodyLayer);
        context.registerLayerDefinition(CHUTE_MINECART, MinecartModel::createBodyLayer);
    }
}

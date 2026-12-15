package fuzs.hoppergadgetry.common.init;

import fuzs.hoppergadgetry.common.world.level.block.entity.ChuteBlockEntity;
import fuzs.hoppergadgetry.common.world.level.block.entity.DuctBlockEntity;
import fuzs.hoppergadgetry.common.world.level.block.entity.GratedHopperBlockEntity;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class ModBlockEntityTypes {
    public static final Holder.Reference<BlockEntityType<GratedHopperBlockEntity>> GRATED_HOPPER_BLOCK_ENTITY_TYPE = ModRegistry.REGISTRIES.registerBlockEntityType(
            "grated_hopper",
            GratedHopperBlockEntity::new,
            ModBlocks.GRATED_HOPPER_BLOCK);
    public static final Holder.Reference<BlockEntityType<ChuteBlockEntity>> CHUTE_BLOCK_ENTITY_TYPE = ModRegistry.REGISTRIES.registerBlockEntityType(
            "chute",
            ChuteBlockEntity::new,
            ModBlocks.CHUTE_BLOCK);
    public static final Holder.Reference<BlockEntityType<DuctBlockEntity>> DUCT_BLOCK_ENTITY_TYPE = ModRegistry.REGISTRIES.registerBlockEntityType(
            "duct",
            DuctBlockEntity::new,
            ModBlocks.DUCT_BLOCK);

    public static void bootstrap() {
        // NO-OP
    }
}

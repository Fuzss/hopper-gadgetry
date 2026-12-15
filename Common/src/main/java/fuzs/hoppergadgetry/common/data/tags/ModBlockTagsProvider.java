package fuzs.hoppergadgetry.common.data.tags;

import fuzs.hoppergadgetry.common.init.ModBlocks;
import fuzs.hoppergadgetry.common.init.ModTags;
import fuzs.puzzleslib.common.api.data.v3.core.DataProviderContext;
import fuzs.puzzleslib.common.api.data.v3.tags.AbstractTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.references.BlockItemIds;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;

public class ModBlockTagsProvider extends AbstractTagsProvider<Block> {

    public ModBlockTagsProvider(DataProviderContext context) {
        super(Registries.BLOCK, context);
    }

    @Override
    public void addTags(HolderLookup.Provider provider) {
        this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.GRATED_HOPPER_BLOCK);
        this.tag(BlockTags.MINEABLE_WITH_AXE).add(ModBlocks.CHUTE_BLOCK, ModBlocks.DUCT_BLOCK);
        this.tag(ModTags.Blocks.DUCT_INPUTS_BLOCK_TAG)
                .add(BlockItemIds.HOPPER.block())
                .add(ModBlocks.DUCT_BLOCK, ModBlocks.GRATED_HOPPER_BLOCK, ModBlocks.CHUTE_BLOCK);
    }
}

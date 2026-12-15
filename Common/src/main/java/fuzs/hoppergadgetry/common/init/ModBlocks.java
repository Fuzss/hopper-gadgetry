package fuzs.hoppergadgetry.common.init;

import fuzs.hoppergadgetry.common.world.level.block.ChuteBlock;
import fuzs.hoppergadgetry.common.world.level.block.DuctBlock;
import fuzs.hoppergadgetry.common.world.level.block.GratedHopperBlock;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

public class ModBlocks {
    public static final Holder.Reference<Block> CHUTE_BLOCK = ModRegistry.REGISTRIES.registerBlock("chute",
            ChuteBlock::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F)
                    .sound(BlockSoundSets.WOOD)
                    .ignitedByLava()
                    .noOcclusion());
    public static final Holder.Reference<Block> DUCT_BLOCK = ModRegistry.REGISTRIES.registerBlock("duct",
            DuctBlock::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F)
                    .sound(BlockSoundSets.WOOD)
                    .ignitedByLava()
                    .noOcclusion());
    public static final Holder.Reference<Block> GRATED_HOPPER_BLOCK = ModRegistry.REGISTRIES.registerBlock(
            "grated_hopper",
            GratedHopperBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.HOPPER));

    public static void bootstrap() {
        // NO-OP
    }
}

package fuzs.hoppergadgetry.common.init;

import fuzs.hoppergadgetry.common.HopperGadgetry;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks {
        public static final TagKey<Block> DUCT_INPUTS_BLOCK_TAG = register("duct_inputs");

        private static TagKey<Block> register(String name) {
            return TagKey.create(Registries.BLOCK, HopperGadgetry.id(name));
        }
    }
}

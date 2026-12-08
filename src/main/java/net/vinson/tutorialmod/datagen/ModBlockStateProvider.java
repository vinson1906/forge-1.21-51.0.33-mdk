package net.vinson.tutorialmod.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;
import net.vinson.tutorialmod.TutorialMod;
import net.vinson.tutorialmod.block.ModBlocks;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, TutorialMod.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
            blockWidthItem(ModBlocks.ALEXANDRITE_BLOCK);
            blockWidthItem(ModBlocks.RAW_ALEXANDRITE_BLOCK);
            blockWidthItem(ModBlocks.ALEXANDRITE_DEEPSLATE_ORE);
            blockWidthItem(ModBlocks.ALEXANDRITE_ORE);
            blockWidthItem(ModBlocks.MAGIC_BLOCK);
    }

    private void blockWidthItem(RegistryObject<Block> blockRegistryObject){
        simpleBlockWithItem(blockRegistryObject.get(), cubeAll(blockRegistryObject.get()));
    }
}

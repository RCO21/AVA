package io.github.rco21.avatarmod.block;

import io.github.rco21.avatarmod.Avatarmod;
import io.github.rco21.avatarmod.item.ModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlocks {
public static final DeferredRegister.Blocks BLOCKS = 
        DeferredRegister.createBlocks(Avatarmod.MODID);
        //Important ones I can use, sound(SoundType.WhateverIwant),strenghth(.5f is dirt 50f is obsidian put a comma for explosive resist if it isnt the same number
        // example .strength(2f,3f)) other properties
        //.requiresCorrectToolForDrops()
        //.lightLevel(15) 15 is highest
        //.friction(0.98f) this is number for ice, probably wont use it but putting here anyways in case I do
        //.noOcclusion() this is used for transparent blocks, Ill have to look into it more dont fully get yet.
        //.ignitedByLava() pretty self explanitary lol

        public static final DeferredBlock<Block> PURPLEROSEWOOD_BLOCK = registerBlock("purple_rosewood_block",
                () -> new Block(BlockBehaviour.Properties.of()
        .strength(2f).sound(SoundType.WOOD).ignitedByLava()));

        public static final DeferredBlock<Block> PURPLEROSEWOODPLANK_BLOCK = registerBlock("purple_rosewood_plank",
                () -> new Block(BlockBehaviour.Properties.of() 
        .strength(2f,3f).sound(SoundType.WOOD).ignitedByLava()));

        private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
                DeferredBlock<T> toReturn = BLOCKS.register(name, block);
                registerBlockItem(name, toReturn);
                return toReturn;
        }

        private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
                ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties())); 
        }


        public static void register(IEventBus eventBus) {
                BLOCKS.register(eventBus);
        }

}
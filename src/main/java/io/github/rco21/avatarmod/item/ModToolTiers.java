package io.github.rco21.avatarmod.item;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;

public class ModToolTiers {
    public static final Tier METEORITE = new SimpleTier(
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
            1800,
            8.5f,
            3.5f,
            15,
            () -> Ingredient.of(ModItems.METEORITEINGOT.get())
    );
}
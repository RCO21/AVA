package io.github.rco21.avatarmod.item;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwordItem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = 
            DeferredRegister.create(BuiltInRegistries.ITEM, "avatarmod"); 

    public static final DeferredHolder<Item, Item> OSTRICHFEATHER = ITEMS.register("ostrichfeather",
            () -> new Item(new Item.Properties()));
//values for the food currently match steak for refrence
    public static final DeferredHolder<Item, Item> OSTRICHHORSEMEAT = ITEMS.register("ostrich_horse_meat",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.3f).build())));

    public static final DeferredHolder<Item, Item> OSTRICHHORSEMEATCOOKED = ITEMS.register("ostrich_horse_meat_cooked",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(8).saturationModifier(0.8f).build())));
   
            public static final DeferredHolder<Item, Item> METEORITE = ITEMS.register("meteorite",
            () -> new Item(new Item.Properties()));

            public static final DeferredHolder<Item, Item> METEORITEINGOT = ITEMS.register("meteorite_ingot",
            () -> new Item(new Item.Properties()));

            public static final DeferredHolder<Item, Item> GOLDENCOIN = ITEMS.register("golden_coin",
            () -> new Item(new Item.Properties()));
//This is diffrent because its the sword
            public static final DeferredHolder<Item, SwordItem> METEORITESWORD = ITEMS.register("meteorite_sword",
            () -> new SwordItem(ModToolTiers.METEORITE,
                new Item.Properties().attributes(SwordItem.createAttributes(ModToolTiers.METEORITE, 3, -2.2f))));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus); 
    }
}
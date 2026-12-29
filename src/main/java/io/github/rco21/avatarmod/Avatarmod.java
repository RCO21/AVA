package io.github.rco21.avatarmod;

import io.github.rco21.avatarmod.attachment.ModAttachments; //for the gui stuff 
import io.github.rco21.avatarmod.entity.ModEntities;
import io.github.rco21.avatarmod.entity.custom.OstrichHorseEntity;
import io.github.rco21.avatarmod.item.ModItems;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.fml.config.ModConfig;
import io.github.rco21.avatarmod.block.ModBlocks;

@Mod(Avatarmod.MODID)
public class Avatarmod {
    public static final String MODID = "avatarmod";

    public Avatarmod(IEventBus modEventBus, ModContainer modContainer) {
        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);

        //yada yada something about entites or whatevs
        ModEntities.register(modEventBus);

        // ts should give me my tab
        ModCreativeTabs.register(modEventBus); 
        // this should account for the bending
        ModAttachments.register(modEventBus);

        modEventBus.addListener(this::registerAttributes);
        modEventBus.addListener(this::registerSpawnPlacements);

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    public void registerSpawnPlacements(RegisterSpawnPlacementsEvent event) {
        event.register(
            ModEntities.OSTRICH_HORSE.get(),
            net.minecraft.world.entity.SpawnPlacementTypes.ON_GROUND,
            net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
            net.minecraft.world.entity.animal.Animal::checkAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.AND
        );
    }

    public void registerAttributes(EntityAttributeCreationEvent event) {
        event.put((EntityType<? extends LivingEntity>) ModEntities.OSTRICH_HORSE.get(), OstrichHorseEntity.createAttributes().build());
    }
}
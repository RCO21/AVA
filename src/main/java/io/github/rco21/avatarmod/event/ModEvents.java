package io.github.rco21.avatarmod.event;

import io.github.rco21.avatarmod.Avatarmod;
import io.github.rco21.avatarmod.attachment.ModAttachments;
import io.github.rco21.avatarmod.network.ModNetworking.OpenBendingGuiPayload;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.network.PacketDistributor;

//as long as player has no bending then give it to them, maybe change later if I want to make nonbenders a thing.
@EventBusSubscriber(modid = Avatarmod.MODID)
public class ModEvents {
    @SubscribeEvent
    public static void onPlayerJoin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer serverPlayer) {
            String bending = serverPlayer.getData(ModAttachments.BENDING_ELEMENT);
            if ("none".equals(bending)) {
                PacketDistributor.sendToPlayer(serverPlayer, new OpenBendingGuiPayload());
            }
        }
    }
}
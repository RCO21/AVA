package io.github.rco21.avatarmod.network;

import io.github.rco21.avatarmod.Avatarmod;
import io.github.rco21.avatarmod.attachment.ModAttachments;
import io.github.rco21.avatarmod.client.gui.BendingSelectScreen;
import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber(modid = Avatarmod.MODID)
public class ModNetworking {

    @SubscribeEvent
    public static void register(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("1");
        registrar.playToClient(OpenBendingGuiPayload.TYPE, OpenBendingGuiPayload.STREAM_CODEC, OpenBendingGuiPayload::handleClient);
        registrar.playToServer(SelectBendingPayload.TYPE, SelectBendingPayload.STREAM_CODEC, SelectBendingPayload::handleServer);
    }

    public record OpenBendingGuiPayload() implements CustomPacketPayload {
        public static final Type<OpenBendingGuiPayload> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(Avatarmod.MODID, "open_bending_gui"));
        public static final StreamCodec<ByteBuf, OpenBendingGuiPayload> STREAM_CODEC = StreamCodec.unit(new OpenBendingGuiPayload());

        @Override
        public Type<? extends CustomPacketPayload> type() { return TYPE; }

        public static void handleClient(OpenBendingGuiPayload payload, IPayloadContext context) {
            context.enqueueWork(() -> Minecraft.getInstance().setScreen(new BendingSelectScreen()));
        }
    }

    public record SelectBendingPayload(String element) implements CustomPacketPayload {
        public static final Type<SelectBendingPayload> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(Avatarmod.MODID, "select_bending"));
        public static final StreamCodec<ByteBuf, SelectBendingPayload> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.STRING_UTF8, SelectBendingPayload::element, SelectBendingPayload::new
        );

        @Override
        public Type<? extends CustomPacketPayload> type() { return TYPE; }

        public static void handleServer(SelectBendingPayload payload, IPayloadContext context) {
            context.enqueueWork(() -> {
                if (context.player() instanceof ServerPlayer serverPlayer) {
                    serverPlayer.setData(ModAttachments.BENDING_ELEMENT, payload.element());
                }
            });
        }
    }
}
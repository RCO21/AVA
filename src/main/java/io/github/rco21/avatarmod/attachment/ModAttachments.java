package io.github.rco21.avatarmod.attachment;

import com.mojang.serialization.Codec;
import io.github.rco21.avatarmod.Avatarmod;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public class ModAttachments {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES =
            DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, Avatarmod.MODID);

    //Just keeps it on none until the nonchallant player clicks something, do people actually read these?
    public static final Supplier<AttachmentType<String>> BENDING_ELEMENT = ATTACHMENT_TYPES.register(
            "bending_element",
            () -> AttachmentType.builder(() -> "none")
                    .serialize(Codec.STRING)
                    .copyOnDeath()
                    .build()
    );

    public static void register(IEventBus eventBus) {
        ATTACHMENT_TYPES.register(eventBus);
    }
}
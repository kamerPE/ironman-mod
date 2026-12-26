package com.example.ironman;

import com.example.ironman.data.ReactorState;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class ModAttachments {
    public static final DeferredRegister<AttachmentType<?>> TYPES =
            DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, IronManMod.MODID);

    // copyOnDeath(): реактор переживает смерть игрока
    public static final DeferredHolder<AttachmentType<?>, AttachmentType<ReactorState>> REACTOR =
            TYPES.register("reactor", () -> AttachmentType.builder(ReactorState::fresh)
                    .serialize(ReactorState.CODEC)
                    .copyOnDeath()
                    .build());
}

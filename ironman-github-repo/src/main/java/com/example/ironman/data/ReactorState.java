package com.example.ironman.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.item.ItemStack;

/**
 * Состояние реактора игрока.
 * slot      - сам реактор в отдельном слоте (пусто, если реактор снят)
 * tier      - уровень улучшения (0 = базовый нищебродский реактор)
 * idleTicks - сколько тиков прошло без улучшения
 * given     - выдан ли стартовый реактор при первом входе
 */
public record ReactorState(ItemStack slot, int tier, int idleTicks, boolean given) {

    public static final Codec<ReactorState> CODEC = RecordCodecBuilder.create(i -> i.group(
            ItemStack.OPTIONAL_CODEC.fieldOf("slot").forGetter(ReactorState::slot),
            Codec.INT.fieldOf("tier").forGetter(ReactorState::tier),
            Codec.INT.fieldOf("idleTicks").forGetter(ReactorState::idleTicks),
            Codec.BOOL.fieldOf("given").forGetter(ReactorState::given)
    ).apply(i, ReactorState::new));

    public static ReactorState fresh() {
        return new ReactorState(ItemStack.EMPTY, 0, 0, false);
    }

    public boolean hasReactor() {
        return !slot.isEmpty();
    }

    public ReactorState withSlot(ItemStack newSlot) {
        return new ReactorState(newSlot, tier, idleTicks, given);
    }

    public ReactorState tick() {
        return new ReactorState(slot, tier, idleTicks + 1, given);
    }

    public ReactorState upgraded(int newTier) {
        return new ReactorState(slot, newTier, 0, given);
    }

    public ReactorState markGiven() {
        return new ReactorState(slot, tier, idleTicks, true);
    }
}

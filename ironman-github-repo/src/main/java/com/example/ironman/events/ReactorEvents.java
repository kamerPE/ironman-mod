package com.example.ironman.events;

import com.example.ironman.ModAttachments;
import com.example.ironman.ModItems;
import com.example.ironman.data.ReactorState;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

public class ReactorEvents {

    private static final ResourceLocation NO_REACTOR_ID =
            ResourceLocation.fromNamespaceAndPath("ironman", "no_reactor");
    private static final double NO_REACTOR_HEALTH_PENALTY = -8.0; // 4 сердца
    private static final int DECAY_START_TICKS = 20 * 60 * 60 * 24 * 3; // 3 игровых дня
    private static final int DAMAGE_INTERVAL = 20 * 30;                  // урон раз в 30 сек

    @SubscribeEvent
    public void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;

        ReactorState state = player.getData(ModAttachments.REACTOR.get());
        if (!state.given()) {
            // Базовый реактор выдаётся один раз, в отдельный слот
            ItemStack base = new ItemStack(ModItems.ARC_REACTOR.get());
            player.setData(ModAttachments.REACTOR.get(), state.withSlot(base).markGiven());
        }
        applyNoReactorPenalty(player);
    }

    @SubscribeEvent
    public void onTick(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        if (player.tickCount % 20 != 0) return; // раз в секунду

        ReactorState state = player.getData(ModAttachments.REACTOR.get()).tick();
        player.setData(ModAttachments.REACTOR.get(), state);

        applyNoReactorPenalty(player);

        // Долгий простой без улучшения: периодический урон
        if (state.hasReactor() && state.idleTicks() > DECAY_START_TICKS
                && player.tickCount % DAMAGE_INTERVAL == 0) {
            player.hurt(player.damageSources().magic(), 1.0F);
        }
    }

    /** Без реактора в слоте у игрока снижается максимальное здоровье. */
    private static void applyNoReactorPenalty(ServerPlayer player) {
        AttributeInstance maxHealth = player.getAttribute(Attributes.MAX_HEALTH);
        if (maxHealth == null) return;

        boolean hasReactor = player.getData(ModAttachments.REACTOR.get()).hasReactor();
        if (hasReactor) {
            maxHealth.removeModifier(NO_REACTOR_ID);
        } else if (!maxHealth.hasModifier(NO_REACTOR_ID)) {
            maxHealth.addPermanentModifier(new AttributeModifier(
                    NO_REACTOR_ID, NO_REACTOR_HEALTH_PENALTY, AttributeModifier.Operation.ADD_VALUE));
        }
    }
}

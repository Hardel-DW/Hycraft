package dev.voxel.interaction;

import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.protocol.InteractionType;
import com.hypixel.hytale.server.core.entity.InteractionContext;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.modules.interaction.interaction.CooldownHandler;
import com.hypixel.hytale.server.core.modules.interaction.interaction.config.SimpleInstantInteraction;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import dev.voxel.gui.CraftingTableGui;

import javax.annotation.Nonnull;

public class CraftingTableInteraction extends SimpleInstantInteraction {

    public static final BuilderCodec<CraftingTableInteraction> CODEC = BuilderCodec.builder(CraftingTableInteraction.class, CraftingTableInteraction::new).build();

    @Override
    protected void firstRun(@Nonnull InteractionType type, @Nonnull InteractionContext context, @Nonnull CooldownHandler cooldownHandler) {
        Ref<EntityStore> ref = context.getEntity();
        var commandBuffer = context.getCommandBuffer();
        if (commandBuffer == null) return;

        Player player = commandBuffer.getComponent(ref, Player.getComponentType());
        if (player != null) {
            PlayerRef playerRef = commandBuffer.getComponent(ref, PlayerRef.getComponentType());
            if (playerRef != null) {
                player.getPageManager().openCustomPage(ref, commandBuffer.getStore(), new CraftingTableGui(playerRef));
            }
        }
    }
}

package dev.voxel.gui;

import com.hypixel.hytale.codec.Codec;
import com.hypixel.hytale.codec.KeyedCodec;
import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.protocol.packets.interface_.CustomPageLifetime;
import com.hypixel.hytale.protocol.packets.interface_.CustomUIEventBindingType;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.entity.entities.player.pages.InteractiveCustomUIPage;
import com.hypixel.hytale.server.core.ui.builder.EventData;
import com.hypixel.hytale.server.core.ui.builder.UICommandBuilder;
import com.hypixel.hytale.server.core.ui.builder.UIEventBuilder;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

import javax.annotation.Nonnull;

public class CraftingTableGui extends InteractiveCustomUIPage<CraftingTableGui.CraftingData> {

    public CraftingTableGui(@Nonnull PlayerRef playerRef) {
        super(playerRef, CustomPageLifetime.CanDismissOrCloseThroughInteraction, CraftingData.CODEC);
    }

    @Override
    public void build(@Nonnull Ref<EntityStore> ref, @Nonnull UICommandBuilder uiCommandBuilder, @Nonnull UIEventBuilder uiEventBuilder, @Nonnull Store<EntityStore> store) {
        uiCommandBuilder.append("Pages/Hycraft_CraftingTable.ui");
        // Event bindings will be added later when we implement slot interactions
    }

    @Override
    public void handleDataEvent(@Nonnull Ref<EntityStore> ref, @Nonnull Store<EntityStore> store, @Nonnull CraftingData data) {
        super.handleDataEvent(ref, store, data);

        var player = store.getComponent(ref, Player.getComponentType());

        if (data.slot != null) {
            // Handle slot click
            if (data.slot.equals("output")) {
                // TODO: Handle taking crafted item
            } else {
                int slotIndex = Integer.parseInt(data.slot);
                // TODO: Handle placing/removing item in crafting grid
            }

            // Update the GUI
            this.sendUpdate();
        }
    }

    public static class CraftingData {
        static final String KEY_SLOT = "Slot";

        public static final BuilderCodec<CraftingData> CODEC = BuilderCodec.<CraftingData>builder(CraftingData.class, CraftingData::new)
                .addField(new KeyedCodec<>(KEY_SLOT, Codec.STRING), (data, s) -> data.slot = s, data -> data.slot)
                .build();

        private String slot;
    }
}

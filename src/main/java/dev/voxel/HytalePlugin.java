package dev.voxel;

import com.hypixel.hytale.server.core.modules.interaction.interaction.config.Interaction;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import dev.voxel.interaction.CraftingTableInteraction;

import javax.annotation.Nonnull;

public class HytalePlugin extends JavaPlugin {

    public HytalePlugin(@Nonnull JavaPluginInit init) {
        super(init);
    }

    @Override
    protected void setup() {
        this.getCodecRegistry(Interaction.CODEC).register("Hycraft_CraftingTableInteraction", CraftingTableInteraction.class, CraftingTableInteraction.CODEC);
    }
}
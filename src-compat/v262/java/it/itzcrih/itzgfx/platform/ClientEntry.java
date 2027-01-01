package it.itzcrih.itzgfx.platform;

import it.itzcrih.itzgfx.ItzGfx;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

/** Fabric entry point: connects the game's render events to {@link ItzGfx}. */
public final class ClientEntry implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("itzgfx", "hud"), (g, delta) -> {
            Minecraft mc = Minecraft.getInstance();
            if (mc.gui.hud.isHidden() || !ItzGfx.hasHud()) return;
            McGfx gfx = new McGfx(g);
            try {
                ItzGfx.renderHud(gfx, Mc.guiWidth(), Mc.guiHeight());
            } finally {
                gfx.finish();
            }
        });
        LevelRenderEvents.END_MAIN.register(McWorld::render);
    }
}

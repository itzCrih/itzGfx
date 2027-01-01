package it.itzcrih.itzgfx.platform;

import it.itzcrih.itzgfx.ItzGfx;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.Minecraft;

/** Fabric entry point: connects the game's render events to {@link ItzGfx}. */
public final class ClientEntry implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HudRenderCallback.EVENT.register((g, delta) -> {
            Minecraft mc = Minecraft.getInstance();
            if (mc.options.hideGui || !ItzGfx.hasHud()) return;
            McGfx gfx = new McGfx(g);
            try {
                ItzGfx.renderHud(gfx, Mc.guiWidth(), Mc.guiHeight());
            } finally {
                gfx.finish();
            }
        });
        WorldRenderEvents.END_MAIN.register(McWorld::render);
    }
}

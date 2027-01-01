package it.itzcrih.itzgfx;

import it.itzcrih.itzgfx.gfx.BaseGfx;

/** Draws on the in-game HUD, every frame, while the HUD is visible. */
@FunctionalInterface
public interface HudRenderer {
    void render(BaseGfx g, int width, int height);
}

package it.itzcrih.itzgfx;

import it.itzcrih.itzgfx.world.World3D;

/** Draws in the world, every frame. */
@FunctionalInterface
public interface WorldRenderer {
    void render(World3D world);
}

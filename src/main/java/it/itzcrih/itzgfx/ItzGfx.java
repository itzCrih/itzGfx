package it.itzcrih.itzgfx;

import it.itzcrih.itzgfx.gfx.BaseGfx;
import it.itzcrih.itzgfx.gfx.Tex;
import it.itzcrih.itzgfx.platform.Mc;
import it.itzcrih.itzgfx.screen.UiScreen;
import it.itzcrih.itzgfx.world.World3D;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/** Entry point of the library: the same code works on every supported Minecraft version. */
public final class ItzGfx {
    private ItzGfx() {}

    private static final List<HudRenderer> HUD = new CopyOnWriteArrayList<>();
    private static final List<WorldRenderer> WORLD = new CopyOnWriteArrayList<>();
    private static volatile boolean worldSupported = true;

    public static void onHud(HudRenderer r) {
        HUD.add(r);
    }

    /** Has no effect where {@link #worldSupported()} is false. */
    public static void onWorld(WorldRenderer r) {
        WORLD.add(r);
    }

    /**
     * False on Minecraft 1.21.9, whose Fabric API has no world render event.
     * Read it after mod initialisation, for example the first time your HUD is drawn.
     */
    public static boolean worldSupported() {
        return worldSupported;
    }

    /** Opens a screen (main thread); closing it returns to the current one. */
    public static void open(UiScreen screen) {
        Mc.openScreen(screen);
    }

    /** Uploads ARGB pixels as a texture (main thread). Free it with {@link #release(Tex)}. */
    public static Tex upload(String name, int width, int height, int[] argb) {
        return Mc.upload(name, width, height, argb);
    }

    public static void release(Tex tex) {
        Mc.release(tex);
    }

    // ------------------------------------------------------------------ called by the platform layer

    public static boolean hasHud() {
        return !HUD.isEmpty();
    }

    public static void setWorldSupported(boolean supported) {
        worldSupported = supported;
    }

    public static void renderHud(BaseGfx g, int width, int height) {
        for (HudRenderer r : HUD) {
            g.push();
            try {
                r.render(g, width, height);
            } finally {
                g.finish();
                g.alpha = 1.0f;
            }
        }
    }

    public static void renderWorld(World3D world) {
        for (WorldRenderer r : WORLD) {
            world.push();
            try {
                r.render(world);
            } finally {
                world.pop();
            }
        }
    }
}

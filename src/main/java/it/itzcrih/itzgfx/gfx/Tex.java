package it.itzcrih.itzgfx.gfx;

/**
 * A texture that can be drawn. {@code path} is a resource location ("mymod:textures/gui/logo.png") or
 * the id of a texture uploaded at runtime; {@code handle} is filled in by the platform layer.
 */
public final class Tex {
    public final String path;
    public final int width;
    public final int height;
    /** Platform-side cache, do not touch. */
    public Object handle;

    public Tex(String path, int width, int height) {
        this.path = path;
        this.width = width;
        this.height = height;
    }

    private static Tex shape(String name, int w, int h) {
        return new Tex("itzgfx:textures/gui/" + name + ".png", w, h);
    }

    // shapes used by Draw (white, linear filtered)
    public static final Tex CIRCLE = shape("circle", 128, 128);
    public static final Tex RING_THIN = shape("ring_thin", 128, 128);
    public static final Tex RING = shape("ring", 128, 128);
    public static final Tex RING_THICK = shape("ring_thick", 128, 128);
    public static final Tex SHADOW = shape("shadow", 128, 128);
    public static final Tex GLOW = shape("glow", 128, 128);
    public static final Tex RAMP = shape("ramp", 256, 4);
}

package it.itzcrih.itzgfx.gfx;

/** A font: Minecraft's own, or one from a resource pack / mod (assets/&lt;namespace&gt;/font/&lt;path&gt;.json). */
public final class UiFont {
    public static final UiFont MINECRAFT = new UiFont("minecraft", "default");

    public final String namespace;
    public final String path;
    /** Platform-side cache, do not touch. */
    public Object handle;

    /** Create each font once and keep it in a constant. */
    public UiFont(String namespace, String path) {
        this.namespace = namespace;
        this.path = path;
    }

    public boolean isVanilla() {
        return "minecraft".equals(namespace) && "default".equals(path);
    }
}

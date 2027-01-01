package it.itzcrih.itzgfx.screen;

import it.itzcrih.itzgfx.gfx.BaseGfx;
import it.itzcrih.itzgfx.platform.Mc;

/**
 * A full screen written against {@link BaseGfx}; open it with {@code ItzGfx.open(screen)}.
 * Key codes are GLFW numbers on every version. On 26.3, which reports SDL codes, only Escape, Enter,
 * Tab, Backspace, Delete, Left, Right, Home, End, Space, A, C and V are translated.
 */
public abstract class UiScreen {
    public static final int KEY_ESCAPE = 256;

    public int width, height;
    /** The Minecraft screen to return to (opaque, owned by the platform layer). */
    public Object parent;
    private boolean closing;
    private long closeAt;

    /** Called when the screen opens and whenever the window is resized. */
    public void init(int w, int h) {
        this.width = w;
        this.height = h;
    }

    /** Called by the platform layer once per frame. */
    public final void renderFrame(BaseGfx g, float mouseX, float mouseY) {
        render(g, mouseX, mouseY);
        if (closing && System.currentTimeMillis() - closeAt >= closeDurationMs()) {
            closing = false;
            Mc.closeScreen(this);
        }
    }

    protected abstract void render(BaseGfx g, float mouseX, float mouseY);

    /** Length of the closing animation; 0 closes at the next frame. */
    protected long closeDurationMs() {
        return 0L;
    }

    /** 0..1 progress of the closing animation (1 = fully closed). */
    protected final float closingProgress() {
        if (!closing) return 0;
        return Math.min(1, (System.currentTimeMillis() - closeAt) / (float) Math.max(1, closeDurationMs()));
    }

    /** Starts the closing animation; the screen is closed when it ends. */
    public final void requestClose() {
        if (closing) return;
        closing = true;
        closeAt = System.currentTimeMillis();
        onClosing();
    }

    protected void onClosing() {}

    public void tick() {}

    public void removed() {}

    public boolean pausesGame() {
        return false;
    }

    // ------------------------------------------------------------------ input; return true when handled

    public boolean mouseClicked(double x, double y, int button) {
        return false;
    }

    public boolean mouseReleased(double x, double y, int button) {
        return false;
    }

    public boolean mouseDragged(double x, double y, int button, double dx, double dy) {
        return false;
    }

    public boolean mouseScrolled(double x, double y, double amount) {
        return false;
    }

    /** Closes on Escape by default. */
    public boolean keyPressed(int key, int scan, int mods) {
        if (key != KEY_ESCAPE) return false;
        requestClose();
        return true;
    }

    public boolean charTyped(char c, int mods) {
        return false;
    }
}

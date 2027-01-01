package example;

import it.itzcrih.itzgfx.ItzGfx;
import it.itzcrih.itzgfx.gfx.BaseGfx;
import it.itzcrih.itzgfx.gfx.Col;
import it.itzcrih.itzgfx.gfx.Draw;
import it.itzcrih.itzgfx.gfx.UiFont;
import it.itzcrih.itzgfx.screen.UiScreen;
import net.fabricmc.api.ClientModInitializer;

public final class ExampleMod implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        // a rounded card in the top-left corner of the HUD
        ItzGfx.onHud((g, width, height) -> {
            Draw.shadow(g, 8, 8, 110, 24, 6, 0.4f);
            Draw.round(g, 8, 8, 110, 24, 6, Col.a(0x15171C, 0.9f));
            Draw.textMid(g, "Hello from itzGfx", 16, 20, 1.0f, 0xFFFFFFFF, UiFont.MINECRAFT, false);
        });
    }

    /** Open it with {@code ItzGfx.open(new HelloScreen())}. */
    public static final class HelloScreen extends UiScreen {
        @Override
        protected void render(BaseGfx g, float mouseX, float mouseY) {
            g.fill(0, 0, width, height, 0xA0000000);
            Draw.circle(g, mouseX, mouseY, 6, 0xFF7C5CFF);
            Draw.textCentered(g, "Press Esc to close", width / 2f, height / 2f, 2.0f, 0xFFFFFFFF, UiFont.MINECRAFT, true);
        }
    }
}

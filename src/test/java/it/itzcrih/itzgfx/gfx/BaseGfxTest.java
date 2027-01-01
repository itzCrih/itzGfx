package it.itzcrih.itzgfx.gfx;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class BaseGfxTest {
    /** Records the active clip and the platform push / pop balance. */
    private static final class FakeGfx extends BaseGfx {
        int depth;
        int[] clip;

        protected void pushImpl() { depth++; }
        protected void popImpl() { depth--; }
        protected void translateImpl(float x, float y) {}
        protected void scaleImpl(float x, float y) {}
        protected void rotateImpl(float radians) {}
        protected void applyScissor(int x0, int y0, int x1, int y1) { clip = new int[]{x0, y0, x1, y1}; }
        protected void clearScissor() { clip = null; }
        public void fill(float x, float y, float w, float h, int argb) {}
        public void gradientV(float x, float y, float w, float h, int top, int bottom) {}
        public void blit(Tex t, float x, float y, float w, float h, float u0, float v0, float u1, float v1, int argb) {}
        public void text(String s, float x, float y, int argb, UiFont f, boolean shadow) {}
        public float width(String s, UiFont f) { return s.length() * 6; }
        public void layer() {}
    }

    private final FakeGfx g = new FakeGfx();

    private void assertClip(int... expected) {
        assertArrayEquals(expected, g.clip, () -> Arrays.toString(g.clip));
    }

    @Test
    void clipsFollowTheTransform() {
        g.translate(10, 20);
        g.scale(2, 2);
        g.scissor(1, 1, 5, 5);
        assertClip(12, 22, 22, 32);
    }

    @Test
    void nestedClipsIntersectAndRestore() {
        g.scissor(0, 0, 50, 50);
        g.scissor(40, 40, 50, 50);
        assertClip(40, 40, 50, 50);
        assertTrue(g.inClip(45, 45));
        assertFalse(g.inClip(10, 10));
        g.endScissor();
        assertClip(0, 0, 50, 50);
        g.endScissor();
        assertNull(g.clip);
    }

    @Test
    void popRestoresLocalCoordinates() {
        g.push();
        g.translate(10, 0);
        g.scale(2, 1);
        assertEquals(5, g.localX(20), 1e-4);
        g.pop();
        assertEquals(20, g.localX(20), 1e-4);
    }

    @Test
    void finishCleansUpLeaks() {
        g.push();
        g.push();
        g.scissor(0, 0, 5, 5);
        g.finish();
        assertEquals(0, g.depth);
        assertNull(g.clip);
    }

    @Test
    void textHelpers() {
        assertEquals("abcdefgh", Draw.ellipsize(g, "abcdefgh", 48, 1, UiFont.MINECRAFT));
        assertEquals("abc…", Draw.ellipsize(g, "abcdefgh", 24, 1, UiFont.MINECRAFT));
        assertEquals(Arrays.asList("aa bb", "cc"), Draw.wrap(g, "aa bb cc", 30, 1, UiFont.MINECRAFT));
    }

    @Test
    void colours() {
        assertEquals(0xFF7F7F7F & 0xFF000000, Col.mix(0xFF000000, 0xFFFFFFFF, 0.5f) & 0xFF000000);
        assertEquals(0xFFAABBCC, 0xFF000000 | Col.parseHex("#ABC"));
        assertEquals(-1, Col.parseHex("nope"));
    }
}

# itzGfx

One drawing, HUD and screen API for Fabric client mods. Write your UI once, build it for 29 Minecraft versions, from 1.19 to 26.3.

Minecraft's rendering code changes in almost every release (`PoseStack`, `GuiGraphics`, `GuiGraphicsExtractor`, input events, fonts, textures). itzGfx hides those changes behind a small API. It was extracted from [eSpoty](https://github.com/itzCrih/eSpoty).

## What you get
- **HUD:** `ItzGfx.onHud(...)`
- **Screens:** extend `UiScreen`, open it with `ItzGfx.open(...)`; mouse, keyboard and closing animation included
- **Drawing:** sub-pixel rectangles, gradients, textures, text, nested clipping (`Gfx`), plus rounded rectangles, outlines, shadows, glows, arcs, ellipsis and wrapping (`Draw`)
- **World:** text and glowing quads in 3D with `ItzGfx.onWorld(...)`
- **Runtime textures:** `ItzGfx.upload(...)`

## Example
```java
ItzGfx.onHud((g, width, height) -> {
    Draw.shadow(g, 8, 8, 110, 24, 6, 0.4f);
    Draw.round(g, 8, 8, 110, 24, 6, Col.a(0x15171C, 0.9f));
    Draw.textMid(g, "Hello from itzGfx", 16, 20, 1.0f, 0xFFFFFFFF, UiFont.MINECRAFT, false);
});
```
The full example, with a screen, is in [ExampleMod.java](src/example/java/example/ExampleMod.java). It is compiled on every supported version.

## Use it in your mod
There is no public Maven repository yet: build the version you need and install it locally.
```
./gradlew publishToMavenLocal -Pmc=1.21.11
```
Then, in your mod (Fabric API is required):
```groovy
repositories { mavenLocal() }

dependencies {
    // Minecraft 1.19 - 1.21.11
    modImplementation include("it.itzcrih:itzgfx:0.1.0+mc1.21.11")
    // Minecraft 26.x
    // implementation include("it.itzcrih:itzgfx:0.1.0+mc26.3")
}
```

## Limits
- Tested in game on 1.21.11 so far. Every other version compiles and passes the unit tests, but has not been checked in game yet.
- Client side only.
- Minecraft 1.21.9 has no world render event in Fabric API: `ItzGfx.worldSupported()` is false there.
- On 26.3 only the most common keys are translated, see `UiScreen`.
- This is a 0.x release: the API can still change.

## License
[MIT](LICENSE)

# Aura

A standalone Fabric client mod for Minecraft Java 1.21.11.

## Features
- A colored particle aura orbiting around your own player.
- In-game GUI opened with the **G** key.
- Preset colors plus a custom HEX color field.
- Enable/disable toggle and persistent settings.
- Lightweight client-side rendering; no server installation required.

## Build
Use Java 21 and run `gradle build`. The mod JAR is in `build/libs/`.

## Notes
This is a client-side visual effect. Other players do not automatically see your aura unless they also run a compatible mod and a future synchronization feature is added.


Build verification: Java 21 / Fabric 1.21.11.

Particle API compatibility fix applied for Fabric 1.21.11.

Using the public particle spawn overload compatible with 1.21.11.

Particle spawning now uses MinecraftClient particle manager.

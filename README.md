# AlienVoice

Fabric mod project for Minecraft Java 1.21.11.

## Features implemented in source
- Simple Voice Chat client microphone activity detection (audio levels only; no recording or storage).
- Local speaking state with a short release delay to reduce mouth flicker.
- Client-to-server speaking-state packets.
- Server-authoritative player identity: the server uses the sender's actual player entity ID.
- Server broadcast so other modded clients receive the speaking state.
- Heartbeats and server/client timeouts to recover from lost stop packets and disconnects.

## In progress
- The custom 3D alien player model and mouth geometry/animation are not yet implemented.
- In-game multiplayer verification is still required.

## Requirements
- Minecraft Java 1.21.11
- Fabric Loader and Fabric API
- Simple Voice Chat for Fabric, matching Minecraft 1.21.11
- Java 21 to build

## Build
Run `gradle build`; the JAR is written to `build/libs/`.

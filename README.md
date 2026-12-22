# AlienVoice

Fabric mod for Minecraft Java 1.21.11.

## Implemented
- Alien-style green 3D overlay on player head, torso, arms and legs.
- Large alien head with black eyes.
- Mouth switches between closed and open geometry using Simple Voice Chat microphone activity.
- Speaking state is sent to the server and broadcast to all modded clients.
- Server uses the authenticated sender's entity ID; clients cannot choose another player's identity.
- Heartbeats and timeouts recover from lost stop packets and disconnects.
- Microphone samples are analyzed only for activity level; audio is not recorded or stored.

## Requirements
- Minecraft Java 1.21.11
- Fabric Loader and Fabric API
- Simple Voice Chat for Fabric, matching Minecraft 1.21.11
- Java 21 to build

## Build
Run `gradle build`; the JAR is written to `build/libs/`.

## Verification status
The networking source has compiled successfully in GitHub Actions. The player-renderer feature is now added and must pass the next build and an in-game visual test before this project can be called fully verified.

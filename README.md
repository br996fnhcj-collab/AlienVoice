# AlienVoice

A Fabric mod project for Minecraft Java 1.21.11.

## Goal

Alien-style player appearance with a mouth that animates while the player speaks through Simple Voice Chat. The intended final behavior includes synchronized speaking states so other players can see the animation too.

## Development status

This repository currently contains the Fabric/Loom project setup and the Simple Voice Chat API microphone-level detector. The 3D alien player renderer, network synchronization, and final in-game verification are still in development. Do not treat the current source snapshot as a finished playable mod.

## Requirements

- Minecraft Java 1.21.11
- Fabric Loader
- Fabric API
- Simple Voice Chat for Fabric (matching Minecraft version)
- Java 21 for building

## Build

Run `gradle build`. The mod JAR will be created in `build/libs/`.

## Notes

The voice activity detector measures the raw microphone frame level locally. It does not record or store microphone audio.

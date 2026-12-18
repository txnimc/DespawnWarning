# Despawn Warning

Dropped items flash before they despawn, faster as the time runs out.

- From 30 seconds left an item blinks slowly, from 20 seconds faster, and from 10 seconds fastest.
- With the mod on the server too (and always in singleplayer), the flashing follows the server's real timer,
  including items that were lying there before you arrived and custom item lifespans on Forge and NeoForge.
- On a server without it, the client estimates from when it first saw the item (vanilla 5 minutes, configurable).
  Players without the mod can still join a server that has it.
- Everything is in `config/despawnwarning-client.toml` (TxniLib): on/off, when each stage starts, how fast each blinks.

Built from one source tree for Fabric, NeoForge and Forge across Minecraft versions with
[Stonecutter](https://stonecutter.kikugie.dev/). See
`dev/playtest/README.md` for the automated playtests.

| Minecraft | Loaders |
|---|---|
| 26.4.1 | Fabric, NeoForge |
| 26.1.2 | Fabric, NeoForge |
| 1.21.1 | Fabric, NeoForge |
| 1.20.1 | Fabric, Forge |

## Building

Needs JDK 25 for Gradle (other JDKs are downloaded as needed).

```
./gradlew dist          # all jars into dist/
./gradlew :26.4.1-fabric:runClient
```

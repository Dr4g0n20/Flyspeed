# FlySpeed

A lightweight Spigot plugin for Minecraft 1.12.2. It runs entirely server-side and requires no client-side mod, including for Eaglercraft players.

## Commands

| Command | Description |
| --- | --- |
| `/fspeed` | Shows your current flying speed. |
| `/fspeed <speed>` | Sets your own flying speed. |
| `/fspeed <speed> <player>` | Sets an online player's flying speed. |

Speed values range from `0.0` to `1.0`. Bukkit's normal default flying speed is `0.1`.

## Permissions

| Permission | Default | Description |
| --- | --- | --- |
| `flyspeed.use` | Everyone | View and change your own flying speed. |
| `flyspeed.others` | Operators | Change another player's flying speed. |

## Build

The GitHub Actions workflow builds the plugin with Maven and uploads `FlySpeed.jar` as an artifact.

## Compatibility

- Minecraft / Spigot 1.12.2
- Java 8
- No runtime dependencies

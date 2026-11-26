# No Repair Penalty (Fabric, Minecraft 1.21.11)

Repairing an item with its repair material (e.g. diamonds on a diamond pickaxe) in an anvil
no longer raises its prior-work penalty (`minecraft:repair_cost`). All other anvil behavior is vanilla.

## Build
Requires JDK 21.

1. Gradle wrapper jar: binary files can't be shipped in text, so generate it once.
   With any Gradle 8.x installed: `gradle wrapper --gradle-version 8.14.3`
   (or copy `gradle/wrapper/gradle-wrapper.jar` from any Fabric project).
2. `./gradlew build`   (Windows: `gradlew.bat build`)

Output: `build/libs/no-repair-penalty-1.0.0.jar` (ignore the `-sources` jar).

## Install
Drop the jar in `mods/` with Fabric Loader >= 0.18.4 on Minecraft 1.21.11.
Server-side is sufficient; clients do not need it. Fabric API is not required.
For singleplayer, install it in the client (the integrated server is the "server").

## Behavior notes
- "Repair" = the right slot holds the left item's repair material and durability is restored.
  Renaming in the same operation is still a repair (no penalty increase).
- Combining two damaged tools, enchanted books, and rename-only stay fully vanilla.

## GitHub Actions
`.github/workflows/build.yml` builds on every push/PR using Gradle 8.14.3 (no wrapper jar needed).
Download the jar from the run's **Artifacts** section (Actions tab).

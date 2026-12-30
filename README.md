# Totem Bar (UNOFFICIAL)

Build with Gradle 8.14.3 and JDK 21 using `gradle build`. Java 17 target. Run `gradle hudTest` for the HUD checks.

Initial 1.20.1 backport. Passed HUD layout and count tests plus client callback registration without optional dependencies. In-game rendering and the optional settings screen remain untested.

Check your totem supply without opening your inventory. In Full mode, bright icons represent held totems and dark icons show reserves. In stock only mode excludes held totems and fills the row with reserves.

The row moves up for the air meter and extra mount health rows. It hides in Creative and Spectator mode and when the HUD is hidden.

Install Fabric API and Fabric Loader 0.16.14 or later on your Minecraft 1.20.1 client with Java 17. Use Mod Menu with Cloth Config for the settings screen or edit config/totem-bar.json while the game is closed.

This unofficial backport of Totem Bar 1.0.2 by Yomna fixes the reserve count when you have more than ten totems. Distributed under LGPL-3.0-only as listed in the original Fabric metadata and on Modrinth.

Original project: https://modrinth.com/mod/totem-bar

Backport source: https://github.com/JustHari01/Totem-Bar-1.20.1-Fabric-Backport

AI tools assisted with porting, testing, icon preparation and documentation.

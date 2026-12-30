# Ender Relay (UNOFFICIAL) for Fabric 1.21.1

**Use in The End. A charged relay explodes when activated outside The End.**

Put obsidian in the four corners of a crafting table and popped chorus fruit on the four edges. Leave the center empty or insert a compass linked to a lodestone in The End. You can also use a linked compass directly on an unlinked relay. Leave space around the destination. Charge the relay with one End Crystal and interact again to travel.

## Setup

Java 21, Fabric Loader 0.16.14 or newer and Fabric API on both sides. Build with Gradle 8.14.3 and JDK 21 using gradle build.

## Changes and tests

Ported compass data, custom crafting, block interaction, advancements and block storage to 1.21.1. Unchanged link states no longer trigger repeated block updates. A pending compass return now survives a restart after the lodestone breaks.

Dedicated server checks verified compass insertion, crystal loading and consumption, arrival by the lodestone, advancement and persistence of the pending return flag. A test bot logged a packet decoding warning. A vanilla Crafter produced an unbound relay with an empty center and preserved the target coordinates with an End lodestone compass. It rejected regular compasses and Overworld lodestone compasses. A charged relay exploded when activated in the Overworld. Client visuals and audio playback remain untested.

Based on [Ender Relay by CrownSheep](https://github.com/CrownSheep/Ender-Relay-Multiloader/tree/4e28ff38f124cf632e091fd936d64b9fb813aa48/versions/1.20.1). MIT as declared in fabric.mod.json and the original CurseForge listing. The standard MIT notice is provided in LICENSE. The port icon uses the charged block textures.

AI tools assisted with porting, testing, icon preparation and documentation.

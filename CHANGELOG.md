# Changelog

## 1.2.8 - 2026-12-17
- Port to 26.4
- Bundled Mortaar library with the mod
  - Mortaar is a library mod that will be used to aid in mod development and reduce code duplication
  - As a player, you will not see any difference, apart from an additional mod in the mod menu

## 1.2.8 - 2026-10-12
- [NeoForge] Compatibility with NeoForge 26.3.0.76+
- +Hotfix - reuploaded with correct version

## 1.2.7 - 2026-09-22
- Player-made Iron Golems no longer counted as witnesses
- Updated icon

## 1.2.6 - 2026-09-21
- Added Taverns from `Dungeons and Taverns` mod to protected structures tag.

## 1.2.5 - 26.2 - 2026-07-30
- Port to 26.2.

## 1.2.5 - 2026-07-30
- Looting an Item Frame is now a crime.

## 1.2.4 - 2026-06-12
- [NeoForge] Support for 26.2 NeoForge.

## 1.2.3.1 - 2026-05-05
- [Fabric] Use fabric block breaking event to be more compatible with other mods. 

## 1.2.3 - 26.1.1 - 2026-04-13
- Port to 26.1

## 1.2.3 - 1.21.11 - 2026-02-23
- Port to 1.21.11.

## 1.2.3 - 1.21.10 - 2026-02-23
- Port to 1.21.10.

## 1.2.3 - 1.21.8 - 2026-02-23
- Port to 1.21.8.

## 1.2.3 - 1.21.5 - 2026-02-23
- Port to 1.21.5.

## 1.2.3.1 - 2026-02-21
- Added ja_jp localization
- [Fabric] Fixed launch dependencies 

## 1.2.3 - 1.21.4 - 2026-02-21
- Port to 1.21.4.
- Added `crime.show_message` config option.
- Renamed stats `Times Caught Committing <severity> Thefts in a Village` to `Caught Committing <severity> Crimes`.

## 1.2.2 - 2025-08-13
- Added `ChoiceTheorem's Overhauled Village` villages to `#thief:protected` tag.

## 1.2.1 - 2025-08-04
- Updated zh_cn translation (LogicWheat).

## 1.2.0 - 2025-07-22
- Added hidden advancement when village guard attacks due to low reputation or witnessing a crime.
- Added several KubeJS server events:
  - `ThiefEvents.crimeCommited` - fired when a player would be punished for the crime.
  - `ThiefEvents.giftGiven` - fired when player gives a gift to the villager.
  - `ThiefEvents.reputationLevelChanged` - fired when villager reputation level with entity is changed (includes vanilla reputation changes as well, such as hitting a villager).

## 1.1.1 - 2025-05-31
- Added support for structures that were modified by Lithostitched (thanks 'murphy-slaw').
  - Fixes `#thief:protected` structures not being detected properly with some mods.

## 1.1.0 - 2025-05-29
- Added killing crimes.
  - Controlled by `#thief:killing_protected/<level>` entity-type tag.
  - By default, medium crime is commited when killing animals that are usually found in villages (Horses, Cows, Pigs, Chicken, Cats, etc).
  - Villagers are not included, as they are handled by vanilla already.
- Added ability to show villager reputation tooltip without holding a gift item (client config option). 
- Fixed villager reputation tooltip rendering when gui is hidden. 

## 1.0.1 - 2025-05-24
- Guard witnesses (Iron Golem, etc) will emit angry particles when crime is witnessed.

## 1.0.0 - 2025-05-10
- Release
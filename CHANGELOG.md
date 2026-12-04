<!-- Keep a Changelog guide -> https://keepachangelog.com -->

# starwars-progress-bar Changelog

## [Unreleased]

### Added

- Progress bar width slider in the settings preview to test and preview narrow progress bars

### Fixed

- Double-bladed lightsabers with both blades selected no longer leave an empty gap in the middle when their icon is too large to display; they now render as a forward blade without hilt
- Lone backward lightsaber blades (no forward blade in the selected variant) no longer sit at the right edge of the progress bar when their icon is not shown; they now render as forward blades
- Fix hilt minimum display width

## [3.1.0] - 2026-12-01

### Added

- Variants for Jar'Kai and Double-bladed lightsabers
- Lightsaber hilt variants for Asajj Ventress, Inquisitors and Pong Krell
- Sith lightsabers of Dark Rey, Eleventh Brother, Fourth Sister, Seventh Sister and Third Sister
- Jedi lightsabers of Adi Gallia, Agen Kolar, Bultar Swan, Burryaga, Cal Kestis, Cere Junda, Eeth Koth, Eno Cordova, Even Piell, Jaro Tapal, Oppo Rancisis, Saesee Tiin, Stass Allie and Tenel Ka Djo

### Fixed

- Random, not displayed selection no longer gets stuck on the missing vehicle placeholder after changing which vehicles or lightsabers are enabled in settings

## [3.0.1] - 2026-11-09

### Fixed

- Migration of selected selector

## [3.0.0] - 2026-11-08

### Added

- Gauntlet starfighter to mandalorians
- Darth Maul's Nightbrother to scoundrels
- Option to configure different entity types (only vehicles / only lightsabers / all) for determinate and indeterminate progress bars

### Changed

- BREAKING: Updated supported IDEA versions to 2026.2+ (pluginSinceBuild raised from 242 → 262, platform version now 2026.2)

### Fixed

- Plugin update notification is only shown when the plugin has actually been updated (previously it also appeared on fresh installs, because the stored version was never tracked)

## [2.1.0] - 2025-05-14

### Added

- Jedi lightsabers of Aayla Secura, Asajj Ventress, Avar Kriss, Barriss Offee, Depa Billaba, Ezra Bridger, Jocasta Nu,
  Kanan Jarrus, Ki-Adi Mundi, Kit Fisto, Ky Narec, Leia Organa, Luminara Unduli, Plo Koon, Rey, Shaak Ti, Stellan Gios
  and Tera Sinube
- Sith lightsabers of Inquisitors (Grand Inquisitor, First Brother, Second Sister, Fifth Brother, Eighth Brother, Ninth Sister) and
  Darth Maul
- Taron Malicos' lightsabers
- Baylan Skoll's lightsaber and Shin Hati's lightsaber
- Sabine Wren's lightsaber

## [2.0.0] - 2025-04-06

### Added

- Lightsaber progress bar
- Jedi Lightsabers of Ahsoka Tano, Anakin Skywalker, Luke Skywalker, Obi-Wan Kenobi, Pong Krell, Qui-Gon Jinn, Quinlan
  Vos and Yoda
- Sith Lightsabers of Asajj Ventress, Darth Maul, Darth Sidious, Darth Tyranus, Darth Vader and Savage Opress
- Ahsoka Tano's white lightsabers

### Changed

- BREAKING: Updated to Java 21
- BREAKING: Updated supported IDEA versions to 2024.2+
- Renamed some settings to match new progress bar design

### Fixed

- Corrected German translation of TIE Striker
- Display of apostrophes

## [1.12.0] - 2024-09-17

### Added

- New faction Sith Empire
- Harrower-class dreadnought to Sith Empire
- Selection of language in settings

## [1.11.2] - 2024-01-27

### Fixed

- Load progress bar on IDE startup

## [1.11.1] - 2023-08-03

### Fixed

- Exception due to an unspecified display name

## [1.11.0] - 2023-07-24

### Added

- Imperial transport and TIE Brute to Galactic Empire
- Sphyrna-class Hammerhead corvette to Rebel Alliance
- Marauder to Galactic Republic

### Changed

- Replaced call to deprecated IconManager API

## [1.10.0] - 2023-04-21

### Added

- Different selection modes for vehicles (inorder, reverse order (faction, vehicle names), all random, random vehicles
  that were not displayed)
- Razor Crest to Mandalorians
- AT-TE and LAAT/c to Galactic Republic
- AT-DP, AT-DP Arc Cannon Prototype and Class four container transport to Galactic Empire
- Profundity and Saw Gerrera's LAAT/i to Rebel Alliance
- T-6 Shuttle to Jedi

### Changed

- Updated AT-ACT, Interdictor-class Star Destroyer, Mining Guild TIE Fighter, Phoenix Nest, Quasar Fire-class cruiser
  carrier, T-65 X-Wing starfighter and U-Wing

### Fixed

- Progress bar color of LAAT/i

## [1.9.0] - 2023-03-13

### Added

- Arquitens-class command cruiser and Cantwell-class Arrestor Cruiser to Galactic Empire
- Arquitens-class light cruiser, Haven-class medical station and IPV-2C Stealth Corvette to Galactic Republic
- New factions: Mandalorians and New Republic
- Starhawk-class Battleship to New Republic
- Stinger Mantis to Jedi
- Din Djarin's N-1 starfighter to Mandalorians

### Fixed

- Sort vehicles alphabetically by their name in settings without case sensitivity

## [1.8.0] - 2023-01-25

### Added

- Translations for spanish
- Option to draw solid progress bar
- Option to hide/display vehicle in progress bar
- Option to draw only the silhouette of a vehicle
- Option to change vehicle automatically after a predefined number of passes for indeterminate progress bars
- Eta-class Shuttle to Jedi faction
- CSS-1 Corellian Star Shuttle, High-Altitude Entry Transport-221 and Oevvaor Jet Catamaran to Galactic Republic
- Count Dooku's Flitknot Speeder Bike, Droch-class boarding ship, Flitknot Speeder Bike and Octuptarra tri-droid to CIS
- Starkiller Base, Supremacy and TIE Silencer to First Order
- Quasar Fire-class cruiser carrier to Galactic Empire
- Phoenix Nest to Rebel Alliance

### Changed

- Change color of progressbar for Azure Angel from red to blue
- Update TIE Baron

## [1.7.0] - 2022-12-21

### Added

- Core ship, OG-9 homing spider droid and NR-N99 Persuader-class droid enforcer to CIS
- AT-ST and TIE Reaper to Galactic Empire
- Khetanna to Scoundrels

### Changed

- Reworked Vulture Droid of Trade Federation and CIS

## [1.6.0] - 2022-11-12

### Added

- Ghost, Phantom, Phantom II and Prototype B6 to Rebel Alliance faction
- Aldar Beedo's, Ark "Bumpy" Roose's, Clegg Holdfast's, Dud Bolt's, Ebe Endocott's, Mawhonic's, Neva Kee's, Ody
  Mandrell's and Ratts Tyerell's podracers
- Platoon Attack Craft and Punworcca 116-class interstellar sloop to CIS faction
- AT-ACT, Victory I-class Star Destroyer, Onager-class Star Destroyer and TIE Striker to Galactic Empire faction
- Barriss Offee's, Kit Fisto's, Luminara Unduli's, Mace Windu's and Saesee Tiin's Delta-7b to Jedi faction
- Acushnet and Last Chance to Scoundrels faction

### Changed

- Corrected progressbar color for A-Wing, Boba Fett's Slave One, Jango Fett's Slave One, Nebulon-B Frigate, Obi-Wan
  Kenobi's Delta-7 Aethersprite, Soulless One, TIE Advanced x1, TIE Avenger, TIE Bomber, TIE Fighter and TIE Interceptor
- Reworked Darth Vader's TIE Advanced X1

### Fixed

- Vertical position of Mars Guo's and Wan Sandage's podracers

## [1.5.0] - 2022-10-22

### Added

- BTL-B Y-Wing and Captain Rex's BTL-B Y-Wing to Galactic Republic faction
- Mining Guild TIE fighter to Galactic Empire faction
- Podracers of Ben Quadinaros, Boles Roor, Elan Mak, Gasgano, Mars Guo, Teemto Pagalies and Wan Sandage

### Changed

- Updated to Java 17
- Updated AT-AT
- Renamed Smugglers faction to Scoundrels
- Updated supported IDEA versions to 2022.2+

## [1.4.0] - 2022-09-24

### Added

- Darth Maul's Scimitar, Sheathipede-class, Sheathipede-class type B and Maxillipede-class shuttles to CIS faction
- Acclamator-II-class assault ship and Infantry Support Platform to Galactic Republic faction
- Adi Gallia's Delta-7b and Praxis Mk I turbo speeder to Jedi Order faction
- Possibility of choosing the initial selection of a new vehicle
- Faction crests to factions in settings
- Faction crests to progress bar (can be enabled in settings)

### Changed

- UI adjustments in settings
- Updated minimum supported version to 2021.3.3
- Updated maximum supported version to 2022.2.*
- Renamed Separatist Supply Ship to DH-Omni Support Vessel

### Fixed

- Progress bar color of DH-Omni Support Vessel (former Separatist Supply Ship)
- Prevent NullPointerException when uninstalling the plugin

## [1.3.0] - 2022-07-27

### Changed

- Renamed Anakin Skywalker's Eta-2 Actis
- Renamed Obi-Wan Kenobi's Delta-7

### Added

- Ahsoka Tano's and Anakin Skywalker's Delta-7b to Jedi Order faction
- Ahsoka Tano's and Obi-Wan Kenobi's Eta-2 Actis to Jedi Order faction
- Update preview when the icon of a vehicle was clicked
- Got it tooltip to settings for new features

## [1.2.0] - 2022-07-18

### Changed

- Updated CIS Lucrehulk-class battle ship
- Updated color of progress bar for various vehicles
- Updated Vulture droid and MTT
- Updated supported versions to 2021.2 - 2022.*

### Added

- Trade Federation faction
- Jedi Order faction
- CIS skins of Trade Federation vehicles
- Seraph-class Flash speeder to Galactic Republic
- Sheathipede-class shuttle to Trade Federation
- Refresh button to reload preview progress bars with currently selected vehicles
- Notification after plugin update

## [1.1.0] - 2022-04-21

### Changed

- Update supported versions to 2021.1 - 2022.1
- Sort vehicles alphabetically in settings

### Added

- Malevolence to Confederacy of Independent Systems
- First Order TIE fighters

## [1.0.0] - 2022-01-24

### Added

- Initial release
- Progress bar with vehicles from Star Wars

[Unreleased]: https://github.com/christopherosthues/starwars-progress-bar/compare/v3.1.0...HEAD
[3.1.0]: https://github.com/christopherosthues/starwars-progress-bar/compare/v3.0.1...v3.1.0
[3.0.1]: https://github.com/christopherosthues/starwars-progress-bar/compare/v3.0.0...v3.0.1
[3.0.0]: https://github.com/christopherosthues/starwars-progress-bar/compare/v2.1.0...v3.0.0
[2.1.0]: https://github.com/christopherosthues/starwars-progress-bar/compare/v2.0.0...v2.1.0
[2.0.0]: https://github.com/christopherosthues/starwars-progress-bar/compare/v1.12.0...v2.0.0
[1.12.0]: https://github.com/christopherosthues/starwars-progress-bar/compare/v1.11.2...v1.12.0
[1.11.2]: https://github.com/christopherosthues/starwars-progress-bar/compare/v1.11.1...v1.11.2
[1.11.1]: https://github.com/christopherosthues/starwars-progress-bar/compare/v1.11.0...v1.11.1
[1.11.0]: https://github.com/christopherosthues/starwars-progress-bar/compare/v1.10.0...v1.11.0
[1.10.0]: https://github.com/christopherosthues/starwars-progress-bar/compare/v1.9.0...v1.10.0
[1.9.0]: https://github.com/christopherosthues/starwars-progress-bar/compare/v1.8.0...v1.9.0
[1.8.0]: https://github.com/christopherosthues/starwars-progress-bar/compare/v1.7.0...v1.8.0
[1.7.0]: https://github.com/christopherosthues/starwars-progress-bar/compare/v1.6.0...v1.7.0
[1.6.0]: https://github.com/christopherosthues/starwars-progress-bar/compare/v1.5.0...v1.6.0
[1.5.0]: https://github.com/christopherosthues/starwars-progress-bar/compare/v1.4.0...v1.5.0
[1.4.0]: https://github.com/christopherosthues/starwars-progress-bar/compare/v1.3.0...v1.4.0
[1.3.0]: https://github.com/christopherosthues/starwars-progress-bar/compare/v1.2.0...v1.3.0
[1.2.0]: https://github.com/christopherosthues/starwars-progress-bar/compare/v1.1.0...v1.2.0
[1.1.0]: https://github.com/christopherosthues/starwars-progress-bar/compare/v1.0.0...v1.1.0
[1.0.0]: https://github.com/christopherosthues/starwars-progress-bar/commits/v1.0.0

# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

### Added

- Added support for 26.1, 26.2, 26.3, and 26.4.
- Added Pale Oak Shutters natively on 26.1+.
- Added Poplar Shutters on 26.3+, and on 1.20.1/1.21.1 with Vanilla Backport and Every Compat installed.

### Fixed

- Added translations for the `shutterup:shutters` and `shutterup:wooden_shutters` tags.

## [1.2.2] - 2026-12-18

### Fixed

- Fixed the outer half of an open shutter not being selectable when looking at it from the side.

## [1.2.0] - 2026-10-09

### Added

- Added `shutterup:shutters` and `shutterup:wooden_shutters` block and item tags.
- Added compatibility with Sable.
    - Shutters are now tagged as `sable:quarter_volume` and `sable:super_light`, like Trapdoors and Doors.

### Changed

- Shutters can now be placed horizontally against the side of a block by shift right-clicking, similar to Trapdoors.
    - Clicking the upper half places them upside down, and clicking the lower half places them on the floor.
- Shutters placed while powered by redstone now start open, like Trapdoors.

### Fixed

- Fixed Shutters toggling instead of placing a block when shift right-clicking a non-solid block in front of them, like
  making a double chest.
- Fixed Shutters toggling when interacting with blocks that have their own interactions, like Chests, in front of them.
- Fixed Shutters using Oak sounds instead of their material's sounds, like Iron, Bamboo, Cherry, and Nether wood.
- Fixed Iron Shutters having wooden properties, such as dropping without a Pickaxe.
- Fixed open Shutters showing dark shading on one panel when the other side is blocked.

## [1.1.1] - 2026-04-08

### Changed

- Adjusted Copper and Iron Shutter recipes.

## [1.1.0] - 2026-04-07

### Added

- Added Iron and Copper Shutters.

### Changed

- Shutters can now be placed sideways.
- Shutters connected vertically will now open together.
    - This can be bypassed by shift right-clicking to open them.
- Shutter recipes now output 4 Shutters instead of 2.
- Updated mod logo.

### Fixed

- Fixed missing subtitles for Shutters.
- Fixed closing sound sometimes not playing.

## [1.0.5] - 2026-02-04

### Changed

- Updated mod logo (thanks, Nekomaster!)
# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [1.0.17] - 2026-03-08

### Fixed
- Fixed vector graphic rendering glitch in flashlight icons (`ic_flashlight_tile`, `ic_flashlight_on`, `ic_flashlight_off`) by replacing complex overlapping self-intersecting paths with clean, non-intersecting filled shapes.

## [1.0.16] - 2026-03-08

### Removed
- Removed all background tasks, timers, and threads. The app now has zero background execution footprint and operates strictly on-demand.
- Deleted all unused translation strings across all 10 language files (kept only essential strings: app name, tile label, widget label, and in-use warning).

### Optimized
- Enabled full R8 code shrinking and resource optimization for minimum APK size and maximum performance.

## [1.0.15] - 2026-03-08

### Removed
- Removed flashlight power / intensity adjustment menu and slider features.

### Added
- Replaced custom icons with professional Material Design flashlight vector drawables.

## [1.0.14] - 2026-03-08

### Fixed
- Removed unstable PWM pulsing fallback for intermediate levels.
- Redesigned and respaced vector icons.

## [1.0.13] - 2026-03-08

### Fixed
- Fixed Quick Settings Tile icon not changing between ON and OFF states.

## [1.0.12] - 2026-03-08

### Fixed
- Fixed Quick Settings Tile direct toggle issue from locked screen / control panel.

## [1.0.11] - 2026-03-08

### Fixed
- Fixed Quick Settings Tile blank/empty icon issue on Android 12+.

## [1.0.10] - 2026-03-08

### Changed
- Removed redundant toggle/max action buttons.

## [1.0.9] - 2026-03-08

### Changed
- Slider-only UI interface.

## [1.0.8] - 2026-03-08

### Removed
- Removed unused legacy state strings.

## [1.0.7] - 2026-03-08

### Added
- Quick Settings tile long-press preferences.

## [1.0.6] - 2026-03-08

### Added
- Added full backward compatibility for older devices down to Android 4.1 Jelly Bean (API 16) using legacy Camera API fallback.
- Enabled R8 code shrinking and resource optimization to minimize app size.

### Escaped Bug
- System Toast icon badge: On Android 11+ and OEM ROMs (e.g. Samsung One UI), system Toast renderer automatically prepends app icon for security/identification which cannot be overridden at application code level.

## [1.0.5] - 2026-03-08

### Added
- Added smooth animated vector icon to Quick Settings Tile when active.

### Changed
- Removed subtitle text labels from Quick Settings Tile for a cleaner control center appearance.

## [1.0.4] - 2026-03-08

### Changed
- Optimized home screen widget layout to 1x1 default size and removed unnecessary text labels for a clean icon-only design.
- Ensured warning Toast messages display text-only without application icon.

## [1.0.3] - 2026-03-08

### Added
- Added Toast warning notification when flashlight is in use by another application.

## [1.0.2] - 2026-03-08

### Removed
- Removed launcher icon/activity visibility (app operates exclusively via Quick Settings Tile and App Widget).

## [1.0.1] - 2026-03-08

### Removed
- Removed Toast notification messages when toggling the flashlight state.

## [1.0.0] - 2026-03-08

### Added
- Initial release of `Panda Flashlight`.
- Quick Settings Control Center Tile support for toggling flashlight.
- Home Screen App Widget with real-time torch state synchronization.
- Invisible launcher activity with Toast notification feedback.
- Multi-language localization support (10 languages).


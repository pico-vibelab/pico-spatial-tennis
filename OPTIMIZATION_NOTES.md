# PICO Spatial Tennis Optimization Notes

## Goals for this iteration

- Keep PICO controllers as the primary input, add physical right-controller swing detection and retain button fallbacks.
- Keep the game fully offline, without network matches or multiplayer dependencies.
- Keep procedural 3D characters and game art; do not use the four character GLBs.
- Improve shot feel, match readability, result rewards and spatial presentation.

## Completed improvements

### Gameplay and shot feel

- Added swing detection based on right-controller displacement thresholds, keeping the right trigger, A and B as predictable button fallbacks.
- Added `GOOD / PERFECT` hit quality: more centered racket-to-ball contact earns a perfect hit, extra energy and a more aggressive ball speed.
- AI errors now return a slower, more centered opportunity ball instead of awarding a point immediately, leaving the player to finish the point.
- Added best-rally tracking that persists across serve changes.
- Added a three-star result grade based on victory, score margin and best rally.

### 3D scene and avatars

- Added idle movement, lateral lean and sine-eased racket swings to make players feel less static.
- Added a ball trail, hit-impact ring, landing ring and a skill-ready ring under the player.
- Retained three AI silhouettes and color schemes, but created only the active opponent at runtime instead of keeping all three full rigs alive.
- Halved spectator and bench decorations to reduce entity and rendering costs while retaining the cup atmosphere.

### UI and information hierarchy

- Updated the menu to the `NEON CUP · SOLO ARENA` cup identity, emphasizing swing/button input, solo play and no network requirement.
- Added rally count, hit quality, skill status and best rally to the HUD, with larger text for spatial viewing.
- Added point-won/lost transition cards and result cards with stars and match statistics.
- Kept official PICO SpatialUI `Button` components and hover effects, with colors routed through `PicoTheme` roles.

## Historical verification results

These results describe the original optimization iteration, not the current localization build.

- `testDebugUnitTest` + `assembleDebug`: passed.
- Unit tests: 14 passed, 0 failures, 0 errors.
- SpatialUI design validation: PASS, 0 errors, 0 warnings.
- PICO emulator: APK installed; Stage visible and focused; first frame submitted; crash buffer empty.
- A 12-second warm-start sample averaged 58.08 FPS and 7.84% application CPU, with no jank window.

## Physical-device checks still needed

- The PICO emulator does not provide right-controller tracking. Physical swing thresholds, racket pose offsets and feel must be retested on PICO hardware.
- The emulator's shared-space render pool reported a 91% capacity warning, also seen in the system launcher. Use physical-device GPU/frame-time measurements to decide whether to reduce geometry or effects further.
- Hit haptics and spatial audio are the next quality improvements, to be tuned against event timing on a physical device.

## Historical deliverables

- Debug APK: `app/build/outputs/apk/debug/app-debug.apk`
- Final emulator screenshot: `.scratch/quality-pass/final-optimized.png`
- Warm-start performance report: `.scratch/quality-pass/perf-report-warm.json`

The original browser project directory `../网球游戏` was not modified. This historical path is retained verbatim.

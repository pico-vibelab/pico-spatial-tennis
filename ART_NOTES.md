# Visual Art Upgrade Notes

## Goal

Refine the earlier gray, temporary demo look into a premium sports broadcast with a collectible tabletop court. Keep PICO controller input, offline single-player play and procedural 3D characters, without introducing the four character GLBs.

## Changes delivered in this iteration

- Established the `CHAMPIONS COURT` visual identity: deep navy, warm ivory and champion gold, with one distinct accent per AI opponent.
- Redesigned the main menu, opponent cards, tour entry, HUD, pause screen and result cards to reduce obstruction and clarify the information hierarchy.
- Replaced robotic figures with human athletes featuring skin tones, hair, eyes, headbands, jersey textures, shorts, shoes, badges and strung rackets.
- Rebuilt the deep blue acrylic court with consistent ivory lines, gold net posts and symmetrical trophy stands, removing the rainbow light-strip look.
- Hid the near player in the menu and used the far AI athlete as the character preview to prevent the head from blocking the panel.
- Shared canonical cube, sphere, capsule, cylinder and torus meshes, scaling entities to retain detail while reducing PICO SDK cold-start resource creation.

## New assets

- `app/src/main/assets/textures/court_acrylic_v2.png`: deep blue acrylic court microtexture with no lettering.
- `app/src/main/assets/textures/jersey_knit_v2.png`: premium sports jersey fabric with no logo.

Both images were made with Codex image generation and are bundled locally. No network access is needed at runtime.

## Historical verification

These are the original iteration's results, not evidence of the current localization build.

- `./gradlew testDebugUnitTest assembleDebug`
- SpatialUI design-style verifier: 0 errors / 0 warnings.
- PICO emulator installation, launch and screenshot review.
- No crashes in the Android crash buffer.

Controller swing offsets, panel viewing distance and haptic feedback still require a physical device. The emulator does not provide physical PICO controller tracking.

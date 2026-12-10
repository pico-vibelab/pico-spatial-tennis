# UI Detail Improvements

## Completed in this iteration

- Changed character cards from immediate match launch to a deliberate two-step controller flow: select a character, then start the match.
- Added a double-width character-color outline, selection label and speed/power/spin text indicators so selection does not rely on color alone.
- Linked the 3D lineup to menu selection: the selected character moves forward, rises and scales up while the other two remain visible.
- Separated quick solo matches from the Star Cup tour for clearer primary and secondary actions.
- Reduced the match HUD from 640×146 to 620×112, retaining the score, temporary feedback and skill energy while removing persistent secondary information such as best rally.
- Added a first-use controller tutorial: move with the left stick, swing the right controller, and change shots with A/B. Real input advances the tutorial; completion is saved locally and hides it thereafter.

## Historical verification

These are the original iteration's results, not the current localization checks.

- `./gradlew testDebugUnitTest assembleDebug`: passed.
- SpatialUI design validation: 0 errors, 0 warnings.
- PICO Emulator 0.13.0: installation and launch succeeded; no application crashes in the post-launch crash buffer.
- Emulator menu screenshot: `.scratch/quality-pass/ui-detail-pass-menu.png`.

## Physical-device checks

- Comfort of the selected character's forward offset and scale at actual headset depth.
- Physical readability of HUD text and its position near the field-of-view edge.
- Controller-ray selection, swing thresholds and the pace of the three-step tutorial.

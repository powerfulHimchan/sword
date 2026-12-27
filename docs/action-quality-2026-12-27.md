# Action scenes — visual motion and input quality

Built on the verified visual pass `7d1f3e5`. This update changes additional interaction scenes, not the existing story choices, branching or save field layout.

## Motion and art

- 46 new independent full-scene WebP cels at native 576–864 px, without character cross-fades or pasted sword/body parts. The rope pull, door push, crate push, cart push and gate levers have five cels rather than three. The two guard-turn sequences have nine instead of five; rowing has eleven instead of seven, and the lantern sweep has ten instead of six.
- Both support routes use six cels (the original endpoints and four new steps); Cheolyong continues to carry the elder while Minu stabilizes him and Jaei lights the staircase. Flood height is preserved on the flooded branch. The three obsolete, incorrect walking-elder cels are removed.
- Hammer and distraction now show separate ready, transition, success and miss paintings. The forge observation and dock approach have extra turning, carrying and lowering cels.
- View animations use vsync callback scheduling and a high display-refresh hint on Android API 35+, while all judgments remain based on monotonic elapsed time. The animation panel requests one frame at a time and decodes all paintings before starting an action. No claimed measured physical device FPS; art cels have their own natural cadence.
- The breath/waterline and oar-motion indicator ease at display cadence; gate controls visually follow the exact lever pose. Result moments stay visible before the next story cut rather than skipping the reaction animation.

## Control and judgment

- Timing strikes use the marker actually drawn on screen, with the original gold window and no new verbal 'perfect' scoring. The marker stays fixed at the judged position; result art and tint provide feedback.
- Suppress duplicate rapid taps under 50 ms without increasing legitimate charge/lever difficulty; show cooldown for rowing. Older batched input events cannot rewind the game clock. Gauge decay, held progress and rowing current remain frame-rate independent.
- Process all historical motion samples for swipes, shutters, ledger dragging and filing; lock the gesture to its initiating pointer, release on cancel or exit. Touch on empty space in the river-light search no longer counts as a wrong guessing attempt; the signal and decoy hit regions follow the actual rendered pan.
- Match filing input to the visible file/active tooth, knot grip to its visible safe/turning state, stamp and shoe search to the initiating finger and actual scene. A short display-lag grace is used only for an already shown dock sound cue; duplicate presses of the same cue no longer count as another miss. Off-cue attempts remain mistakes.
- Pause releases transient holds and gestures while preserving existing saved counters. Clamped restored landing counters avoid impossible states. No extra story outcomes or save-format changes.

## Verification

- Original JVM regression suite passes, plus `ActionQualityTest` covering rendered timing, duplicate taps, 30/60/120 Hz simulation invariance, complete frame ranges, shutter and landing restore, sound-cue grace and all 46 assets.
- Android SDK 35 resource link, Java 17 compile and D8 passed. All WebPs decode. The test APK uses a separate application ID from the regular app; no physical phone/emulator execution or measured FPS occurred here.

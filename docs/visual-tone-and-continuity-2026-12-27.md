# December 27: continuity and display-color pass

Base: main `72cf68a`.

## Repainted sequences

79 artwork paths replaced (including repair-specific variants and legacy
fallbacks). The source art remains a complete illustration in both variants.

- Guard post: seated/standing, meeting, stair descent, climb and return; align
  the character silhouette, boots, hair, stair location, railing and porch.
- Dike: widened bridge and continuous railings; Hyeongseo moves from the far
  stone landing onto the bridge deck, and the village route stays on dry land.
  Bridge return and two-lantern cuts keep the runner on the deck.
- Village reunion, departure, return to family and door advice: matching
  drawing palette and character presentation, including the portable lamp.
- Storehouse: establish fixed closed/open door geometry, real window aperture
  and matching size of the hinged shutter, consistently preserve the open
  door leaf on departure. Align the window entry/exit, rope, hand and bandage.
- Rescue: repair the bridge deck/rail relationship through the haul, safe
  landing, blanket/cloak, pointing and escort sequence. Ferryman's hands are
  not isolated above the railing; a continuous rope passes over the outside
  rail. The hauled-out ferryman has both legs; rail behind him stays present.
  The haul narration describes his voice rather than showing a hand.
- Store the guard post, bridge and warehouse structure references in
  `docs/visual-reference/` to support future complete paintings.

## Color calibration across the entire game

`python tools/scene_tone.py` reads all 988 WebP assets and creates the
versioned `scene-tone.tsv`. It measures luminance and chroma of cool and warm
regions, then assigns a bounded color matrix to each scene. The Android
renderer applies this matrix to the complete scene bitmap, not the UI or
sprite overlays. Source paintings are not destructively recolored. The
same matrix is reused for both repair variations and across each action's
animation frames (to avoid tint flicker). A color filter is allocated when
an image is decoded, not during each frame. Portraits, document/evidence
images, and selected flashbacks are protected. Warm indoor lighting and
intended differences in exposure retain their own character. Color grades
are not a substitute for a physical/character continuity review.

All 988 artworks decoded successfully; 906 have a non-identity grade, 81
are explicitly protected, and one neutral artwork is left unchanged.
The traces covered 725 cut references, 116 repair paintings, 148 auxiliary
images and 1,298 actual transition pairs. The same asset can appear in more
than one reference. Among 1,013 traced pairs where both cool-scene statistics
are available, average absolute blue-region luminance difference dropped
from 0.04728 to 0.01632 (65.5%); mean blue-region chroma difference dropped
from 0.04313 to 0.03419 (20.7%). These are normalized sampled color
statistics comparing the new source paintings with and without the new
display grade, not a device screenshot comparison.

Reproduce:
```sh
python tools/visual_review.py --trace --output build/visual-review
python tools/scene_tone.py --edges build/visual-review/transitions.tsv --report build/tone-report.json
```

Validation: 20 executable Java regression tests passed, including the
complete color-index coverage and equality of repair/animation grades.
Android resource compilation/linking, all Java sources and D8 conversion
passed against SDK 35. Actual installation, interaction and appearance on
a physical phone were not verified in this pass.

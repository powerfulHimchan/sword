# Door, window and floor-hatch mechanical continuity — 2026-12-31

Base main 74a2a244c2158d0c073b33427b4e1e74e7245bc5. User pointed out the open door in scene 33 `cross-right` had hinges on the **free outer edge** rather than the frame-adjoining pivot edge.

## Scope and method
- Inspected visual inventory of all 1,374 WebP files (20 contact sheets, including repair variants, action cels and portraits). Enlarged 150 door/window/hatch candidates and additional related close-ups. Focused on visible hardware and actual geometric construction; did not invent details for tiny, occluded or off-frame hinges.
- Compared door/window open and closed variants, size and projected width, attachment to threshold/header/jamb, hinge axis, latch/free edge, wall continuity, and door swing into the same physical space. Tested the specific user-reported error first, then looked for other analogous errors.
- Preserved existing branches, people, props and clue state. Kept original graphic dimensions and RGB WebP compatibility.

## Confirmed defects and fixes
- `cross-right`: original two metal hinges sat on the free far-right edge. Replacement connects two hinge plates across the actual right door jamb and the adjoining leaf edge, on one vertical axis; ring pull on opposite free edge. Same two men, lantern, step, shelves and narrow rainy alley.
- `witness-secret`, `cellar-room`: original floor hatch had two hinges on an upright VERTICAL edge resembling wall-door hardware. A floor hatch could not close on this axis. Replacement places the two dark iron hinges across the floor rim and lid's BOTTOM horizontal edge, with both pins collinear; panel matches the rectangular hole, ring near the free edge. Same opening, descending stone steps, damaged shelf and characters/lighting.
- `approach-window`, `record-peek`, `record-hide`, `ember-shout`, `ember-leave`, `ember-open`: guardhouse shutter previously alternated between hinges on both side edges, two vertical swing leaves, a vertical slit, and a top-raised flap. Standardized to the existing `ember-shutter` lift action: one full-size timber flap, two top-edge hinges on a single horizontal axis, two iron cross braces and one ring pull near bottom. Nearly closed views leave the horizontal gap under the flap; fully open view has shutter lifted outward above the window. No sidebar hardware or second leaf. Adjusted one narration to refer to the gap beneath the flap rather than between shutters.
- `entry-flee`: smoke scene had a seemingly disconnected right door leaf. Re-established the physical timber doorway/wall/threshold and both jamb-mounted swinging leaves, with correct free-edge rings; checked fleeing guard's two legs and Minu's hand posture.

Checked the other prominent open-state families: the rope storehouse right lattice shutter, fire-evacuation windows, upstairs guard hut, holding-room doors, underground workshop door, courtyard delivery door, village-house evacuation with grip/scabbard variants, double exit gate, and scene 32's resident door. Retained coherent visible hardware/leaf geometry and story states; a hinge that is legitimately hidden behind a leaf or out of frame is not an error. No claim of perfect verification of unseen hardware.

## Required pre-merge review for subsequent scenes
1. Trace every visible swinging leaf's physical pivot to a real structural jamb (door) or sill/lintel (window); for a floor hatch its hinge is along a horizontal floor edge. Both hinge pins must lie on the same axis. The latch/ring is on the free edge, NEVER the pivot edge unless intentionally separate.
2. Compare open and closed views of the exact same opening. Check that leaf height and width cover the aperture when rotated; check projected width under perspective rather than comparing raw pixel widths. Confirm hinge side/count, doorframe, header, threshold, wall and roof/beam remain connected and consistent.
3. Check open/closed states and opening direction in preceding and following cuts; props or people must not intersect the door, wall, shutter or swing path. A far-edge hinge that merely looks visually plausible is not accepted.
4. Reinspect the exported art at full asset resolution and against the preceding/following scene; verify hands, legs, ground contact, object count, scale and color after every repair. Re-generate drafts introducing new anatomy or topology errors. Maintain repair-state variants and exact evidence.
5. Decode all assets and run regression tests before updating main; annotate actual phone testing separately.

## Verification
Ten modified images have the exact original pixel dimensions and decode as RGB WebP. All 1,374 images decode. All 16 JVM regression suites pass (including 1,023,516 scene-33 outcomes, save/rewind, and shared tone tests). Android resources link, Java 17 compiles, D8 passes. Actual physical handset play not performed. No APK requested.

# Door, hatch and shutter sightline audit — 2026-12-31

Base: main 8ca9872a8eb47746a8dbafc55029709ec5c4df89. The prior hinge correction left the two observers on the hinge side of the standing hatch lid, looking into its solid back rather than the stair opening.

## Method
- Reviewed contact sheets covering all 1,374 existing WebP assets, including repair versions and motion frames; enlarged 149 candidate cuts for doorway/window/hatch placement and sightline, then inspected relevant originals at full resolution. Compared the associated dialogue/narration, adjacent open/closed conditions and alternate repair states.
- For each observer, traced a line from the eye toward the subject through actual empty opening space, not through a solid leaf, wall, shutter or frame. Hearing-only scenes can legitimately show an ear against a closed door; do not widen them unnecessarily.
- Rejected generated drafts that introduced an additional detached post, moved the boy's sleeve patch to the wrong arm, or revealed the messenger's face.

## Corrections
- `cellar-room`: repositioned both Minu and Hyeongseo on solid boards at the **near short edge (stair entrance)**, rather than behind the standing lid. Both faces look down the visible stairs, which are accessible without crossing the raised lid. Preserved the left long rim hinge axis, matching rectangular opening, free-edge ring, fire, broken shelving and rope.
- `cellar-hatch-choice` (new): after Hyeongseo descends, only Minu remains at the open stair entrance, noticing the still-untouched red-flower cloth under the adjacent workbench. Used on CELLAR_RED, CELLAR_CHOICE and CELLAR_LATE; the original two-person composition remains only while both are above. Adjusted narration to make movement past the lid explicit and added regression assertions for the relevant beats. Choice results and saved Beat names are unchanged.
- `record-peek`: clear horizontal open gap below the top-hinged flap, Minu's eye at gap level and hand below it; retains the shutter hardware and facade. Kept approaching/hiding/voice-only cuts where their distinct poses are intentional.
- `witness-watch` plus both repair variants: visible horizontal opening in the shaded shutter at Minu's eye level; hand rests beneath the sightline, Hyeongseo guards the main door. Preserved the three sword appearances and shared calibration.
- `gone-names-1`, `gone-names-2`: the solid door leaf is no longer between the two children; the leaf is swung further aside on the same left jamb, child holds the right structural jamb. Matched close-up direction, his left-sleeve patch, face and background. Added narration that Minu nudges the already slightly open door to see the child's face; later group evacuation still requires opening it fully.
- `cellar-open`: closed the side door behind Minu as required by MASK_OPEN, hiding Hyeongseo and the second child from the lantern messenger. Kept the latter's upper face concealed in his hood. The subsequent key handoff is from a different hallway camera angle.

Not every closed door represents a blocked sightline. For instance, listening to the storehouse voices, the small dark holding-cell window, and the underground wall vent are sound-based scenes. Existing valid open door, window, slatted opening, cargo doorway, and hatch scenes were retained.

## Future pre-merge QA additions
1. Before generating a scene, explicitly identify the object's hinge axis, swing direction, open footprint, observer eye coordinates, target and actual path. For floor hatches, put people on the accessible entrance edge, not the exterior of the standing lid.
2. In the final image trace eye-to-target and hand/foot-to-destination lines through actual open space, checking occlusion and perspective; compare preceding/following frames, not only the standalone artwork.
3. Verify the visible open/closed/locked state agrees with dialogue and who can see whom; do not reveal an unseen identity or branch-only clue. If an actor has moved away, use the appropriate presence variant. Preserve same clothing details, body direction and limbs, door geometry and both repair branches.
4. Reinspect actual exported full-resolution cuts; reject fixes introducing new hardware, duplicated props or anatomy problems. Verify complete asset decode, cut references, state continuity and build before main.

## Verified
All 1,375 WebP assets decode, including the new choice cut. The eight replaced assets retain their original dimensions; the new cut matches the hatch shot's dimensions. All 16 runnable JVM regression suites passed (scene-23 selection/presence assertions, scene-33 1,023,516 results, save/restore, repair variants and scene-tone coverage). Android resource compile/link, Java 17 compile and D8 passed. Physical handset playback was not performed.

# 29-B visual follow-up — door fit, character scale, stair pitch

Base main: d5b4b0dc02dd82da01140c5f12b5fdf8405713df.

Reviewed all 1,513 runtime WebPs on 13 contact sheets, plus 211 likely
door/window/room/stair/gate assets on six enlarged sheets and 32 individual
comparisons at 310 px (and the selected cuts at original/export dimensions).
Includes the older repair variants and motion frames. Retained intentional
dialogue/prop close-ups and otherwise correctly scaled steps, guards,
warehouse delivery doors and larger gate structures; the user wanted scale
and geometry corrected, not all close-up compositions eliminated.

## Geometry for future scenes

- [Door fit, human scale](visual-reference/door-fit-human-scale-guide.jpg):
  Blender dimensional study, approximately 0.95 × 1.98 m clear aperture,
  0.91 × 1.93 m leaf and hinge attached to the actual right jamb. This is an
  illustration reference, not a measured in-game collision model. With an
  opened leaf, use a sufficiently distant camera and consistent projected
  top/bottom edges. A tall near edge from extreme perspective can make even
  a properly sized leaf look too large. Ring always opposite hinge.
- [Gentler forge staircase](visual-reference/forge-stair-gentler-profile.jpg):
  Blender study of 0.95 m clear width, step rise 18 cm and tread depth 27 cm,
  approximately 34 degrees incline. Supersedes the 20/23 cm pitch of the
  older single-file stair study, **not** the 0.95 × 2.05 m forge hatch aperture.
  Preserve single-file traffic, solid landing, long horizontal run and
  low risers. Do not introduce wide stairs or block the upper path.
  The lower flight continues out of frame; the upper hatch remains present
  in connected shots. These are design proportions, not measurements read
  from the finished painting.

## 16 replacements
- brelay-trace-follow, brelay-escort-door: same matched close-fit doorway
  and fixed camera. Guard and messenger proportional to opening; Minu
  shorter, visible only when escorted.
- brelay-room-desk, brelay-room-door: widened and thickened actual frame
  while reducing exaggerated apparent leaf scale. Shared hinge axis,
  matching frames, clear opening, consistent desk, stool, stack of paper,
  lamps and wall. Minu remains in the room.
- brelay-hatch-surface, brelay-hatch-call, brelay-hatch-hide,
  brelay-hatch-listen: wide full-body views, comparable camera distance
  and consistent cast height relative to forge furniture and door.
  Keep Minu's ochre apron, Seojin's charcoal apron, wraps and crossed straps.
  Rejected a hiding draft which omitted the visible floor hatch and
  restored the open aperture, matching lid, rope, boards, fireplace and jar.
  Exterior entry door and left-side window from inside remain closed.
- brelay-pair-reunion, brelay-pair-ready, brelay-rear-minu,
  brelay-rear-captain: lower staircase with visible side profile and
  moderate slope, enough tread space for full feet and a narrow single
  passage; matching stone cheek, lamps, wall and flat landing. No cast
  movement between sides of gate beyond the recorded choice. Rejected both
  wide grand stair drafts and steep narrow drafts.
- cellar-descent and bscout-stairs-up: older connected flight from side,
  captain leading Minu downward on the left and Minu leading Seojin upward
  to the right; show separate levels and natural foot contacts without
  appearing to walk the wrong direction. No extra person or blocked
  destination. Upper hatch views remain state-specific.
- cargo-follow and cargo-watch: earlier distinct right-hand and left-hand
  room entries. Less extreme camera, leaves fully opened against the wall
  with matching aperture and hinge axis, wood bands and opposite pull ring.
  The two men, bundle, captive and observing Minu remain in their
  respective locations; the rooms are not merged.

No source, dialogue, branch or save-state changes. All 16 images retain
the original RGB WebP dimensions. 16 runnable Java regression suites
passed (including 25,272 scene 29-B outcomes and 139,932 restore cases).
Android source was unchanged; no physical handset playback or fresh APK.

# Stair depth, direction and geometry — January 2

Base: 222f427a2417b0613fc757a32202617f595b9f40.

User reported that the recently corrected forge hatch stairs looked almost flat.
A directly axial view hid the change in elevation; the staircase should show
its geometry relative to the surrounding wall, not only parallel stripes.

## Geometry reference (historical, superseded)

The original 1.5 × 2.8 m aperture was subsequently downsized at the user’s request; use the [single-file hatch guide](visual-reference/forge-hatch-single-file-guide.jpg) for all future forge scenes. The stair-depth geometry principle here remains valid.

[Measured hatch and stair study](visual-reference/forge-hatch-stair-profile.jpg)
was rendered in Blender from an actual 1.5 m by 2.8 m floor aperture, equal-sized
left-hinged cover folded flat alongside it, and a staircase descending from the
near edge with approximately 20 cm risers and 28 cm treads. These are design
reference dimensions, not a new gameplay mechanic. The shaft sidewall extends
below the floor; the deep end passes beneath the far rim. Use a three-quarter
elevated view so the stair-wall intersection visibly drops. Retain the shared
hinge line, matching aperture and lid, and clear entrance.

## Review and changes

Reviewed the existing whole-game visual contact sheets against the new criterion,
then enlarged the hatch, stairs, guard-post, bridge, pier, underground gate,
cell and landing sequences (over 150 enlarged comparisons, including repeated
route variants). Compared movement direction with the script and adjacent
art; checked stair/wall contact, height variation, treads, risers, destination,
and whether feet are grounded. Retained valid frontal ascent views, flooded
stairs and other passages where sidewalls or actors already establish depth.

16 replacements:
- **Forge hatch (8):** cellar-room, cellar-hatch-choice, witness-secret,
  smith-stairs, smith-call, smith-below, bscout-stairs-hatch,
  bscout-stairs-hatch-collected. Matched oblique camera, long edge hinges,
  unfolded cover, shaft, and masonry profile. The near stair entrance is high;
  stairs descend toward the dark far end. Minu/Seojin are at different tread
  levels and below the upstairs floor. Keep flower cloth if not yet collected;
  collected-state workbench is empty. The intact shelf is away from the hatch
  before it falls; later planks/rope remain out of the hinge swing.
- **Underground stair flights (3):** cellar-descent, bscout-stairs-up,
  hold-stairs. Clear height change and sidewall profile; descent and ascent
  face the correct directions. Return path visibly leads through an open
  upper floor aperture rather than a blocked wall; no invented hinge hardware.
- **Pier (4):** descend, descend-high, signal-return, signal-return-high.
  Retain the lower bell shelter and boat, same stair structure/railing,
  descending Minu and ascending Hyeongseo/ferryman. Normal vs flooded lower
  landing is represented separately. Rejected a draft reversing the travel
  directions and placing the bell shelter above the stairs.
- **River alley (1):** river-alley. Higher alley landing and lower dock
  separated by an actual stair flight and visibly descending rails.

No story, choice, save state, asset name or repair-variant references changed.
All replacement WebPs retain their original dimensions and RGB mode. All
1,501 runtime WebPs decoded. Physical handset playback not performed.

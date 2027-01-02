# Concealed forge hatch — revised human scale

Base main: e7a07ba03500cbfda47d170ae6670e417455d001.

The user found the previous 1.5 × 2.8 m reference opening oversized for a
small concealed passage. The current reference is
[forge-hatch-single-file-guide.jpg](visual-reference/forge-hatch-single-file-guide.jpg):
0.95 × 2.05 m aperture and equal-size wooden cover, folded 180 degrees at
the shared long-edge hinges. The historical reference preserves real vertical shaft
depth and used 20 cm risers with 23 cm treads. The pitch is superseded by
the [gentler 18 cm / 27 cm staircase guide](visual-reference/forge-stair-gentler-profile.jpg)
after the 29-B follow-up; the 0.95 × 2.05 m aperture and single-file width
remain unchanged. The approximately 1.55 m standing scale model makes
the human/object ratio explicit. The dimensions guide illustration, not
gameplay collision or exact in-world measurements.

Ten connected art cuts revised:
- cellar-room, cellar-hatch-choice, witness-secret, smith-stairs,
  smith-call, smith-below, bscout-stairs-hatch, bscout-stairs-hatch-collected:
  smaller opening and lid together, more clear floor, same steep sidewall
  and stairs. Preserve prior room furniture, shelf upright or broken, and
  conditional red-flower cloth. Both boys fit single file beneath the opening;
  larger Manbok descends singly, behind the porter.
- cellar-descent and bscout-stairs-up: narrower matching stair flight,
  correct movement direction and visible open upper exit.

The eight ascent narration lines now put Minu in front on the landing before
the narrow stair starts and Seojin behind him throughout. Remove the old
passing-at-the-hatch description, which would make little sense in single
file. No choices, clues, branch/save schema, route state, or asset names change.

Rejected drafts which stretched the opening longer than the cover to fit
two figures. Retained complete matching dimensions by depicting their upper
bodies within the existing opening instead. Existing image dimensions,
encoding and route-specific cloth condition preserved.

Automated checks: all 16 runnable JVM regression suites pass, including
9,630,720 route traversals and 8,424 28-B outcomes / 47,736 restores.
All runtime WebP assets decode; no physical handset playback.

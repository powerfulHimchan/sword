# Full implemented-scene continuity review — 2027-01-01

Scope: prologue through the conclusion of Chapter 3A (scene 38), based on main
`bbeba0953465ad47cbca5171cd260a8c287bf3a2`. Chapter 3 B–D and Chapter 4
remain unimplemented; their plot and branch choices were not changed.

## Review procedure

- Screened all 1,461 existing WebP artworks (including 116 repair-specific
  paintings, portraits, evidence, action cels and separate branch outcomes);
  used the actual script and enlarged images for suspicious transitions.
- Ran the existing trace-instrumented JVM suite using
  `tools/visual_review.py --trace`. It emitted 1,499 distinct nonidentical
  artwork transition pairs from traversed paths (1,509 distinct labelled
  transitions). Reviewed discontinuity candidates, including 48 same-family
  pairs with the largest mean-color shifts, and compared relevant script
  and state. This is not an automatic proof of correct anatomy or realism.
- Reviewed original and proposed images against the immediately adjacent
  cuts, retaining the existing East Asian setting, character identities,
  door and step geometry, proportions and color grades. Rejected outputs
  that made an ash impression into a real detached patch or lacked the
  specified passage/opening.

## Corrections

| Location / issue | Changes |
| --- | --- |
| Chapter 1: path to guard post | `post-panels`, `track-search`, `track-heel` now show shallow mud impressions rather than deep holes; retain the recognizable right-heel missing triangle. Hyeongseo lowers the lantern she is actually holding. The footprint selection diagrams no longer have modern molded chevron tire-like tread; mirror/heel silhouette remains the clue. |
| Chapter 1: footprint at warehouse | Added `signal-heel-stone`: the same sole shape appears as a muddy transfer **on** a wet stone surface, not a deep impression in soil or a hole in rock. Actual recollection still shows the previous muddy print. Only the prior outpost route sees this recognition. |
| Chapter 2: fire fork | `escort-fork` depicts both Hyeongseo and Cheolyong heading toward the fire as narrated, while the separate three-person escort descends the stairs. The bound man's wrists are recognizably drawn rather than a circular ornament on his back. |
| Chapter 2: return to blacksmith | Added `cellar-arrive-pair` for both joint-entry beats. The original `cellar-arrive` remains the solo arrival with the same two guards/damaged door, before Hyeongseo greets Minu. |
| Chapter 2: ash clue | `cellar-ash` shows dry ash disturbed by traditional smooth cloth/leather soles, with a distinct repaired heel seam/stitch impressions rather than a modern rubber tread or a real shoe patch lying on the floor. Minu identifies a likely match to Manbok's repaired heel, not certain identity. |
| Chapter 2: gate failure | Show the intact gate while discovering the damage, then `cellar-break` shows the actual rough crawl-through opening at floor level after removing rotten boards and a loose lower iron strip. Retain the separate successful raised gate. If Minu's wrist was already injured, the follow-up question addresses whether it worsened; healthy paths ask about a new injury. |
| Chapter 3A: rescue/escort choices | If Dosik is actually accompanying Minu, clarify why separating amid guards is risky and why they cannot simultaneously pursue both options. If he already departed, omit any Dosik line. For the path sending Dosik to seek assistance, describe Hyeongseo's identifiable red hair tie and caution him not to divulge the workshop to unrelated guards. |
| Chapter 3A: street investigation and witness speech | Clarify the motivation to follow the suspiciously hurrying blue-robed man without claiming his affiliation; clarify that the worker left the cart rather than Minu being empty-handed. Maintain the tan-robed witness's previously established polite speech, natural wording for the witness forced to memorize another name, and correct who is escorting whom. |
| Chapter 3A: sheltered elder | Added `depart-escort-elder-standing`, matching the existing room, two rear crates and bench; the elder now braces on the jamb and stands on the actual floor during evacuation preparation, rather than disappearing in an empty corridor. On returning to the bench at scene 38, restore the seated elder cut. |
| Chapter 3A: gate approach vs actual entry | Added `depart-escort-inside`, after the viewer has crossed the threshold; opened gates and storeroom are behind the camera. Use only after the player actually entered in scene 37 or scene 38 trace, preserving other-route knowledge. |

6 existing artwork files replaced, 4 new cuts appended at the end of the
Cut enum; no existing Beat order or save format was changed. All ten
assets are RGB WebP; replacement dimensions remain unchanged, and new
art inherits the matching color grade. No repair variants for these
modified base files exist; the existing 116 variants are intact.

## Validation

- All 1,465 final WebP files decode. Changed existing dimensions match
  prior assets. Every artwork has a grade entry.
- Added specific regression assertions for the new physical-location cuts,
  different mud/stone recall, injury/failed gate staging, and Dosik-aware
  wording in solo/companion/separated states. Actual Chapter 3A path
  traversal asserts the standing/seated elder and entry cut only occur
  on the matching outcomes.
- Android SDK 35 resource compilation/link, Java 17 and D8 succeeded.
- No physical-device playback or new APK in this request. Automated
  tests and inventory screening do not guarantee that all subtle visual
  issues are eliminated.

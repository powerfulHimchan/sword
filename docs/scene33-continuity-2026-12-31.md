# Chapter 3A, scene 33 — 길목의 사람들

Base main: `560c9d65c13dd2cb713e3fadbb59e3bc9f9b2d7d` (includes scene 32 and the seven hand-anatomy fixes). Eighth decision in Chapter 3A. Continues every scene-32 checkpoint without resetting earlier choices. Decisions are five seconds; no forced success from a previously learned clue.

## Exterior: the T junction

Starts before the same closed house. RISK remembers the resident's report of night deliveries; CAUTION knows only her directions; TIMEOUT neither. The previously distant lantern bearer now crosses the T junction toward the right alley wearing civilian clothes. He is not established as a guard or as the same worker from the courtyard.

| Choice | Result | End location and known information |
|---|---|---|
| TRACE | Follow him at a distance into the right alley. Hear his instruction to put a cart at the rear door before dawn, starting with the cargo in this building. | Remain across from the storage doorway in cover. Knows the location and instruction, not the cargo contents or how it is linked to Manbok. |
| SEEK | Take the left branch toward the larger road and see two men in guard uniform walking ahead. | Under the nearby eaves. Has not asked for or received help; their allegiance is unknown. |
| TIMEOUT | The lantern bearer rounds the corner and is lost from view. | Still near the closed house and T junction; no new destination or cart clue. |

If Dosik is accompanying Minu, both turn, follow or stop together. The camera is their shared near-eye-level viewpoint, not a scene in which either disappears.

## Interior: the stair and the closed room

The gray-clad keeper returns from the workshop direction and passes the hiding pillar toward the right-hand corridor first. The stool still holds one pass only on prior RISK; otherwise it is empty. A brown-clad porter next arrives with a tied sack. RISK actually sees him collect the remaining pass; CAUTION recognizes the man who collected both earlier; TIMEOUT simply sees a porter now, without learning who took the two earlier. All see one pass at his waist as he carries the sack along the corridor toward the stair.

| Choice | Result | End location and known information |
|---|---|---|
| TRACE | Follow with distance to the bottom of the stairs. Watch the worker put the sack on the landing and show his pass to the gray keeper, who tells him to keep the pass for the return check and unload the sack in the room on the right. | At the foot of the stairs, not admitted upstairs, no pass expended. Only actual earlier RISK holds a pass. |
| SEEK | Approach the closed left room while the porter ascends, gently test its ring. The outer door is locked. Hear two voices; one says an injured ankle prevents him from standing alone. | Beside the locked door, no rescue or entry, no claim that the voices' identities or exact number are known. |
| TIMEOUT | The porter goes upstairs and new footsteps approach from the workshop, so remain in cover. | Behind the entrance pillar, no new inspection or captive information. |

Prior TRACE knowledge of the stair and CHECK knowledge from the partially opened cell remain independent. When accompanying, Dosik stays with Minu and watches the stair while Minu tries the door. If previously sent outside on STAY, do not show or assert his presence or a successful contact with Hyeongseo.

## Artwork re-review

Eight new 610×610 RGB WebP originals produced with the existing anime style and references to the actual chapter 32/31 environment. All are explicitly POV cuts, so both solo and accompanied states use the same view without implying a missing character.
- `cross-lantern` and `cross-empty`: matching right-house door, single ring, two hinges, lattice window, step, eave, stone curbs, and T-junction. Porter walks right at the far corner; lost-porter shot has the same architecture with no person. The road edges share a consistent vanishing direction.
- `cross-right`: same green robe, gray cap, belt and rectangular lantern as at the junction. Second man stands inside the dry threshold; door leaf is connected to its jamb, correctly sized for the opening. Correct near/far height and foot contact. Storage baskets visible inside but no unobserved cargo clue asserted.
- `cross-market`: two complete guard bodies from behind, appropriate purple layered uniform, shoes, left-side sword scabbards and one suspended lantern. Constant-width road, curbs and aligned roof perspective. No claim of identified guard or meeting. Wording adjusted to closed buildings rather than visually unsubstantiated market-stall details.
- `cross-last-tag`: matches earlier six reinforcement straps, center rings and stool beside left wall; single pass with two grooves and one red loop held by the cord, one tied sack on floor. Only prior RISK sees this cut.
- `cross-porter`, `cross-cell-door`: same closed left door with ring, right-edge hinge plates, timber frame and two lamps, straight stone corridor and far ascending staircase. Body, two legs, foot placement and belt token checked.
- `cross-check`: same brown robe, tied sack and token shown at the same flat landing as scene 31; gray cap/robe matches earlier keeper, right passage remains accessible. Neither arm nor object crosses the other body, both have complete legs and grounded feet. No unnecessary latch, Western arch, tunnel rain or changed staircase orientation.

Rechecked each original after cropping and compression. New animations are not required for this conversation/choice cutscene; all earlier interactions unchanged. Recalculate shared tone only for affected groups and retain earlier calibrated rows otherwise.

## Persistence and continuation

New `CrossChoice` stored as `chapter_3a_cross_choice` (default UNRECORDED), distinct exterior/interior prompts and timeout results. New knowledge flags depend on the actual relevant outcome and observed beat (not merely the selected button). `hasWoodPass()` and prior state remain unchanged. Rewind removes only the newest choice, then earlier trust/pass state at its own prompt. Old scene-32 endpoints now advance. Six new playtest shortcuts, all earlier ones preserved.

Next scene must begin at each location in the result tables. Do not use the other branch's cart instruction, return inspection or injured captive clue; do not claim the guard men are trustworthy or that Minu has passed the inspection. No title/icon change, no APK requested; actual handset play not performed.

Verified: 16 runnable JVM regression suites; all 341,172 scene-32 histories traversed to 1,023,516 outcomes, 2,187 distinct chapter 3A contexts restored across 40,824 beats, all 26 scene-33 beats covered, 2,187 preview combinations; choice rewind tested for each distinct context. All 1,374 WebP files decoded; eight new originals retain 610×610 RGB, scene tone and referenced images pass. Android resource compile/link, Java 17 compile and D8 passed. Actual phone execution unverified.

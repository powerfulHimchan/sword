# Art style migration — completed

Target: 1990s theatrical hand-drawn animation, soft painted watercolor backgrounds, clean cel contours, expressive but consistent character designs. Preserve story timing, layouts, continuity, lighting, interactions and saved choices. Minu keeps naturally short brown hair, not exaggerated curls. Keep the sword scabbard and grip repair variants visually distinct.

The existing WebP artwork inventory is fully reviewed: 772 restyled assets, 10 deliberately retained exact evidence and interaction overlays, 0 pending. The original paths, dimensions and alpha transparency are preserved. The two existing leather PNG overlays are retained for compatibility and calibrated to the new blade artwork. Motion sequences are replaced as complete sets; portrait sheets retain the 3×2 order neutral/surprised/angry, happy/sad/tense. Bridge gate placement, sword repair overlays, lantern signal/touch coordinates and other relevant scene hit areas have been visually reviewed. Story logic and saved choices are unchanged. Sixteen pure-Java regression programs passed; no Android APK build or device test was performed for this art migration. The original paper and seal images listed below are intentional exceptions to protect legibility and interaction geometry.

## Updated and decoded in this batch
- [x] `blade-repair.webp`
- [x] `bridge-handoff.webp`
- [x] `dawn.webp`
- [x] `effort-carry-0.webp`
- [x] `effort-carry-1.webp`
- [x] `effort-carry-2.webp`
- [x] `effort-cart-0.webp`
- [x] `effort-cart-1.webp`
- [x] `effort-cart-2.webp`
- [x] `effort-crate-0.webp`
- [x] `effort-crate-1.webp`
- [x] `effort-crate-2.webp`
- [x] `effort-door-0.webp`
- [x] `effort-door-1.webp`
- [x] `effort-door-2.webp`
- [x] `effort-handles-0.webp`
- [x] `effort-handles-1.webp`
- [x] `effort-handles-2.webp`
- [x] `effort-haul-0.webp`
- [x] `effort-haul-1.webp`
- [x] `effort-haul-2.webp`
- [x] `minu-leaves.webp`
- [x] `portraits/black-cloak.webp`
- [x] `portraits/boatman.webp`
- [x] `portraits/cheolyong.webp`
- [x] `portraits/doyun.webp`
- [x] `portraits/ferryman.webp`
- [x] `portraits/grandma.webp`
- [x] `portraits/grandpa.webp`
- [x] `portraits/hyeongseo.webp`
- [x] `portraits/inside-villager.webp`
- [x] `portraits/jaei.webp`
- [x] `portraits/keeper.webp`
- [x] `portraits/manbok.webp`
- [x] `portraits/messenger.webp`
- [x] `portraits/minu.webp`
- [x] `portraits/outside-villager.webp`
- [x] `portraits/prisoner.webp`
- [x] `portraits/river-girl.webp`
- [x] `portraits/river-man.webp`
- [x] `portraits/river-scribe.webp`
- [x] `portraits/seojin.webp`
- [x] `portraits/sol.webp`
- [x] `portraits/villager-mother.webp`
- [x] `portraits/watchman.webp`
- [x] `request.webp`
- [x] `rowing-0.webp`
- [x] `rowing-1.webp`
- [x] `rowing-2.webp`
- [x] `rowing-3.webp`
- [x] `rowing-6.webp`
- [x] `rowing-7.webp`
- [x] `rowing-8.webp`
- [x] `watch-boat-0.webp`
- [x] `watch-boat-1.webp`
- [x] `watch-boat-2.webp`
- [x] `watch-boat-3.webp`
- [x] `watch-boat-4.webp`
- [x] `watch-shop-0.webp`
- [x] `watch-shop-1.webp`
- [x] `watch-shop-2.webp`
- [x] `watch-shop-3.webp`
- [x] `watch-shop-4.webp`
- [x] `workbench.webp`

## Batch 2 — stairs, village and bridge

22 additional validated cuts. Recalibrated both grip and scabbard overlays on 18 changed cuts, including 3 from the first batch and three grip-only stairs cuts. The unchanged sword-transfer and both-lights cuts keep their original coordinates. Viewed the existing and new scenes side by side and composited the repair overlays for visual review. Guard-post sitting / stair-return and fork cuts are still pending because generated variants changed the sword or character count.

- [x] `bridge-ferryman.webp`
- [x] `bridge-lantern-search.webp`
- [x] `bridge-listen.webp`
- [x] `bridge-minu-arrives.webp`
- [x] `bridge-return.webp`
- [x] `dike-bridge.webp`
- [x] `dike-path.webp`
- [x] `dike-split.webp`
- [x] `dike-village.webp`
- [x] `flooded-stair-bend.webp`
- [x] `flooded-stairs-meet.webp`
- [x] `guard-post-stairs.webp`
- [x] `storehouse-boost.webp`
- [x] `storehouse-door.webp`
- [x] `storehouse-push.webp`
- [x] `storehouse-window.webp`
- [x] `village-depart.webp`
- [x] `village-family-jaei.webp`
- [x] `village-first-house.webp`
- [x] `village-house-evacuation.webp`
- [x] `village-reunion.webp`
- [x] `village-window-light.webp`

## Batch 3 — forge, guard-post, storehouse, bridge rescue and dive interaction

48 further graphics, including all six contiguous dive/gaze frames. Calibrated the lantern-glow centers in LandingView for each new dive pose, and the sword grip/scabbard overlays on 19 new cuts where visible. Inspected the old and new scene sets, both repair variants, and six marked lantern centers. Kept original guard-post, guard-post-light and bridge-shout pending until sword/clue/pose fidelity is restored.

- [x] `arrival.webp`
- [x] `beam-five.webp`
- [x] `beam-four.webp`
- [x] `beam-one.webp`
- [x] `beam-three.webp`
- [x] `beam-two.webp`
- [x] `beam-zero.webp`
- [x] `blanket.webp`
- [x] `bridge-blanket.webp`
- [x] `bridge-both-lights.webp`
- [x] `bridge-rope.webp`
- [x] `bridge-second-light.webp`
- [x] `bridge-sword-transfer.webp`
- [x] `call-blanket.webp`
- [x] `call-railing.webp`
- [x] `captain-leaves.webp`
- [x] `carry-blanket.webp`
- [x] `carry-rope.webp`
- [x] `crate-tilt.webp`
- [x] `dike-fork.webp`
- [x] `door-advice.webp`
- [x] `door-lift.webp`
- [x] `door-open.webp`
- [x] `ferryman-relief.webp`
- [x] `flood-relief.webp`
- [x] `guard-post-climb.webp`
- [x] `guard-post-meet.webp`
- [x] `guard-post-path.webp`
- [x] `guard-post-return.webp`
- [x] `guard-post-wait.webp`
- [x] `lane.webp`
- [x] `ledge-flooded.webp`
- [x] `lower-rope.webp`
- [x] `return-to-family.webp`
- [x] `rope-drift.webp`
- [x] `rope-flood.webp`
- [x] `rope-hook.webp`
- [x] `rope-lift-high.webp`
- [x] `rope-lift.webp`
- [x] `rope-window.webp`
- [x] `scratch.webp`
- [x] `sore-hand.webp`
- [x] `two-lanterns.webp`
- [x] `village-ask.webp`
- [x] `village-climb.webp`
- [x] `village-handoff.webp`
- [x] `village-mother.webp`
- [x] `window-exit.webp`

## Batch 4 — bridge rescue, rope throw comic cuts and office pursuit

44 further graphics, including all three individually restyled rope-throw comic cuts with original panel layout and flood/injury variants. Calibrated and visually composited the repair variants for 12 changed cuts. Reviewed wet/dry ledge continuity, rescue props and door/office clues. The guard-post standing, point-cloak, escort-cloak, and office-open remain pending due to clue or costume continuity. The guard-post light clue and bridge shout have been corrected.

- [x] `badge.webp`
- [x] `bar-detail.webp`
- [x] `bridge-shout.webp`
- [x] `captain-lamp.webp`
- [x] `captain-throw.webp`
- [x] `catch-current-high.webp`
- [x] `catch-current.webp`
- [x] `catch-throw-high.webp`
- [x] `catch-throw.webp`
- [x] `chase-alley.webp`
- [x] `chase-back.webp`
- [x] `chase-fork.webp`
- [x] `chase-wall.webp`
- [x] `escort-blanket.webp`
- [x] `fugitive.webp`
- [x] `gate-dark.webp`
- [x] `gate-lit.webp`
- [x] `guard-post-light.webp`
- [x] `haul.webp`
- [x] `hurt-throw-normal.webp`
- [x] `keeper-stands.webp`
- [x] `lamp-raised.webp`
- [x] `lamp-switch.webp`
- [x] `lift-bar.webp`
- [x] `minu-throw-high.webp`
- [x] `minu-throw-normal.webp`
- [x] `office-door.webp`
- [x] `office-flood.webp`
- [x] `office-fork.webp`
- [x] `over-rail.webp`
- [x] `pass-lantern.webp`
- [x] `point-blanket.webp`
- [x] `return-bar.webp`
- [x] `rope-pull.webp`
- [x] `safe-deck.webp`
- [x] `submerged.webp`
- [x] `tree-hit-high.webp`
- [x] `tree-hit.webp`
- [x] `tree-near-high.webp`
- [x] `tree-near.webp`
- [x] `upstream-drop.webp`
- [x] `upstream.webp`
- [x] `wrap-blanket.webp`
- [x] `wrap-cloak.webp`

## Batch 5 — chain repair, pier, bell and gate variants

30 further graphics, including the repaired chain with its connecting ring, tools, wheel poses, correct cloak variants, ordinary-clothed gate keeper and bell/river scenes. Original dimensions and story/interaction semantics preserved. Held back high-water tiles where the generated pier was dry, injured poses without the bandage, or guard-post without visible sword.

- [x] `bell-high.webp`
- [x] `bell.webp`
- [x] `boat-cover.webp`
- [x] `crate-handle.webp`
- [x] `crate-ring.webp`
- [x] `descend-high.webp`
- [x] `descend.webp`
- [x] `escort-cloak.webp`
- [x] `gate-crack.webp`
- [x] `gate-raised.webp`
- [x] `hold-jaei.webp`
- [x] `hold-keeper.webp`
- [x] `hold-lamp.webp`
- [x] `link-gap.webp`
- [x] `linked.webp`
- [x] `office-open.webp`
- [x] `open-window.webp`
- [x] `pier.webp`
- [x] `point-cloak.webp`
- [x] `roles.webp`
- [x] `signal-bell.webp`
- [x] `signal-return-high.webp`
- [x] `signal-return.webp`
- [x] `stay.webp`
- [x] `tools-empty.webp`
- [x] `tools-flood.webp`
- [x] `tools-search.webp`
- [x] `wheel-ready.webp`
- [x] `wheel-stop.webp`
- [x] `wind.webp`

## Batch 6 — office clues, boat rescue and branch outcomes

48 additional graphics. Verified the five-petal badge, broken chain gap and repaired wheel, wet and dry pier/boat scenes, injured hand bandage, distinct branch outcomes and guard introduction. Reviewed the large grid for each scene and retained exact dimensions. Held back guard-post (missing sword) and boat-memory (identity clue revealed too early) until they can be recreated faithfully.

- [x] `boat-adrift.webp`
- [x] `boat-bell.webp`
- [x] `boat-cover-high.webp`
- [x] `boat-exit-high.webp`
- [x] `boat-exit.webp`
- [x] `boat-farewell.webp`
- [x] `boat-moored.webp`
- [x] `boat-peek-high.webp`
- [x] `boat-peek.webp`
- [x] `boat-plea.webp`
- [x] `boat-secure.webp`
- [x] `boat-talk-high.webp`
- [x] `boat-talk.webp`
- [x] `boat-theft.webp`
- [x] `captain-ascent.webp`
- [x] `captain-comfort.webp`
- [x] `chain.webp`
- [x] `dike-party.webp`
- [x] `dike-support.webp`
- [x] `far-dark.webp`
- [x] `far-light.webp`
- [x] `group-seated.webp`
- [x] `group-standing.webp`
- [x] `guard-face.webp`
- [x] `guard-paper.webp`
- [x] `guard-run.webp`
- [x] `keeper-exit.webp`
- [x] `keeper-seated.webp`
- [x] `keeper-support.webp`
- [x] `office-arrival.webp`
- [x] `order-lamp.webp`
- [x] `pier-ascent.webp`
- [x] `pier-high.webp`
- [x] `pier-voices.webp`
- [x] `pin-handoff.webp`
- [x] `pin-reverse.webp`
- [x] `reunion-river.webp`
- [x] `reunion.webp`
- [x] `signal-bell-high.webp`
- [x] `stay-high.webp`
- [x] `street-drained.webp`
- [x] `street-overflow.webp`
- [x] `wheel-locked.webp`
- [x] `wheel-relief.webp`
- [x] `wheel-rupture.webp`
- [x] `wheel-seated.webp`
- [x] `wheel-standing.webp`
- [x] `wind-hurt.webp`

## Batch 7 — guard post, evidence, rescue, warehouse and paper pursuit

65 further graphics. Guard-post sword now visible and both repair variants calibrated; boat memory still conceals identity. Independently rendered the triangular missing heel clue and the two-paper comparison, preserving the clues faithfully. Verified the water-level, door and injury variants. Held back store-glance, cloak-turn and cloak-look because gaze/pose distinctions require a separate redraw.

- [x] `boat-memory.webp`
- [x] `bridge-signal.webp`
- [x] `captain-call.webp`
- [x] `carry-elder.webp`
- [x] `carry-flooded.webp`
- [x] `carry-start-high.webp`
- [x] `carry-start.webp`
- [x] `cloak-back.webp`
- [x] `cloak-memory.webp`
- [x] `cloak-question.webp`
- [x] `cloak-shadow.webp`
- [x] `cloak-tap.webp`
- [x] `crowd-store.webp`
- [x] `desk-key.webp`
- [x] `desk-paper.webp`
- [x] `draft-pair.webp`
- [x] `east-fork.webp`
- [x] `elder-badge.webp`
- [x] `elder-guide.webp`
- [x] `elder-plea.webp`
- [x] `elder-reunion.webp`
- [x] `elder-talk.webp`
- [x] `guard-call.webp`
- [x] `guard-post.webp`
- [x] `letter-captain.webp`
- [x] `letter-gather.webp`
- [x] `letter-wipe.webp`
- [x] `open-drawer.webp`
- [x] `order-handoff.webp`
- [x] `paper-bundle.webp`
- [x] `paper-choice.webp`
- [x] `paper-fall.webp`
- [x] `paper-flight.webp`
- [x] `paper-found.webp`
- [x] `paper-open.webp`
- [x] `paper-pickup.webp`
- [x] `paper-reflection.webp`
- [x] `paper-stairs.webp`
- [x] `paper-taken.webp`
- [x] `paper-trail.webp`
- [x] `porch-flooded.webp`
- [x] `porch-high.webp`
- [x] `porch-low.webp`
- [x] `post-approach.webp`
- [x] `post-departure.webp`
- [x] `report-captain.webp`
- [x] `seal-drawer.webp`
- [x] `seal-ink.webp`
- [x] `signal-hat.webp`
- [x] `signal-hide.webp`
- [x] `signal-note.webp`
- [x] `signal-steps.webp`
- [x] `store-bar.webp`
- [x] `store-duck.webp`
- [x] `store-knock.webp`
- [x] `store-lift.webp`
- [x] `store-listen.webp`
- [x] `store-mother.webp`
- [x] `store-peek.webp`
- [x] `store-push.webp`
- [x] `store-voices.webp`
- [x] `track-door.webp`
- [x] `track-heel.webp`
- [x] `track-search.webp`
- [x] `village-approach.webp`

### Intentionally retained exact text illustrations

- `false-order.webp`: preserve the Korean handwriting, wording and seal as an evidence prop.
- `draft-order.webp`: preserve the incomplete wording and legible Korean handwriting.

## Batch 8 — forge, ledger, alarm, comic panels and closed-gate overlay

70 additional graphics. Verified all three street/player/shop gaze poses and the paper/number/hammer/mark clues. Original comic panel layouts preserved for office-split, free-panels, chase-panels and fix-panels. Replaced the closed-gate overlay with a matching transparent door sprite, calibrated the destination bounds for all 26 bridge variants, and reviewed composite previews (closed gate no longer obscures the entire new background). Added a pure-Java regression test for all 26 bounds. Held back case-open because the new illustration added a number/hammer mark to the seal.

- [x] `alarm-door.webp`
- [x] `alarm-fork.webp`
- [x] `alarm-late.webp`
- [x] `alarm-missed.webp`
- [x] `alarm-porter-empty.webp`
- [x] `alarm-porter.webp`
- [x] `alarm-pursuit.webp`
- [x] `alarm-rescue.webp`
- [x] `alarm-smoke.webp`
- [x] `bridge-gate.webp`
- [x] `case-paper.webp`
- [x] `chase-panels.webp`
- [x] `cloak-look.webp`
- [x] `cloak-turn.webp`
- [x] `fix-panels.webp`
- [x] `forge-brim.webp`
- [x] `forge-bundle.webp`
- [x] `forge-drop.webp`
- [x] `forge-feign.webp`
- [x] `forge-flee.webp`
- [x] `forge-read.webp`
- [x] `forge-relief.webp`
- [x] `forge-rush.webp`
- [x] `forge-startle.webp`
- [x] `forge-ticket.webp`
- [x] `free-panels.webp`
- [x] `key-box.webp`
- [x] `key-empty.webp`
- [x] `key-old.webp`
- [x] `key-shelf.webp`
- [x] `ledger-badge.webp`
- [x] `ledger-clasp.webp`
- [x] `ledger-drawer.webp`
- [x] `ledger-hidden.webp`
- [x] `ledger-knock.webp`
- [x] `ledger-sample.webp`
- [x] `ledger-search.webp`
- [x] `ledger-shown.webp`
- [x] `letter-guard.webp`
- [x] `look-player.webp`
- [x] `look-shop.webp`
- [x] `look-street.webp`
- [x] `office-split.webp`
- [x] `recall-bar.webp`
- [x] `recall-guard.webp`
- [x] `recall-shock.webp`
- [x] `recall-window.webp`
- [x] `report-guard.webp`
- [x] `river-title.webp`
- [x] `seal-captain.webp`
- [x] `seal-guard.webp`
- [x] `smith-alley.webp`
- [x] `smith-cross.webp`
- [x] `smith-grab.webp`
- [x] `smith-knock.webp`
- [x] `smith-offer.webp`
- [x] `smith-read.webp`
- [x] `smith-reunion.webp`
- [x] `smith-signal.webp`
- [x] `smith-talk.webp`
- [x] `smith-tap.webp`
- [x] `store-glance.webp`
- [x] `ticket-mark.webp`
- [x] `ticket-memory.webp`
- [x] `ticket-number.webp`
- [x] `two-book.webp`
- [x] `two-empty.webp`
- [x] `two-pin.webp`
- [x] `two-talk.webp`
- [x] `witness-lock.webp`

### Intentionally retained exact evidence and interaction sheets

- `forgery.webp`: original legible Korean letter and red seal.
- `ledger-page.webp`: preserve the original exact 17th-entry Korean text and name.
- `blank.webp`: preserve the exact paper and stamp-target geometry, already a parchment prop.

## Batch 9 — chapter-one completion and chapter-two fire/escort/alley scenes

64 additional graphics. Completed all chapter-one directly referenced illustration cuts (305 restyled, five exact Korean evidence/target sheets retained), as well as both dynamic fix-panels variants and both remaining empty-handed alarm branch overrides. Reassembled eight composite cuts from already-restyled matching source illustrations with the original panel layout (gate/water and boat outcomes, both chain repair variants), inspected each to preserve story continuity. Regenerated case-open and five remaining comic cuts independently, preserving the seal, paper and gaze clues. All 48 new chapter-two fire/escort/alley illustrations retain the correct handoffs, doors, visible faces and signals.

- [x] `alley-cart.webp`
- [x] `alley-corner.webp`
- [x] `alley-details.webp`
- [x] `alley-empty.webp`
- [x] `alley-face.webp`
- [x] `alley-handoff.webp`
- [x] `alley-hide.webp`
- [x] `alley-knot.webp`
- [x] `alley-listen.webp`
- [x] `alley-pair.webp`
- [x] `alley-push.webp`
- [x] `alley-rope.webp`
- [x] `case-open.webp`
- [x] `drain-panels.webp`
- [x] `drop-panels.webp`
- [x] `escort-alley.webp`
- [x] `escort-crowd.webp`
- [x] `escort-empty.webp`
- [x] `escort-family.webp`
- [x] `escort-fork.webp`
- [x] `escort-glare.webp`
- [x] `escort-grab.webp`
- [x] `escort-late.webp`
- [x] `escort-order.webp`
- [x] `escort-rail.webp`
- [x] `escort-report.webp`
- [x] `escort-reveal.webp`
- [x] `escort-sheath.webp`
- [x] `escort-sleeve.webp`
- [x] `escort-sparks.webp`
- [x] `escort-stairs.webp`
- [x] `escort-trail.webp`
- [x] `escort-turn.webp`
- [x] `escort-wall.webp`
- [x] `escort-warning.webp`
- [x] `fire-arrive.webp`
- [x] `fire-bar.webp`
- [x] `fire-captain.webp`
- [x] `fire-crash.webp`
- [x] `fire-distract.webp`
- [x] `fire-front.webp`
- [x] `fire-gap.webp`
- [x] `fire-handoff.webp`
- [x] `fire-look.webp`
- [x] `fire-lower.webp`
- [x] `fire-open.webp`
- [x] `fire-push.webp`
- [x] `fire-rally.webp`
- [x] `fire-safe.webp`
- [x] `fire-whisper.webp`
- [x] `fire-window.webp`
- [x] `fix-panels-jaei.webp`
- [x] `fix-panels-lamp.webp`
- [x] `follow-panels.webp`
- [x] `late-panels.webp`
- [x] `lock-panels.webp`
- [x] `paper-late-panels.webp`
- [x] `post-panels.webp`
- [x] `ring-panels.webp`
- [x] `take-panels.webp`
- [x] `tie-panels.webp`
- [x] `village-panels.webp`
- [x] `alarm-fork-empty.webp`
- [x] `alarm-pursuit-empty.webp`

## Batch 10 — witness branches, interactive props, ledger and river panorama

56 additional graphics. Reviewed records cart, rope, alley, guard-post and ledger variants as well as witness handoff and pursuit variants, prisoner restraint, lantern extinguishing, sleeve/wrist grasp and release, and burnt ledger continuity. Replaced sword repair detail insets, Jaei palm scratch, movable shutter and ledger, and the river-light panorama. The repositioned flashing signal and touch target use the same coordinates in LandingView. The full entry page uses the original legible Korean ink overlay atop new parchment; reviewed the composite. Original sizes and alpha retained.

- [x] `bound-scabbard.webp`
- [x] `ember-book.webp`
- [x] `ember-panel.webp`
- [x] `ember-row.webp`
- [x] `entry-page.webp`
- [x] `lamp-pan.webp`
- [x] `palm-scratch.webp`
- [x] `record-conceal.webp`
- [x] `record-page.webp`
- [x] `witness-bound.webp`
- [x] `witness-browse.webp`
- [x] `witness-door.webp`
- [x] `witness-dusk.webp`
- [x] `witness-entrance.webp`
- [x] `witness-exchange.webp`
- [x] `witness-flame.webp`
- [x] `witness-flee.webp`
- [x] `witness-fork-empty.webp`
- [x] `witness-fork.webp`
- [x] `witness-free.webp`
- [x] `witness-height.webp`
- [x] `witness-hood.webp`
- [x] `witness-kneel.webp`
- [x] `witness-lamp.webp`
- [x] `witness-offer.webp`
- [x] `witness-pass-empty.webp`
- [x] `witness-pass.webp`
- [x] `witness-question.webp`
- [x] `witness-read-empty.webp`
- [x] `witness-read.webp`
- [x] `witness-release.webp`
- [x] `witness-scorched.webp`
- [x] `witness-shame.webp`
- [x] `witness-show.webp`
- [x] `witness-sleeve.webp`
- [x] `witness-tail.webp`
- [x] `witness-watch.webp`
- [x] `witness-wound.webp`
- [x] `witness-wrist.webp`
- [x] `wrapped-grip.webp`

- [x] `record-drain.webp`
- [x] `record-escape.webp`
- [x] `record-pouch.webp`
- [x] `record-standoff.webp`
- [x] `record-shout.webp`
- [x] `record-spill.webp`
- [x] `record-arrive.webp`
- [x] `record-exit.webp`
- [x] `record-peek.webp`
- [x] `record-untie.webp`
- [x] `record-plan.webp`
- [x] `record-hide.webp`
- [x] `record-entry.webp`
- [x] `record-fall.webp`
- [x] `record-lamp.webp`
- [x] `record-desk.webp`

### Intentionally retained exact evidence/overlay artwork

- `record-note.webp`: exact handwritten Korean order must remain legible.
- `entry-ink.webp`: original Korean entry overlay preserves exact text and coordinates.
- `entry-slip.webp`: exact torn name clue.
- `entry-occupation.webp`: exact burned occupation clue.
- `stamp.webp`: exact red seal and transparent stamping sprite.

## Batch 10 continuation — alley and records

15 additional graphics. Matched guard arrival, scolding, rush, restraints, key count, watch window and paper tearing. Held back record-coins because the small key was missing from the new image.

- [x] `alley-return.webp`
- [x] `alley-scold.webp`
- [x] `alley-rush.webp`
- [x] `search-pouch.webp`
- [x] `search-wrists.webp`
- [x] `shadow-warn.webp`
- [x] `shadow-follow.webp`
- [x] `approach-door.webp`
- [x] `approach-window.webp`
- [x] `record-keys.webp`
- [x] `record-demand.webp`
- [x] `record-free.webp`
- [x] `record-bind.webp`
- [x] `record-read.webp`
- [x] `record-tear.webp`

## Batch 11 — witness, entries, embers and cellar

65 additional graphics. Matched the two coins and brass key clue, witness shots, torn/burnt/absent ledger variants, prison restraints, shutter and fire sequences, and cellar entrance and hidden child scenes. Preserved the distinctive stitched heel print and separate footprints, red flower and unfinished key, both gate handles, the shoe between crates and both boys’ appearances. Checked the existing cloth inset bounds and shoe search touch region on the new art; both still match. Original image dimensions preserved.

- [x] `cellar-arrive.webp`
- [x] `cellar-ash.webp`
- [x] `cellar-blank.webp`
- [x] `cellar-boy.webp`
- [x] `cellar-break.webp`
- [x] `cellar-calm.webp`
- [x] `cellar-cloth.webp`
- [x] `cellar-crates.webp`
- [x] `cellar-descent.webp`
- [x] `cellar-forge.webp`
- [x] `cellar-gate.webp`
- [x] `cellar-greet.webp`
- [x] `cellar-prop.webp`
- [x] `cellar-pull.webp`
- [x] `cellar-room.webp`
- [x] `cellar-tools.webp`
- [x] `cellar-turn.webp`
- [x] `cellar-twins.webp`
- [x] `ember-behind.webp`
- [x] `ember-block.webp`
- [x] `ember-call.webp`
- [x] `ember-char.webp`
- [x] `ember-damaged.webp`
- [x] `ember-distract.webp`
- [x] `ember-grip.webp`
- [x] `ember-hands.webp`
- [x] `ember-open.webp`
- [x] `ember-parry.webp`
- [x] `ember-safe.webp`
- [x] `ember-shout.webp`
- [x] `ember-shutter.webp`
- [x] `ember-table.webp`
- [x] `entry-alley.webp`
- [x] `entry-ash.webp`
- [x] `entry-burnt.webp`
- [x] `entry-captain.webp`
- [x] `entry-cough.webp`
- [x] `entry-cover.webp`
- [x] `entry-drawer.webp`
- [x] `entry-empty.webp`
- [x] `entry-flee.webp`
- [x] `entry-hide.webp`
- [x] `entry-knife.webp`
- [x] `entry-knock.webp`
- [x] `entry-lift.webp`
- [x] `entry-listen.webp`
- [x] `entry-pin.webp`
- [x] `entry-pocket.webp`
- [x] `entry-return.webp`
- [x] `entry-rope.webp`
- [x] `entry-stub.webp`
- [x] `entry-tied.webp`
- [x] `entry-watch.webp`
- [x] `record-coins.webp`
- [x] `witness-chase.webp`
- [x] `witness-cloak.webp`
- [x] `witness-meet.webp`
- [x] `witness-news.webp`
- [x] `witness-outside.webp`
- [x] `witness-pound.webp`
- [x] `witness-rest.webp`
- [x] `witness-secret.webp`
- [x] `witness-shelf.webp`
- [x] `witness-stun.webp`
- [x] `witness-warehouse.webp`

## Batch 11 continuation — entry and ember branches

32 additional graphics: preserved window approach and reaching, pursuit and escape, paper handoff, intact and burned ledger, locked drawer, unlocking with key, guard gaze and oil lamp interactions.

- [x] `ember-bolt.webp`
- [x] `ember-browse.webp`
- [x] `ember-cart-hold.webp`
- [x] `ember-caught.webp`
- [x] `ember-floor.webp`
- [x] `ember-fork.webp`
- [x] `ember-glance.webp`
- [x] `ember-handover.webp`
- [x] `ember-leave.webp`
- [x] `ember-locked.webp`
- [x] `ember-pass.webp`
- [x] `ember-pry.webp`
- [x] `ember-raise-key.webp`
- [x] `ember-rip.webp`
- [x] `ember-smoke.webp`
- [x] `ember-take.webp`
- [x] `ember-tip.webp`
- [x] `ember-unlock.webp`
- [x] `entry-assign.webp`
- [x] `entry-climb.webp`
- [x] `entry-duel.webp`
- [x] `entry-enter.webp`
- [x] `entry-face.webp`
- [x] `entry-help.webp`
- [x] `entry-kneel.webp`
- [x] `entry-partner.webp`
- [x] `entry-reach.webp`
- [x] `entry-soot.webp`
- [x] `entry-split.webp`
- [x] `entry-steps.webp`
- [x] `entry-trail.webp`
- [x] `entry-twist.webp`

## Batch 12 — cellar, river and landing branches

53 additional graphics. Verified the cellar key shapes, lock, cloth, tunnel, river signal and bindings, hidden girl, key memory, concealed rope, red bracelet, wet leaf search background, and boat and captain branch returns. All retain exact original dimensions. Existing paper search touch points remain in muddy ground on the new illustration.

- [x] `cellar-apron.webp`
- [x] `cellar-armory.webp`
- [x] `cellar-file.webp`
- [x] `cellar-hands.webp`
- [x] `cellar-hide.webp`
- [x] `cellar-holder.webp`
- [x] `cellar-key.webp`
- [x] `cellar-locks.webp`
- [x] `cellar-match.webp`
- [x] `cellar-point.webp`
- [x] `cellar-rack.webp`
- [x] `cellar-raid.webp`
- [x] `cellar-register.webp`
- [x] `cellar-ruts.webp`
- [x] `cellar-side.webp`
- [x] `cellar-sleeve.webp`
- [x] `copy-eye.webp`
- [x] `guard-ask.webp`
- [x] `guard-go.webp`
- [x] `guard-meet.webp`
- [x] `knot-guard.webp`
- [x] `knot-hide.webp`
- [x] `knot-plank.webp`
- [x] `knot-talk.webp`
- [x] `lane-pair.webp`
- [x] `lane-wall.webp`
- [x] `loop-boat.webp`
- [x] `loop-dock.webp`
- [x] `other-crate.webp`
- [x] `other-memory.webp`
- [x] `paper-desk.webp`
- [x] `paper-mud.webp`
- [x] `paper-news.webp`
- [x] `paper-scrap.webp`
- [x] `river-alley.webp`
- [x] `river-answer.webp`
- [x] `river-boat.webp`
- [x] `river-cover.webp`
- [x] `river-girl.webp`
- [x] `river-hand.webp`
- [x] `river-hat.webp`
- [x] `river-hide.webp`
- [x] `river-knot.webp`
- [x] `river-lamp.webp`
- [x] `river-meeting.webp`
- [x] `river-order.webp`
- [x] `river-quiet.webp`
- [x] `river-shock.webp`
- [x] `river-sister.webp`
- [x] `river-steps.webp`
- [x] `thread-bridge.webp`
- [x] `thread-red.webp`
- [x] `thread-talk.webp`

## Batch 12 continuation — underground, river escape, ferry, work and landing

64 additional graphics. Exact collage layouts preserved for cellar-choice and river-choice. Reviewed key handoff and damaged handle, ferry map, red hair ribbon, dock collision, boat escape, burnt storehouse and subsequent work scenes. Correct attached/released rope states, bruising and bandage, concealed identities and key geometry maintained. No change to existing action rules.

- [x] `cart-barrier.webp`
- [x] `cart-chase.webp`
- [x] `cart-push.webp`
- [x] `cart-wheel.webp`
- [x] `cellar-alert.webp`
- [x] `cellar-bandage.webp`
- [x] `cellar-banner.webp`
- [x] `cellar-bound.webp`
- [x] `cellar-bruise.webp`
- [x] `cellar-caught.webp`
- [x] `cellar-choice.webp`
- [x] `cellar-flee.webp`
- [x] `cellar-give.webp`
- [x] `cellar-open.webp`
- [x] `cellar-run.webp`
- [x] `cellar-shadow.webp`
- [x] `cellar-think.webp`
- [x] `cellar-three.webp`
- [x] `cellar-tunnel.webp`
- [x] `cellar-warn.webp`
- [x] `copy-iron.webp`
- [x] `copy-promise.webp`
- [x] `dive-fire.webp`
- [x] `dive-sheet.webp`
- [x] `dive-water.webp`
- [x] `ferry-map.webp`
- [x] `ferry-tail.webp`
- [x] `lamp-hut.webp`
- [x] `lamp-shadow.webp`
- [x] `lamp-skiff.webp`
- [x] `river-board.webp`
- [x] `river-caught.webp`
- [x] `river-choice.webp`
- [x] `river-escape.webp`
- [x] `river-light.webp`
- [x] `river-loose.webp`
- [x] `river-shield.webp`
- [x] `river-watch.webp`
- [x] `shed-out.webp`
- [x] `shed-window.webp`
- [x] `skiff-shoe.webp`
- [x] `sodam-cover.webp`
- [x] `sodam-name.webp`
- [x] `sodam-shock.webp`
- [x] `sodam-wrist.webp`
- [x] `trail-cart.webp`
- [x] `trail-fork.webp`
- [x] `trail-taken.webp`
- [x] `whistle-dock.webp`
- [x] `whistle-girl.webp`
- [x] `whistle-hear.webp`
- [x] `whistle-hide.webp`
- [x] `whistle-men.webp`
- [x] `whistle-oar.webp`
- [x] `whistle-post.webp`
- [x] `whistle-run.webp`
- [x] `whistle-tie.webp`
- [x] `work-copy.webp`
- [x] `work-file.webp`
- [x] `work-keys.webp`
- [x] `work-pier.webp`
- [x] `work-report.webp`
- [x] `work-room.webp`
- [x] `work-talk.webp`

## Final batch — river ledger and pier escape branches

32 additional graphics. Reviewed the boatman, scribe, porter and girl identities, intact wrist restraints and release, ledger and actual Korean passenger-book overlay, distant signal and boat direction, crate and tied/empty dock variants, rescued girl and fire continuity. No unresolved artwork remains.

- [x] `ferry-shelter.webp`
- [x] `list-fire.webp`
- [x] `list-jaei.webp`
- [x] `list-porter.webp`
- [x] `log-ask.webp`
- [x] `log-back.webp`
- [x] `log-open.webp`
- [x] `log-page.webp`
- [x] `log-reeds.webp`
- [x] `log-route.webp`
- [x] `log-sail.webp`
- [x] `log-watch.webp`
- [x] `log-write.webp`
- [x] `pier-captive.webp`
- [x] `pier-crate.webp`
- [x] `pier-deal.webp`
- [x] `pier-hands.webp`
- [x] `pier-key.webp`
- [x] `pier-porter.webp`
- [x] `pier-topple.webp`
- [x] `pier-untie.webp`
- [x] `pier-whisper.webp`
- [x] `pier-willing.webp`
- [x] `pier-wind.webp`
- [x] `reed-boat.webp`
- [x] `reed-empty.webp`
- [x] `reed-lost.webp`
- [x] `reed-run.webp`
- [x] `sodam-apart.webp`
- [x] `sodam-fire.webp`
- [x] `sodam-road.webp`
- [x] `sodam-tree.webp`

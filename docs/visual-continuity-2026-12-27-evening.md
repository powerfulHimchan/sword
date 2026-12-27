# Visual continuity and additional interaction QA — 2026-12-27

Base: `7d1f3e5`. Includes the separately tested additional-action quality patch (see [action-quality-2026-12-27.md](action-quality-2026-12-27.md)).

## Artwork and sequence

- Reviewed the 978-image working inventory after applying the action patch. Contact sheets covered 955 nonportrait assets; the reported cuts and adjacent/alternate cuts were checked at larger size. Final WebP decode verification covered 979 assets.
- Character reference: Minu has the same swept chestnut hair throughout the forge departure and guard-post waiting sequence. In same-plane standing cuts Hyeongseo should be approximately 10% taller than Minu excluding her bun, Jaei approximately 20% shorter; perspective and posture can change apparent height. Redrew the forge arrival/request/departure, guard post, handoff and bridge departure, and selected riverside/group scenes. Improved the visibly soft pier ascent and related reunion scenes with independent 608–864 px paintings.
- Sword repair stays independent in each complete branch painting. Grip route: red-brown diamond leather wrapping, no scabbard knot. Scabbard route: charcoal grip and short tan leather knot at the gold collar at the mouth of the scabbard, not on the back strap. The repaired sword is transferred to Hyeongseo before the return/rope scenes. The single-light and two-light bridge departures retain their distinct lantern counts.
- Warehouse opening: same wall aperture and single exterior shutter, no inward double shutter. Redrew rope-hook, blanket, crate tilt, scratch and fire-distraction views. Redrew the bar/cup hand poses and related recall/fire cuts with anatomically connected hands.
- Bell: retain the ornate flared bronze body, top suspension ring and suspended wooden striker. Redrew boat plea, moored and farewell cuts against the bell reference.
- The initial rope lowering and close-up show the free end in air, with the ferryman reaching; only the next current/drift beat shows the rope touching water. Subsequent dialogue retains the submerged/drifting state until pulling raises the tip. Both normal and high-water detail variants are available. The haul action and result use a single continuous rope with hands wrapped around the rope and the rope extending below the railing.
- The bridge gate is not pasted onto the decoded bitmap. Removed the old 26-coordinate gate overlay, including its asset and renderer branch. All normal repair routes select their complete paintings. Repainted the six no-repair-variant rescue/pointing scenes with an integrated closed gate, and synchronized bridge base fallback paintings for the post-repair scenes. The gate remains a distant tiled-roof structure with closed wooden panels, not a flat floating rectangle; later opened-gate scenes remain separate.
- Existing plot branches, Korean evidence writing, save fields, and repair decision semantics are retained. A few legacy base illustrations used only when a post-repair scene is loaded with unrecorded repair now use the corresponding complete dark-grip painting instead of an artificial gate overlay.

## Verification

- 19 JVM regression test programs passed, including 9,630,720 opening-route cases, 112 complete repair illustrations, action cadence/judgment, input regression, and the 26 bridge-cut/ordered rope-state test.
- Android SDK 35 resource linking, Java 17 compilation and D8 conversion passed. All 979 WebP bitmaps successfully decoded, and whitespace checks passed.
- 115 image paths added or updated relative to the base, including the restored interactive cels and replacement base/branch artwork; four retired image paths removed. Not every illustration was repainted; unchanged artwork that read coherently was retained. Visual comparison is not a guarantee of all possible anatomy defects or perspective issues.
- Physical Android playback and measured frame rate still need device testing. No APK distribution was requested in this pass.

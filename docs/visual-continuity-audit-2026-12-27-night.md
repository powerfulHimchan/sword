# Scene-to-scene visual continuity audit — 2026-12-27

Base: 76b8e1a. This is a second visual pass driven by actual playtest feedback, not a new story chapter.

## Review method

- Made ordered contact sheets of every Cut declaration (718 at the start), all 112 repair variants, and 150 remaining WebP assets (action cels, portraits, evidence, reference details). Rechecked the full scene and branch context for issues identified in those sheets and player screenshots.
- Added a reproducible audit tool, tools/visual_review.py. It builds contact sheets in story cut order and with paired repair choices; --trace runs instrumented copies of the existing route regression tests and captures distinct actually traversed effective artwork pairs, including dynamic choices. It does not instrument the app or alter the original tests. The final audit traced 1,298 distinct nonidentical artwork pairs. Reviewed the highest contrast transitions and same-location sequences; close-ups of notes, flashbacks and legitimate camera changes are intentionally retained.
- Each new painting was checked against the actual scene/branch and its adjacent art prior to acceptance. Rejected candidates with duplicated characters, missing people or objects, incorrectly open watergate, or a crossbar blocking the bridge; those images are not included in the app.
- The final image inventory has 988 WebPs. 107 image paths were added or updated, including synchronized full base and repair-specific paintings; nine paths are new. The final story model contains 725 cut declarations and 116 full repair-specific paintings. This is an inventory-wide review and targeted correction, not proof that every visual detail of every route is perfect.

## Corrected continuity

- Bridge: sharpened and matched the dark blue/amber color, line work, character scale and composition in the listen/search, return, two-lantern, arrival, sword handoff, call, rope/blanket, lamp and upstream sequence. Bridge rails remain continuous; Minu runs along the walkway, while Hyeongseo holds the lantern outside the railing. Before handoff Minu carries the sword; afterward Hyeongseo does. Red-brown wrapped grip and tan scabbard knot remain separate complete illustrations. Repainted the dike overview so the lower gate panels are closed before the story opens them.
- Warehouse: the step crate remains level on the floor while only its loose lid tips. The crate and displaced lid remain in the scratch and rope-found cuts. The rope moves from wall hook to Jaei's hands, to Minu's hands, onto the ground, then onto his shoulder. The window shutter opens outward, and the intact crate is also depicted in the alternate door entry. A separate illustration shows wrapping the injured left palm; subsequent visible injury-specific rope-lowering and pull cuts select bandaged artwork while healthy routes select the existing healthy artwork. The blanket is carried only in the door route.
- Fixed the floating peek pose at the refuge warehouse by using hands on the sill and visible foothold on the existing stonework.
- Corrected fire distraction's missing residents and inward shutter depiction; all four animation states retain the crowd, the same opening, and the same bar. The static success and caught dialogue now select their distinct appropriate result cel rather than the same image.
- Watergate office: keeper standing/sitting branches and wheel scenes show the two separated chain ends, same room, and no rain falling through the roof. The seated group now contains Hyeongseo as well as Minu, Jaei, and keeper. Refined the exit, support, pier and dike cuts; pier-empty shows no boat and villagers moving uphill.
- Forge: the blade being sharpened and wiped is one sword, and the separate sheath is visibly empty instead of potentially having an extra hilt. The injured-palm detail depicts the left hand.
- Underground cart route: multiple related cuts and decision panels use shallow worn wheel ruts within the stone floor rather than raised metal rails, no indoor rainfall.
- Rendering: preserve a fixed square viewport for square static paintings, including alternate branches and second-route cuts. Previously per-cut aspect hints could make immediately adjacent paintings change height/zoom (especially on tall phones). Deliberate action/close-up/non-square presentation paths remain separately controlled.

## Reproduce and verify

From the repository root with Python 3/Pillow and JDK 17+:

    python tools/visual_review.py --output build/visual-review
    python tools/visual_review.py --trace --output build/visual-review

The trace is a test-derived sample of real transition pairs, not an automated anatomy or scenery correctness oracle. Use generated pair sheets plus dialogue, prop/character state and phone playthrough to catch subtle defects. All 19 regular JVM regression programs and the independent trace-instrumented suite passed, including 9,630,720 opening route cases and 116 repair paintings. All 988 WebPs decoded. Android SDK 35 resource link, Java 17 compilation and D8 conversion passed. Real-device playback still needs device QA.

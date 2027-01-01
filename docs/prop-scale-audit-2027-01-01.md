# Prop scale / size continuity audit — 2027-01-01

Follow-up to the armory-key adjustment (0474577). Reviewed **all 1,472 WebP
assets** using 31 labeled contact sheets, including alternate chapter routes,
repair variants, action frames and portraits. Enlarged 48 candidate/reference
cuts and compared repeated objects against hands, head size, tools, stairs,
lanterns, door frames and adjacent views. The intent is physically plausible
relative scale, not a fixed screen-space size: perspective, intentional clue
close-ups, heavy watergate components and UI puzzle illustrations are not
automatically defects. Exact in-world measurements are illustrative targets.

## Corrected assets (26)

* **Historical keys and workshop tools (16)** — copy-eye, copy-iron,
  work-original, work-copy, work-file, work-keys, key-file, loan-detail-4,
  smith-back, smith-turn-0, smith-turn-1, smith-seen, loan-cellar-4,
  loan-detail-1, smith-key, smith-depart. Consistent palm-sized keys (~7–9 cm),
  matching dark shafts and floral heads, original chipped rim distinct from
  unchipped copies, three rectangular teeth with distinct heights where
  applicable, broken tooth on failed-copy cut, rough blanks and file scale.
  The four window-observation frames share the same key location, size and
  tabletop. Rejected a draft which put punch dots on the wooden table instead
  of on the metal. The actual key-memory and key-comparison game logic and
  clue diagrams are unchanged.
* **Claim/name tags (5)** — ticket-mark, ticket-number, forge-drop, forge-flee,
  call-tag. Receipt fits in a palm and the front hammer motif and exact
  reverse number 17 remain legible; scale of dropped and held versions matches
  surrounding people/stonework. The separate name tag retains the exact
  vertically written Korean name 민우.
* **Guard badge (3)** — ledger-badge, two-pin, ledger-clasp. Match the existing
  palm reference (~3–4cm diameter), retain flower head, clasp and scratched
  reverse. Reverse inset is on an indoor wooden workbench, rather than
  depicting rain during the indoor conversation.
* **Heavy crate carrying ring (2)** — crate-handle, crate-ring. Reduced
  oversized iron ring to a proportionate heavy-duty handle, approximately
  18–20 cm, with matching mounting plate and attachment axis. Still suitable
  for the existing chain-repair story, not a tiny household door ring.

## Verification

All 26 replacements preserve the existing filenames, dimensions, RGB WebP
format, and tone-grade assignments. Compared before/after full-resolution
crops and rechecked hands, placement, shadows, perspective, frame-to-frame
size, text and clue landmarks. All 1,472 WebPs decode; all 16 regression suites
passed (including route/choice/save/restore checks); Android resource linking,
Java compilation, and D8 passed. No story, UI, action thresholds, or save
state changes. Physical phone playback was not performed.

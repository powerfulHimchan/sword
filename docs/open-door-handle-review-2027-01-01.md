# Open-door pull-ring review — 2027-01-01

Base main: `b8e026e2106e193c3bf2ee77e83c691d73c7e308` (chapter 3A finale).

## Scope and acceptance
- Screened all 1,461 WebP assets, including the 116 sword-repair branch paintings and interaction frames; expanded 176 likely door/gate views to compare closed, open and partially closed states.
- A ring is attached to the actual leaf, near its free edge opposite the hinge; on a closed double gate the two rings sit alongside the meeting seam. In open views, perspective, surface angle and scale follow the leaf. Obscured hardware stays obscured; a hinge, hasp, bar bracket or lock is not confused with a pull ring.
- Corrected 14 paintings. Rejected generated alternatives that put a ring on a doorway jamb, moved it to another leaf, overlapped a person, or changed the door swing. Confirmed character count, door position, corridor, props and lighting in accepted cuts. Existing doors with a consistent bar/hasp and no visible pull ring were not given invented hardware.
- No changes to story, branch knowledge, choices, save schema or motion sequence.

## Modified paintings
| Group | Files | Correction |
| --- | --- | --- |
| Chapter 3A final corridor | finale-gate-meet, finale-gate-talk, finale-gate-trace, depart-escort-pass | Pulls closer to free edges of each gate leaf; matched height and door face; restored missing pair on earlier open gate. |
| Transfer corridor | transfer-escort-empty, transfer-escort-gate | Closed paired gate has two symmetric pulls near meeting seam. In moving group view the correct free-edge pull is hidden by the walking man; removed the hinge-side ring. |
| Courtyard exit | outlet-clear-pair, outlet-clear, outlet-dosik-go, outlet-pair, outlet-solo | Moved both pulls from hinge side to free edges, restored missing pulls in the departure cut. Compared with closed gate and retained separate solo/accompanied outcomes. |
| Earlier door close-ups | back-other-6, back-shop-8, echo-back-door | Repositioned ring and plate on the same wooden leaf closer to free edge, preserving opening, hand and person. |

All names refer to `app/src/main/assets/<name>.webp`. All 14 replacements decode in RGB WebP at their original dimensions. No corresponding grip/scabbard variant paths exist for these assets; existing variant art remains intact.

## Validation
- All 1,461 WebPs decoded; changed asset dimensions and modes match their prior assets.
- Sixteen runnable JVM regression suites passed; story and asset references remain intact.
- Android resource compilation/link, Java compilation and D8 succeeded.
- No physical Android device playback or APK requested in this task.

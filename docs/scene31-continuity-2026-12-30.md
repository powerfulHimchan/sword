# Chapter 3A, scene 31 — 갈라진 길

Base: c23ffc7 (scene 30 revised straight corridor and yard). Continue all three scene-30 saved endpoints without changing prior decisions. Scene 31 is the sixth 3A choice, with separate exterior and interior prompts (5 seconds). Each prompt has two intentional choices and timeout.

## Entry and endpoint contract

| Scene 30 outcome | Scene 31 start | TRACE | CHECK | TIMEOUT |
| --- | --- | --- | --- | --- |
| EXIT | Outside, left recessed low wall; move along buildings toward the distant delivery house | At right delivery doorway; two parcels placed inside; directly hears that the location will be emptied at daybreak | Pass through left open pedestrian gate, now in unknown street; no delivery information | Still near corner; right delivery door closed, left gate open; no delivery information |
| STAY | Underground alone; gate closed, keeper walked right. Cross central corridor and enter right arch | At foot of stairs; sees keeper and second man on landing and hears keeper must return to check the rooms | At left room door; sees two unknown men seated behind full-height iron partition; no knowledge of guard upstairs | Keeper went up then returned and closed the room door; Minu remains near entrance, neither discovery |
| TIMEOUT | Underground; keeper suspicious. A voice from right redirects him; wait, cross only after his departure | Same new stairs discovery, companion only if freed in scene 27 | Same new room discovery, companion only if freed in scene 27 | Same missed opportunities, companion only if freed in scene 27 |

Dosik accompanies Minu after EXIT or TIMEOUT only if RELEASE was chosen in scene 27. After STAY, he has left to seek Hyeongseo; the story does not claim he reached her. The viewpoint cuts are explicitly what Minu (and where applicable Dosik) see; they are outside the frame and follow the stated physical movement. No cross-branch imported information. Neither exterior nor upper stairs are identified as the East Gate. The two new prisoners are not the previously seen captive and no identities are presumed. The daybreak delivery order is a newly heard fact only for exterior TRACE, not the scene-29 bell clue; Manbok being moved is Minu's concern, not a confirmed fact. No rescue or help is claimed prematurely. Earlier repair, key, cargo, anvil and held-person choices remain intact.

## Artwork inspection

Eight new full paintings, 610x610 RGB WebP. Compared alongside actual scene-30 final art (not older road variants).
- The outdoor lane has straight parallel curbs up to a clearly defined junction; the two carriers retain blue-gray and brown coats and one tan parcel each. Right store door opens outward and closes in its frame; left pedestrian gate stays open. The close-up shows precisely two rounded parcels on the floor, hands empty, receiving man, no rain inside. New street has a distinct far end, varied houses and finite continuous straight paving rather than an endless repeating corridor.
- Underground corridor is entered through the prior right arch. Straight side walls, flush stone pavement, no rain or wheel tracks. The left arched door opens inward on right hinges and shuts flush in the same opening; table, bowl, jug, wall lamp and door hardware remain visible in the interior view.
- Revised staircase cut makes the upper landing visibly flat and deep enough for both adults, with a right-hand passage, correct foot contact and uniform stairs. Keeper retains gray coat and fitted cap. Two men are on one plane, with natural arms and proportions.
- Revised holding room has compact scale, both seated men's legs and hands present, bar shadows and occlusion in correct order. Bars span vault to floor; lock moved opposite the gate hinges. No bars pass through their bodies.
- Open/closed views retain shared display grades (yard and hall groups). Exterior vs warm interior lighting is intentional. Final inspection at source and reduced size, with corrections before merge.

## Regression and implementation

New PassageChoice saved as chapter_3a_passage_choice, defaults to UNRECORDED for existing saves. Rewind first to its route-specific prompt then scene 30, and restart resets it. Existing Beat names and positions preserved by appending new beats. Five playtest shortcuts cover companion, solo, stay and both timeout entry cases.
- 37,908 prior scene-30 results; 113,724 scene-31 outcomes, 707,616 beat restore checks, 24 distinct new beats, 243 preview combinations.
- Android resource link, Java 17 compilation and D8 conversion passed; actual phone gameplay and APK packaging not performed in this request.
- Scene 31 endpoints intentionally await scene 32. Exterior TRACE remains outside the right door; CHECK outside the small gate; TIMEOUT still at the corner. Interior TRACE at the stairs before retreating; CHECK outside the holding room; TIMEOUT at the entry shadow after keeper passed. Preserve these positions and branch knowledge.

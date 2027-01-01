#!/usr/bin/env python3
"""Measure scene colors and write artwork-display calibration metadata.

Does NOT rewrite any artwork. The Android renderer applies the listed 4x5
color matrix only while drawing a scene bitmap. Exact clue/portrait/flashback
art stays at identity. Related repair variations and motion cels share a
single grade, so an animated transition never has a per-frame tone jump.
Requires Pillow and numpy.
"""
from pathlib import Path
from collections import defaultdict
import argparse, json
import numpy as np
from PIL import Image

ROOT=Path(__file__).resolve().parents[1]
ASSETS=ROOT/'app/src/main/assets'
PROTECTED={
 'badge','pin-reverse','ledger-badge','ledger-clasp','ledger-page','ticket-mark','ticket-number',
 'false-order','draft-order','forgery','record-note','entry-page','entry-ink','entry-slip',
 'entry-occupation','ember-book','ember-panel','blank','stamp','wrapped-grip','bound-scabbard',
 'palm-scratch','cellar-blank','cellar-cloth','cellar-key','cellar-match','track-heel',
 'thread-red','record-keys','work-keys','copy-iron','work-copy','work-original','key-file',
 'key-old','key-box','key-pass','key-wrist','skiff-shoe','paper-bundle','paper-reflection',
 'paper-late-panels','paper-mud','paper-scrap','paper-open','record-page','entry-stub',
 'entry-burnt','other-memory','cloak-memory','boat-memory','ticket-memory',
 'smith-lesson','witness-dusk','witness-hood','cellar-apron','cellar-register','hut-band',
 # Later exact clues, filing states and sunset recollections.
 'echo-paper','echo-vault-3','echo-vault-4','echo-vault-5','echo-vault-6',
 'echo-chest-2','echo-chest-3','echo-chest-4','echo-chest-5','echo-chest-6','echo-chest-8',
 'back-bench-5','back-bench-6','back-bench-8','gone-token',
 'loan-detail-1','loan-detail-2','loan-detail-4','loan-detail-6','loan-detail-7','loan-detail-8','loan-detail-9',
 'call-clear','call-faint','call-erased','call-letter','call-tag','call-print',
 'call-river-3','call-dusk-1','call-roll-1','call-roll-2','call-continuity-3',
}
# Common display grades for every cel in a continuous action; static starting
# and result shots are included where the image itself is part of the sequence.
ANIM={
 'haul':('effort-haul-', 'haul'),
 'door':('effort-door-', 'fire-push'),
 'handles':('effort-handles-', 'cellar-pull'),
 'crate':('effort-crate-', 'pier-crate'),
 'cart':('effort-cart-', 'cart-push'),
 'carry':('effort-carry-', 'carry-start','carry-elder','carry-flooded'),
 'watch-shop':('watch-shop-',),
 'watch-boat':('watch-boat-',),
 'rowing':('rowing-', 'whistle-oar'),
 'beam':('beam-',),
 'distract':('distract-', 'fire-distract'),
 'strike':('strike-',),
 'smith-turn':('smith-turn-','smith-back','smith-seen'),
 'dock-haul':('dock-haul-', 'dock-haul'),
 # All three boats share a grade so color cannot accidentally act as the clue.
 'call-boats':('call-trial-1','call-trial-2','call-trial-3'),
 'hide-pair1':('gone-hide-1','gone-hide-2'),
 'hide-pair2':('gone-hide-3','gone-hide-4'),
 'hide-pair3':('gone-hide-5','gone-hide-6'),
}
BLUE_TARGET=0.235
CHROMA_TARGET=0.215
W=np.array([.2126,.7152,.0722])

def clip(x,a,b):return float(np.clip(x,a,b))
def group(name):
 stem=Path(name).stem
 if name.startswith('portraits/') or stem in PROTECTED:return 'protected:'+name
 for g,prefixes in ANIM.items():
  if any(stem.startswith(p) if p.endswith('-') else stem==p or stem.startswith(p+'-high') for p in prefixes):
   return 'animation:'+g
 if name.startswith('repair/'):stem=stem.removesuffix('-grip').removesuffix('-scabbard')
 # Scene 36 takes place along the established exterior and lower work corridors.
 if stem.startswith(('transfer-cart-', 'depart-cart-', 'finale-cart-')): return 'scene:cross-right'
 if stem.startswith(('transfer-note-', 'depart-note-', 'finale-note-')): return 'scene:cross-market'
 if stem.startswith(('transfer-office-', 'depart-office-', 'finale-office-')): return 'scene:cargo-follow'
 if stem.startswith(('transfer-escort-', 'depart-escort-', 'finale-elder-', 'finale-gate-')): return 'scene:passage-hall'
 # A different bandage or possession must not introduce a new color cast.
 stem={'list-jaei-hurt':'list-jaei', 'paper-desk-hurt':'paper-desk',
       'pass-lantern-hurt':'pass-lantern', 'river-meeting-bundle':'river-meeting', 'dawn-injured':'dawn-captain', 'road-gate':'road-fork', 'road-side':'road-fork', 'hold-cell':'hold-hall', 'hold-release':'hold-hall', 'hold-escape':'hold-hall', 'hold-guard':'hold-hall', 'hold-escort':'hold-hall', 'hold-suspect':'hold-hall', 'cargo-depart':'cargo-room', 'cargo-empty':'cargo-room', 'cargo-late':'cargo-room', 'cargo-open':'cargo-room', 'cargo-refuge':'cargo-room', 'anvil-pair':'anvil-hall', 'anvil-closed':'anvil-hall', 'anvil-closed-pair':'anvil-hall', 'anvil-alone':'anvil-work', 'anvil-signal':'anvil-work', 'anvil-listen':'anvil-work', 'outlet-pair':'outlet-solo', 'outlet-clear':'outlet-solo', 'outlet-clear-pair':'outlet-solo', 'outlet-dosik-go':'outlet-solo', 'outlet-late':'outlet-solo', 'outlet-late-pair':'outlet-solo', 'outlet-stay':'outlet-solo', 'outlet-yard-pair':'outlet-yard', 'passage-yard-empty':'passage-yard', 'passage-hall-empty':'passage-hall', 'trust-point':'trust-neighbor', 'trust-closed':'trust-neighbor', 'trust-tag-clear':'trust-tag-talk', 'trust-tag-take':'trust-tag-talk', 'trust-tag-one':'trust-tag-talk', 'trust-tag-watch':'trust-tag-talk', 'trust-tag-empty':'trust-tag-talk', 'cross-last-tag':'trust-tag-talk', 'cross-lantern':'trust-neighbor', 'cross-empty':'trust-neighbor', 'cross-porter':'passage-hall', 'cross-cell-door':'passage-hall', 'cross-check':'passage-stairs', 'turn-cart-load':'cross-right','turn-cart-follow':'cross-right','turn-cart-inside':'cross-right','turn-cart-closed':'cross-right','turn-guard-wait':'cross-market','turn-guard-talk':'cross-market','turn-guard-paper':'cross-market','turn-guard-follow':'cross-market','turn-stair-wait':'passage-stairs','turn-stair-admit':'passage-stairs','turn-stair-block':'passage-stairs','turn-stair-down':'passage-hall','turn-cell-move':'passage-hall','turn-cell-follow':'passage-hall','turn-cell-room':'passage-cell','turn-cell-lock':'passage-hall','lead-stair-clear':'passage-stairs', 'lead-stair-store':'passage-stairs', 'lead-stair-keeper':'passage-stairs', 'lead-stair-return':'passage-hall', 'lead-cell-key':'passage-hall', 'lead-cell-empty':'passage-hall', 'lead-cell-peek':'passage-cell', 'lead-cell-follow':'cargo-follow', 'lead-cart-split':'cross-right', 'lead-cart-empty':'cross-right', 'lead-cart-rear':'cross-right', 'lead-cart-yard':'cross-right', 'lead-guard-pause':'cross-market', 'lead-guard-ask':'cross-market', 'lead-guard-post':'cross-market', 'lead-guard-empty':'cross-market', 'approach-window':'guardhouse-shutter', 'record-peek':'guardhouse-shutter', 'record-hide':'guardhouse-shutter', 'ember-shout':'guardhouse-shutter', 'ember-leave':'guardhouse-shutter', 'ember-shutter':'guardhouse-shutter', 'witness-secret':'forge-hatch', 'cellar-room':'forge-hatch', 'cellar-hatch-choice':'forge-hatch', 'gone-names-2':'gone-names-1'}.get(stem,stem)
 return 'scene:'+stem

def read(p):
 with Image.open(p) as im:
  im.load()
  return np.asarray(im.convert('RGB').resize((128,128),Image.Resampling.BOX),dtype=np.float32)/255

def masks(m):
 r,g,b=np.moveaxis(m,2,0); l=m@W
 blue=(b-r>.035)&(b-g>.02)&(l>.045)&(l<.75)
 warm=(r-b>.10)&(g-b>.025)&(l>.10)&(l<.94)
 return blue,warm,l

def stats(m):
 b,w,l=masks(m);chr=np.ptp(m,axis=2);delta=m[:,:,0]-m[:,:,2]
 med=lambda v,mask,default:float(np.median(v[mask])) if mask.any() else default
 return np.array([b.mean(),med(l,b,BLUE_TARGET),med(chr,b,CHROMA_TARGET),
                  w.mean(),med(chr,w,.33),med(delta,b,-.20),med(delta,w,.30),l.mean()])

def grade(g,stat):
 bfrac,bl,bc,wfrac,wc,bdelta,wdelta,mean=stat
 if g.startswith('protected:'):return (1.,0.,0.,'protected')
 if bfrac>=.23:
  maxsat=clip(.425/max(wc,.15),1.06,1.30) if wfrac>.1 else 1.30
  sat=clip(1+.72*(CHROMA_TARGET/max(bc,.06)-1),.98,maxsat)
  d=clip(.70*(BLUE_TARGET-bl),-.078,.058)
  mix=clip(d/min(bdelta-wdelta,-.12),-.17,.17)
  bias=clip(-mix*wdelta,-.055,.055)
  return (sat,mix,bias,'cool-scene')
 if wfrac>=.20:
  sat=clip(1+.40*(.35/max(wc,.10)-1),.95,1.12)
  # Do not flatten the distinct fire/indoor/daylight illumination.
  bias=clip((.31-mean)*.25,0,.025) if mean<.28 else 0.
  return (sat,0.,bias,'warm-scene')
 return (1.,0.,0.,'neutral')

def transform(m,s,k,b):
 l=m@W
 shift=k*(m[:,:,0]-m[:,:,2])+b
 return np.clip(s*m+(1-s)*l[:,:,None]+shift[:,:,None],0,1)

def main():
 p=argparse.ArgumentParser();p.add_argument('--output',type=Path,default=ASSETS/'scene-tone.tsv')
 p.add_argument('--report',type=Path); p.add_argument('--edges',type=Path,help='Traced actual artwork pairs from visual_review.py'); args=p.parse_args()
 files={str(x.relative_to(ASSETS)):x for x in sorted(ASSETS.rglob('*.webp'))}
 samples={}; info={}; groups=defaultdict(list)
 for n,f in files.items():
  m=read(f); samples[n]=m; info[n]=stats(m);groups[group(n)].append(n)
 profiles={}
 for g,names in groups.items():
  # Equivalent files (legacy base and a repair branch) do not double-weight a source.
  med=np.median([info[n] for n in names],axis=0)
  profiles[g]=grade(g,med)
 rows=['# scene-tone-v1: path\tsaturation\tcool-warm mix\tbias (normalized RGB); identity leaves source unchanged']
 before=[];after=[];chroma_before=[];chroma_after=[];recs=[]; cool={}
 for n in files:
  g=group(n); s,k,b,cls=profiles[g]; s,k,b=[round(v,5) for v in (s,k,b)]
  rows.append(f'{n}\t{s:.5f}\t{k:.5f}\t{b:.5f}')
  m=samples[n]; blmask,_,l=masks(m)
  if cls=='cool-scene' and blmask.any():
   adjusted=transform(m,s,k,b)
   now=float(np.median(l[blmask])); new=float(np.median((adjusted@W)[blmask]))
   cb=float(np.median(np.ptp(m,axis=2)[blmask])); ca=float(np.median(np.ptp(adjusted,axis=2)[blmask]))
   before.append(now);after.append(new);chroma_before.append(cb);chroma_after.append(ca)
   cool[n]=(now,new,cb,ca)
   recs.append(dict(asset=n,blue_before=round(now,4),blue_after=round(new,4),chroma_before=round(cb,4),chroma_after=round(ca,4),saturation=s,mix=k,bias=b))
 args.output.parent.mkdir(parents=True,exist_ok=True);args.output.write_text('\n'.join(rows)+'\n')
 def dev(xs):return float(np.mean(np.abs(np.array(xs)-BLUE_TARGET)))
 result=dict(total=len(files),profiles=len(profiles),adjusted=sum(grade(group(n),np.median([info[k] for k in groups[group(n)]],axis=0))[:3]!=(1.,0.,0.) for n in files),
             protected=sum(group(n).startswith('protected:') for n in files),cool_samples=len(before),
             mean_blue_luminance_deviation_before=round(dev(before),5),
             mean_blue_luminance_deviation_after=round(dev(after),5), target=BLUE_TARGET,
             mean_blue_chroma_deviation_before=round(float(np.mean(np.abs(np.array(chroma_before)-CHROMA_TARGET))),5),
             mean_blue_chroma_deviation_after=round(float(np.mean(np.abs(np.array(chroma_after)-CHROMA_TARGET))),5),chroma_target=CHROMA_TARGET)
 if args.edges:
  pairs={tuple(line.split('\t')[:2]) for line in args.edges.read_text().splitlines() if line}
  related=[(cool[a],cool[b]) for a,b in pairs if a in cool and b in cool]
  if related:
   result.update(traced_cool_pairs=len(related),
    mean_adjacent_blue_luminance_before=round(float(np.mean([abs(a[0]-b[0]) for a,b in related])),5),
    mean_adjacent_blue_luminance_after=round(float(np.mean([abs(a[1]-b[1]) for a,b in related])),5),
    mean_adjacent_blue_chroma_before=round(float(np.mean([abs(a[2]-b[2]) for a,b in related])),5),
    mean_adjacent_blue_chroma_after=round(float(np.mean([abs(a[3]-b[3]) for a,b in related])),5))
 if args.report:
  args.report.parent.mkdir(parents=True,exist_ok=True);args.report.write_text(json.dumps(dict(summary=result,cool_artwork=recs),indent=2)+'\n')
 print(json.dumps(result))
if __name__=='__main__':main()

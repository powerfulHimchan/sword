#!/usr/bin/env python3
"""Reproduce the visual review without changing Android runtime behavior.

Creates ordered cut, repair, auxiliary, and optionally actual route transition
contact sheets. Requires Pillow; --trace also requires a JDK 17+ on PATH.
"""
import argparse
import json
from pathlib import Path
import re
import subprocess
import tempfile
from PIL import Image, ImageDraw

ROOT = Path(__file__).resolve().parents[1]
JAVA = ROOT / 'app/src/main/java/com/powerfulhimchan/sword'
ASSETS = ROOT / 'app/src/main/assets'

def sheet(names, out, w=190, cols=5):
    rows = (len(names) + cols - 1) // cols
    im = Image.new('RGB', (cols*w, rows*(w+32)), (25,25,30))
    draw = ImageDraw.Draw(im)
    for i, (label, name) in enumerate(names):
        x, y = (i%cols)*w, (i//cols)*(w+32)
        with Image.open(ASSETS/name) as art:
            art.thumbnail((w,w)); im.paste(art, (x+(w-art.width)//2, y+(w-art.height)//2))
        draw.text((x+3,y+w+2),label[:29],fill='white')
        draw.text((x+3,y+w+15),label[29:58],fill='white')
    im.save(out, quality=89)

def trace(out):
    """Instrument copies of existing regression tests, not production code.
    Captures actual cut/repair pairs across dialogue advances, explicit
    choice/action statements and recursive OpeningRoutesTest branches.
    Incidental test setup jumps are not treated as transitions."""
    edges = (out/'transitions.tsv').resolve()
    edges.unlink(missing_ok=True)
    with tempfile.TemporaryDirectory(prefix='sword-audit-') as tmp:
        tmp=Path(tmp)
        classes=tmp/'classes'; classes.mkdir()
        for src in sorted((ROOT/'tests').glob('*.java')):
            s=src.read_text()
            s=re.sub(r'\b(\w+)\.beat\s*=\s*(\w+(?:\.beat)?)\.next\(\1\);',
                     r'VisualTransitionAudit.advance(\1, \2);',s)
            # Single-statement blocks preserve if/for semantics.
            s=re.sub(r'^(\s*)(\w+)\.(choose\w+|finishAction)\(([^;]*?)\);\s*$',
                     r'\1{ VisualTransitionAudit.start(\2); \2.\3(\4); VisualTransitionAudit.end(\2); }',s,flags=re.M)
            if src.name=='OpeningRoutesTest.java':
                s=s.replace('paths += walk(next, path.clone()', 'VisualTransitionAudit.record(s, next);\n                    paths += walk(next, path.clone()')
            (tmp/src.name).write_text(s)
        files=['OpeningStory','RescueTimer','SceneAction','SwordLeather','SecondMinu','BorrowedName','DoNotAnswer','Returned','Erased','RollCall','BeforeDawn','PierTrial','MotionFrames','SceneTone']
        subprocess.run(['javac','-d',str(classes),*[str(JAVA/(n+'.java')) for n in files],str(ROOT/'tools/VisualTransitionAudit.java'),*[str(p) for p in tmp.glob('*.java')]],check=True,cwd=ROOT)
        for p in sorted(tmp.glob('*Test.java')):
            if 'static void main' not in p.read_text(): continue
            subprocess.run(['java','-ea',f'-Dsword.visualAudit={edges}','-cp',str(classes),f'com.powerfulhimchan.sword.{p.stem}'],check=True,cwd=ROOT)
    rows=sorted(set(edges.read_text().splitlines()))
    edges.write_text('\n'.join(rows)+'\n')
    return edges

def main():
    p=argparse.ArgumentParser()
    p.add_argument('--output',type=Path,default=ROOT/'build/visual-review')
    p.add_argument('--trace',action='store_true')
    p.add_argument('--edges',type=Path,help='Previously captured transitions.tsv')
    args=p.parse_args(); out=args.output.resolve(); out.mkdir(parents=True,exist_ok=True)
    s=(JAVA/'OpeningStory.java').read_text()
    block=s.split('    enum Cut {',1)[1].split('        final String asset;',1)[0]
    cuts=re.findall(r'^\s*([A-Z][A-Z_0-9]+)\("([^"]+\.webp)",\s*"([^"]+)"\)',block,re.M)
    repair=[x for x in cuts if (ASSETS/('repair/'+x[1].replace('.webp','-grip.webp'))).exists()]
    for i in range(0,len(cuts),25):
        sheet([(f'{j+i:03d} {name}',asset) for j,(name,asset,_) in enumerate(cuts[i:i+25])],out/f'cut-{i//25:02d}.jpg')
    for i in range(0,len(repair),12):
        names=[(name+' '+tag,'repair/'+asset.replace('.webp',suffix+'.webp')) for name,asset,_ in repair[i:i+12] for tag,suffix in [('G','-grip'),('S','-scabbard')]]
        sheet(names,out/f'repair-{i//12:02d}.jpg',220,4)
    indexed={x[1] for x in cuts}
    others=sorted(str(f.relative_to(ASSETS)) for f in ASSETS.rglob('*.webp') if str(f.relative_to(ASSETS)) not in indexed and 'repair/' not in str(f.relative_to(ASSETS)))
    for i in range(0,len(others),25):sheet([(n,n) for n in others[i:i+25]],out/f'extra-{i//25:02d}.jpg')
    # Validate all images decode before producing the inventory.
    for f in ASSETS.rglob('*.webp'):
        with Image.open(f) as art: art.load()
    edgefile=trace(out) if args.trace else args.edges
    pairs=[]
    if edgefile:
        pairs=sorted({tuple(line.split('\t')[:2]) for line in edgefile.read_text().splitlines() if line})
        # Each row compares pairs in actual traversal order (left to right).
        for i in range(0,len(pairs),12):
            names=[(f'{i+j:04d} {tag} {n}',n) for j,(a,b) in enumerate(pairs[i:i+12]) for tag,n in [('from',a),('to',b)]]
            sheet(names,out/f'edge-{i//12:03d}.jpg',235,4)
    data={'cuts':cuts,'repair':repair,'extra':others,'actual_transition_pairs':pairs}
    (out/'inventory.json').write_text(json.dumps(data,ensure_ascii=False,indent=2))
    print(f'Visual review: {len(cuts)} cuts, {len(repair)*2} repair paintings, {len(others)} auxiliary images, {len(pairs)} traced pairs')

if __name__=='__main__': main()

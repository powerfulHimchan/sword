#!/usr/bin/env python3
"""Compare scene-19 saved position/result/decision compatibility with an earlier commit.

Run at the repository root with JDK 17+ on PATH. Both versions' Java code
is compiled into temporary directories. RiverTest visits every continuation
and the test-only instrumentation records the script position and control
state. Existing scene-19 assets must still exist in the current checkout.
Production code and the working tree are not changed.
"""
from pathlib import Path
import argparse
import subprocess
import tempfile

ROOT = Path(__file__).resolve().parents[1]
JAVA = Path('app/src/main/java/com/powerfulhimchan/sword')
CLASSES = ('OpeningStory','RescueTimer','SceneAction','SwordLeather','SecondMinu',
           'PierTrial','MotionFrames','SceneTone')

def git(*args):
    return subprocess.check_output(['git', *args], cwd=ROOT).decode()

def instrument(text):
    substitutions = [
        ('private static int paths, outcomes;', '''private static int paths, outcomes;
    private static final java.util.TreeSet<String> compat = new java.util.TreeSet<>();'''),
        ('        cuts.add(scene.card().image);', '''        String key = story.beat + "|" + story.riverChoice + "|" + story.bankChoice + "|" + story.bankOutcome
                + "|" + story.whistleChoice + "|" + story.whistleOutcome + "|" + story.landingChoice + "|" + story.landingOutcome
                + "|" + story.boatChoice + "|" + story.duty + "|" + scene.save() + "|" + scene.playing() + "|" + scene.choosing() + "|" + scene.finished();
        compat.add(key);
        cuts.add(scene.card().image);'''),
        ('        System.out.println("PASS scene 19:', '''        try { java.nio.file.Files.write(java.nio.file.Path.of(System.getProperty("compat.path")), compat); }
        catch (java.io.IOException e) {throw new java.io.UncheckedIOException(e);}
        System.out.println("PASS scene 19:''')
    ]
    for old,new in substitutions:
        if text.count(old) != 1:
            raise ValueError("Scene-19 test shape changed; update the save probe")
        text = text.replace(old,new,1)
    return text

def probe(directory, revision):
    directory.mkdir()
    classes = directory/'classes'
    classes.mkdir()
    paths = [JAVA/(name+'.java') for name in CLASSES]
    if revision:
        paths += [Path(name) for name in git('ls-tree','-r','--name-only',revision,'tests').splitlines()
                  if name.endswith('.java')]
    else:
        paths += [p.relative_to(ROOT) for p in sorted((ROOT/'tests').glob('*.java'))]
    for path in paths:
        text = git('show',revision+':'+str(path)) if revision else (ROOT/path).read_text()
        if path.name == 'SecondMinuTest.java':
            text = instrument(text)
        (directory/path.name).write_text(text)
    subprocess.run(['javac','-d',str(classes),*[str(p) for p in directory.glob('*.java')]],check=True,cwd=ROOT)
    states = directory/'states.tsv'
    subprocess.run(['java','-ea','-Dcompat.path='+str(states),'-cp',str(classes),
                    'com.powerfulhimchan.sword.RiverTest'],check=True,cwd=ROOT)
    return set(states.read_text().splitlines())

def main():
    parser=argparse.ArgumentParser()
    parser.add_argument('baseline',help="Earlier Git revision to compare against")
    args=parser.parse_args()
    with tempfile.TemporaryDirectory(prefix='sword-save-audit-') as path:
        root=Path(path)
        old=probe(root/'base',args.baseline)
        new=probe(root/'current',None)
        print(f"Previous save positions: {len(old)}; current save positions: {len(new)}")
        if old != new:
            print(f"Removed: {len(old-new)}; added: {len(new-old)}")
            for example in sorted(old-new)[:5]:
                print("Previous state missing:",example)
            raise SystemExit(1)
        print("PASS: identical scene-19 page, control and decision states")

if __name__=='__main__':
    main()

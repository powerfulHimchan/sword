package com.powerfulhimchan.sword;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;

import static com.powerfulhimchan.sword.SceneAction.Kind.*;
import static com.powerfulhimchan.sword.SceneAction.Result.*;

/** Regressions for render cadence, touch dispatch and all additional cels. */
public final class ActionQualityTest {
    public static void main(String[] args) {
        if (!ActionQualityTest.class.desiredAssertionStatus()) throw new IllegalStateException("Run with -ea");
        markerJudgment();
        clockAndTaps();
        frameCadence();
        dragAndRestore();
        trialCues();
        artwork();
        System.out.println("PASS action frame sequences, visual timing, input de-duplication, cadence, drag and 46 new assets");
    }

    private static SceneAction start(SceneAction.Kind kind) {
        SceneAction a = new SceneAction(kind, 0, 0);
        a.tick(0);
        return a;
    }

    private static void markerJudgment() {
        // Displayed marker is authoritative even if the next model update is late.
        SceneAction a = start(STRIKE);
        a.tick(1100);
        assert a.position() > SceneAction.RIGHT;
        a.strikeAt(.50f);
        assert a.result() == SUCCESS;
        a = start(DISTRACT);
        a.tick(800);
        a.strikeAt(.10f);
        assert a.result() == FAILURE;
        a = start(STRIKE);
        a.strikeAt(Float.NaN);
        assert a.result() == ACTIVE;
        a.strikeAt(SceneAction.LEFT);
        assert a.result() == SUCCESS;
        assert MotionFrames.timing(false,.5f,-1,true)==0;
        assert MotionFrames.timing(false,.5f,90,true)==1;
        assert MotionFrames.timing(false,.5f,200,true)==2;
        assert MotionFrames.timing(false,.5f,200,false)==3;
    }

    private static void clockAndTaps() {
        SceneAction a = start(PULL);
        assert a.pull(0);
        assert !a.pull(0) && !a.pull(10) && !a.pull(49);
        assert a.progress()==SceneAction.STEP;
        assert a.pull(50);
        a.tick(150);
        int p = a.progress();
        a.tick(140); // delayed batch event, should not rewind model time
        a.tick(150);
        assert a.progress()==p;
        a.tick(151);
        assert a.progress()==p-22;
        a = start(LEVERS);
        assert a.lever(-1,0);
        assert !a.lever(1,1) && !a.lever(-1,80);
        assert a.lever(1,90);
        assert a.detailFrame(5,a.position(),90)==3;
        assert a.detailFrame(5,a.position(),145)==4;
        assert a.detailFrame(5,a.position(),250)==3;
        assert a.detailFrame(5,a.position(),300)==2;

        // The same input cadence yields identical progress at 30/60/120 Hz.
        for (SceneAction.Kind kind : new SceneAction.Kind[]{PULL, SUPPORT, CART}) {
            int expected = simulate(kind,33);
            assert simulate(kind,16)==expected;
            assert simulate(kind,8)==expected;
        }
        RescueTimer timer = new RescueTimer(5000,5000);
        timer.start(100);
        assert timer.remainingAt(50)==5000;
    }

    private static int simulate(SceneAction.Kind kind, int frame) {
        SceneAction a = start(kind);
        if (kind==SUPPORT) a.hold(true,0);
        else a.pull(0);
        for(int t=1;t<=900;t++) {
            if (t%frame==0) a.tick(t);
            if (kind!=SUPPORT && t%150==0) a.pull(t);
        }
        a.tick(900);
        return a.progress();
    }

    private static void frameCadence() {
        Set<Integer> poses = new HashSet<>(), beams = new HashSet<>(), row = new HashSet<>();
        for (int t=0;t<4200;t++) {
            int w = MotionFrames.watch(t,false);
            poses.add(w);
            assert (w==8)==(t>=2220 && t<3400);
            int b=MotionFrames.beam(t);
            assert b>=0 && b<10;
            beams.add(b);
        }
        assert poses.size()==9 && beams.size()==10;
        for(int t=0;t<=390;t++) {
            row.add(MotionFrames.row(t,-1));
            row.add(MotionFrames.row(t,1));
        }
        assert row.size()==11;
        for (int count : new int[]{5,6}) {
            Set<Integer> got = new HashSet<>();
            for (int i=0;i<=100;i++) got.add(MotionFrames.progressive(i/100f,count));
            assert got.size()==count;
        }
        SceneAction knot = start(KNOT);
        knot.tick(3401);
        knot.gripEndInView(1,true,false);
        assert knot.result()==ACTIVE && !knot.pullingStrand();
        knot.tick(7000);
        assert knot.canMove();
        knot.gripEndInView(knot.looseEnd(),false,false);
        assert !knot.pullingStrand();
        knot.gripEndInView(knot.looseEnd(),true,false);
        assert knot.pullingStrand();
    }

    private static void dragAndRestore() {
        SceneAction a = start(SHUTTER);
        for(int i=1;i<=20;i++) a.drag(i*.05f,50,i*50L);
        assert a.result()==SUCCESS;
        a = start(SHUTTER);
        a.drag(Float.NaN,100,100);
        assert a.result()==ACTIVE && a.dragPosition()==0f;
        a.drag(1f,900,1000);
        assert a.result()==FAILURE;
        a = new SceneAction(LEAVES,0,0,0,SceneAction.LEAF_MS,null);
        assert a.result()==FAILURE;
        a = new SceneAction(DIVE,0,0,0,8400,null);
        assert a.result()==SUCCESS;
        a = start(ESCAPE);
        a.swipe(1,50);
        a.swipe(1,60);
        a.swipe(-1,100);
        a.swipe(1,150);
        a.swipe(-1,200);
        assert a.result()==SUCCESS;
    }

    private static void trialCues() {
        PierTrial trial = new PierTrial(SecondMinu.Route.DOCK,0,0,0,-1);
        trial.inputShown(700,true,false,600);
        trial.inputShown(710,true,false,600);
        assert trial.progress()==1 && trial.misses()==0;
        // Last visible cue within 95 ms after the window closes still counts.
        trial.inputShown(2050+850+70,true,false,2050);
        assert trial.progress()==2 && trial.misses()==0;
        trial.inputShown(3570,true,false,-1);
        assert trial.progress()==2 && trial.misses()==0;
        trial.inputShown(3600,true,false,3570);
        assert trial.result()==SecondMinu.Result.CROSSED;

        trial = new PierTrial(SecondMinu.Route.FORGE,0,0,0,-1);
        trial.inputShown(1801,true,false,-1);
        assert trial.result()==SecondMinu.Result.PENDING && !trial.held();
        trial.inputShown(1810,true,true,-1);
        assert trial.result()==SecondMinu.Result.SPOTTED;
    }

    private static void artwork() {
        Set<String> files = new HashSet<>();
        for (String group : new String[]{"haul","door","cart","crate","handles"})
            for(int i=0;i<2;i++) files.add("effort-"+group+"-mid-"+i);
        for (String group : new String[]{"shop","boat"})
            for(int i=0;i<4;i++) files.add("watch-"+group+"-mid-"+i);
        for (String group : new String[]{"left","right"})
            for(int i=0;i<2;i++) files.add("rowing-"+group+"-mid-"+i);
        for (int i=0;i<4;i++) {
            files.add("beam-mid-"+i);
            files.add("effort-carry-step-"+i);
            files.add("effort-carry-high-step-"+i);
        }
        files.addAll(Set.of("strike-ready","strike-swing","strike-hit","strike-miss",
                "distract-ready","distract-turn","distract-hit","distract-miss",
                "smith-turn-0","smith-turn-1","dock-haul-step","dock-haul-lower"));
        assert files.size()==46 : files.size();
        for(String f : files) assert Files.isRegularFile(Path.of("app/src/main/assets",f+".webp")) : f;
    }
}

package com.powerfulhimchan.sword;

import java.nio.file.*;
import java.util.*;
import java.io.IOException;

/** Test-only trace of distinct, actually traversed artwork transitions. */
final class VisualTransitionAudit {
    private static final String path = System.getProperty("sword.visualAudit");
    private static final OpeningStory.Cut[] CUTS = OpeningStory.Cut.values();
    private static final OpeningStory.Repair[] REPAIRS = OpeningStory.Repair.values();
    private static final int SIZE = CUTS.length * REPAIRS.length;
    private static final BitSet seen = new BitSet(SIZE * SIZE);
    private static final ArrayList<String> edges = new ArrayList<>();
    private static int beforeId;
    private static OpeningStory.Beat beforeBeat;
    static {
        if (path != null) Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            try { Files.write(Path.of(path), edges, StandardOpenOption.CREATE, StandardOpenOption.APPEND); }
            catch (IOException e) { throw new IllegalStateException(e); }
        }));
    }
    private static int id(OpeningStory s) { return s.repair.ordinal() * CUTS.length + s.currentCut().ordinal(); }
    private static String asset(int i) { return SwordLeather.artwork(CUTS[i % CUTS.length], REPAIRS[i / CUTS.length]); }
    private static void edge(int x, OpeningStory.Beat from, OpeningStory to) {
        int y = id(to);
        if (x == y) return;
        int key = x * SIZE + y;
        if (seen.get(key)) return;
        seen.set(key);
        String a = asset(x), b = asset(y);
        if (!a.equals(b)) edges.add(a + "\t" + b + "\t" + from.name() + "\t" + to.beat.name());
    }
    static void record(OpeningStory from, OpeningStory to) {
        if (path != null) edge(id(from), from.beat, to);
    }
    static void start(OpeningStory s) {
        if (path != null) { beforeId = id(s); beforeBeat = s.beat; }
    }
    static void end(OpeningStory s) {
        if (path != null) edge(beforeId, beforeBeat, s);
    }
    static void advance(OpeningStory s, OpeningStory.Beat b) {
        start(s);
        s.beat = b.next(s);
        end(s);
    }
}

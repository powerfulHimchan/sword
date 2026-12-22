package com.powerfulhimchan.sword;

import static com.powerfulhimchan.sword.OpeningStory.*;
import static com.powerfulhimchan.sword.OpeningStory.Beat.*;
import static com.powerfulhimchan.sword.OpeningStory.TextKind.*;

public final class StoryTextTest {
    public static void main(String[] args) {
        if (!StoryTextTest.class.desiredAssertionStatus()) throw new IllegalStateException("Run with -ea");
        OpeningStory story = new OpeningStory(CHOICE, Repair.NONE, PostChoice.UNRECORDED,
                DikeChoice.UNRECORDED, StorehouseChoice.UNRECORDED);
        assert story.textKind() == THOUGHT && story.speakerLabel().equals("민우 · 속마음");
        story.choose(Repair.SCABBARD);
        assert story.textKind() == NARRATION && story.speakerLabel().isEmpty();
        story.beat = POST_REACTION;
        assert story.textKind() == THOUGHT;
        story = OpeningRoutesTest.resume(story);
        assert story.textKind() == THOUGHT;
        assert story.rewindChoice();
        story.choose(Repair.GRIP);
        story.beat = POST_REACTION;
        assert story.textKind() == DIALOGUE && story.speakerLabel().equals("민우");
        for (Beat b : new Beat[]{POST_CHOICE, OFFICE_CHOICE, CLOAK_SEEN, FIRE_THINK, BANK_TREE, MAT_UNSURE}) {
            story.beat = b;
            assert story.textKind() == THOUGHT : b;
        }
        for (Beat b : new Beat[]{POST_CALL, RESCUE_CHOICE, BOOK_REVEAL, MAT_WHY, MAT_WHISPER}) {
            story.beat = b;
            assert story.textKind() == DIALOGUE : b;
            assert story.speakerLabel().equals(b.speaker.name) : b;
        }
        int thoughts = 0;
        story.repair = Repair.SCABBARD;
        for (Beat b : Beat.values()) {
            story.beat = b;
            assert (story.textKind() == NARRATION) == (b.speaker == Speaker.NARRATOR) : b;
            if (story.textKind() == THOUGHT) {
                assert !b.isTitle() && b.action() == null && !story.dialogue().isEmpty() : b;
                thoughts++;
            }
        }
        System.out.printf("PASS %d beats, %d thoughts including alternate post reaction%n", Beat.values().length, thoughts);
    }
}

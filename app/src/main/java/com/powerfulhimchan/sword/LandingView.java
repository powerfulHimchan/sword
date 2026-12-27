package com.powerfulhimchan.sword;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.SystemClock;
import android.view.MotionEvent;

import static com.powerfulhimchan.sword.SceneAction.Kind;
import static com.powerfulhimchan.sword.SceneAction.Result;

/** The picture and its touch regions use the very same centered 1000-unit square. */
final class LandingView {
    private static final int[] LEAF_X = {245, 684, 382};
    private static final int[] LEAF_Y = {360, 568, 784};
    // Lantern glass centers, measured from each new 1000px-normalized motion frame.
    private static final int[] LAMP_X = {725, 668, 707, 620, 602, 585, 609, 650, 672, 803};
    private static final int[] LAMP_Y = {867, 860, 846, 846, 850, 650, 721, 440, 459, 547};
    // Flashing signal near the right-hand dock; rendering and hit testing share this point.
    private static final int SIGNAL_X = 2540, SIGNAL_Y = 610;
    private static final int[] COLORS = {0xffb16537, 0xffb08b43, 0xff914737};
    private final SceneAction a;
    private final Bitmap[] frames;
    private final Runnable changed, scrape;
    interface ToneLookup { ColorFilter get(Bitmap bitmap); }
    private final ToneLookup toneLookup;
    private final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG);
    private final Path path = new Path();
    private final RectF rect = new RectF();
    private final Shader glow = new RadialGradient(0, 0, 1,
            new int[]{0xfffff5a0, 0xafffa832, 0x00ffb439}, null, Shader.TileMode.CLAMP);
    private int finger = -1, selected = -1;
    private float left, top, size, start, startY, last, x, panStart, remainder;
    private long lastSound = -1000;
    private boolean moved, filingActive, displayedSafe, displayedWarning;
    private int tip, renderedPan, renderedElapsed;
    private float sinkShown;
    private long lastDraw = -1;

    LandingView(SceneAction action, Bitmap[] frames, Runnable changed, Runnable scrape, ToneLookup toneLookup) {
        a = action;
        this.frames = frames;
        this.changed = changed;
        this.scrape = scrape;
        this.toneLookup = toneLookup;
    }

    private void fill(int color) {
        p.setStyle(Paint.Style.FILL);
        p.setColor(color);
    }

    private void stroke(int color, float width) {
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeCap(Paint.Cap.ROUND);
        p.setStrokeJoin(Paint.Join.ROUND);
        p.setColor(color);
        p.setStrokeWidth(width);
    }

    private void block(Canvas c, float l, float t, float r, float b, float radius, int color) {
        fill(color);
        c.drawRoundRect(l,t,r,b,radius,radius,p);
    }

    private void caption(Canvas c, String text, float y, float font, int color) {
        p.setTextAlign(Paint.Align.CENTER);
        p.setTextSize(font);
        fill(color);
        c.drawText(text, 500, y, p);
    }

    private void shine(Canvas c, float x, float y, float r) {
        c.save();
        c.translate(x, y);
        c.scale(r, r);
        fill(0xffffffff);
        p.setShader(glow);
        c.drawCircle(0, 0, 1, p);
        p.setShader(null);
        c.restore();
    }

    private void picture(Canvas c, Bitmap image, float l, float t, float r, float b) {
        rect.set(l,t,r,b);
        fill(0xffffffff);
        p.setColorFilter(toneLookup.get(image));
        c.drawBitmap(image, null, rect, p);
        p.setColorFilter(null);
    }

    void draw(Canvas c, RectF area, Bitmap background) {
        size = Math.min(area.width(), area.height());
        left = area.centerX() - size/2;
        top = area.centerY() - size/2;
        c.save();
        c.translate(left,top);
        c.scale(size/1000, size/1000);
        c.clipRect(0,0,1000,1000);
        switch (a.kind) {
            case LEAVES -> leaves(c, background);
            case LIGHTS -> lights(c);
            case DIVE -> dive(c);
            case KNOT -> knot(c);
            case FILING -> filing(c, background);
            default -> throw new IllegalStateException();
        }
        c.restore();
    }

    private void leaves(Canvas c, Bitmap bg) {
        picture(c,bg,0,0,1000,1000);
        for (int i=0; i<3; i++) {
            c.save();
            c.translate(LEAF_X[i], LEAF_Y[i]);
            boolean open = (a.progress() & (1<<i)) != 0;
            c.rotate(i == 0 ? -17 : 14);
            block(c,-100,-58,100,58,5,0xffddb880);
            stroke(0xff724230, 6);
            if (i == 1) {
                p.setTextAlign(Paint.Align.LEFT);
                p.setTextSize(48);
                fill(0xff45271d);
                c.drawText("재이", -75, 16, p);
                stroke(0xff62321c, 5);
                c.drawCircle(53,0,23,p);
            } else {
                c.drawLine(-75, -17, 75, -17, p);
                c.drawLine(-75, 10, 40, 10, p);
            }
            if ((a.strokes() & (1<<i)) != 0) {
                stroke(0xffb12a26,10);
                c.drawLine(-50,-47,50,47,p);
                c.drawLine(50,-47,-50,47,p);
            }
            if (!open) {
                c.translate(selected == i ? x-start : -21, 0);
                path.reset();
                path.moveTo(-164,0);
                path.quadTo(-30,-193,139,-12);
                path.quadTo(3,165,-164,0);
                fill(COLORS[i]);
                c.drawPath(path,p);
                stroke(0xff542d27,6);
                c.drawPath(path,p);
                c.drawLine(-180,5,116,-9,p);
                stroke(0xb8ffd084,4);
                for (int k=-90; k<90; k+=40) {
                    c.drawLine(k,0,k+32,-45,p);
                    c.drawLine(k,0,k+32,37,p);
                }
            }
            c.restore();
        }
        block(c,163,33,837,123,26,0xdd211a25);
        caption(c, "먹으로 쓴 이름을 찾으세요", 94, 45, 0xffffe0af);
    }

    private void lights(Canvas c) {
        renderedPan = a.progress();
        renderedElapsed = a.elapsedMs();
        float offset = renderedPan * 2f;
        c.save();
        c.translate(-offset,0);
        picture(c,frames[0],0,0,3000,1000);
        float seconds = a.elapsedMs()*.001f;
        for (int i=0; i<12; i++) {
            float u = 355+i*171+(float)Math.sin(seconds+i)*66;
            float v = 432+(float)Math.sin(seconds*1.8+i*2)*89;
            shine(c,u,v,15);
        }
        for (int i=0; i<10; i++) {
            float u = 650+(float)Math.sin(3*seconds+i)*39;
            float v = 672+i*18;
            stroke(0xbaffce65,5);
            c.drawLine(u-23,v,u+24,v,p);
        }
        boolean lit = a.elapsedMs()%1000 < 520;
        shine(c,SIGNAL_X,SIGNAL_Y,lit ? 135 : 20);
        if (lit) {
            fill(0xffffee9f);
            c.drawCircle(SIGNAL_X,SIGNAL_Y,19,p);
        }
        c.restore();
        block(c,85,880,915,956,30,0xde171525);
        block(c,119,912,881,923,5,0xff675657);
        block(c,119+a.progress()*.51f,905,371+a.progress()*.51f,930,10,0xffffc46c);
    }

    private void dive(Canvas c) {
        int i = a.beamFrame();
        long now = SystemClock.elapsedRealtime();
        float target = a.submerged() ? 1f : 0f;
        float step = lastDraw < 0 ? 1f : Math.min(1f, Math.max(0, now - lastDraw) / 115f);
        // Ease the actual waterline at display cadence, without delaying the
        // logical dive or the breath / exposure judgment.
        sinkShown += Math.copySign(Math.min(Math.abs(target - sinkShown), step), target - sinkShown);
        lastDraw = now;
        picture(c,frames[i],0,0,1000,1000);
        shine(c,LAMP_X[i],LAMP_Y[i],a.beamPose()>=4 ? 520 : 175);
        if (a.beamPose() >= 4) c.drawColor(0x38ffbc44);
        float water = 890 - sinkShown * 840;
        fill(0xcd092745);
        path.reset();
        path.moveTo(0,1000);
        for (int k=0;k<=20;k++) path.lineTo(k*50,water+10*(float)Math.sin(k*.68+a.elapsedMs()*.009));
        path.lineTo(1000,1000);
        path.close();
        c.drawPath(path,p);
        stroke(0xd0a7e3ff,6);
        for (int k=0; k<13; k++) {
            float y = water + 10*(float)Math.sin(k+a.elapsedMs()*.006);
            c.drawLine(k*82,y,k*82+67,y,p);
        }
        if (a.submerged()) {
            stroke(0x9995dfff,4);
            for (int k=0;k<9;k++) c.drawCircle(140+91*k,920-((a.elapsedMs()/4+k*139)%750),9+k,p);
        }
        block(c,142,767,858,927,38,0xe41c1821);
        caption(c, a.submerged() ? "숨 참는 중" : "길게 눌러 몸 낮추기", 837, 52, 0xffffe9c6);
        block(c,196,864,804,886,10,0xff524753);
        block(c,196,864,196+608*a.position(),886,10,a.position() < .25f ? 0xffff9673 : 0xff8ccede);
    }

    private void filing(Canvas c, Bitmap bg) {
        picture(c,bg,0,0,1000,1000);
        block(c,32,396,968,977,36,0xf01e1921);
        caption(c, a.canFile() ? "열쇠 이  " + (a.strokes()+1) + " / 3" : "이 세 개의 눈금을 기억하세요", 471, 44, 0xfffada9d);
        // The teeth point upward because the key blank is flipped on the bench.
        // File each of the three tips without changing the saved target depths.
        block(c,211,700,895,770,9,0xff847770);
        block(c,211,702,895,711,3,0xffdabd91);
        fill(0xff968477);
        c.drawCircle(166,735,69,p);
        fill(0xff302b36);
        c.drawCircle(166,735,48,p);
        stroke(0xffc7a477,7);
        c.drawCircle(166,735,57,p);
        fill(0xffc7a477);
        for (int petal=0; petal<5; petal++) {
            c.save();
            c.rotate(petal*72,166,735);
            c.drawOval(157,695,175,725,p);
            c.restore();
        }
        c.drawCircle(166,735,6,p);
        for (int i=0; i<3; i++) {
            float px = 375+i*192;
            int depth = i < a.strokes() ? a.depth(i) : i == a.strokes() ? a.progress() : 0;
            float start = 650 - i*26 - a.depth(i)*1.2f;
            float tipY = start + depth*1.2f;
            block(c,px-55,tipY,px+55,714,4,0xff847770);
            block(c,px-55,tipY,px+55,tipY+7,2,0xffdabd91);
            if (a.showingKey()) {
                float mark = start+a.depth(i)*1.2f;
                stroke(0xff93f5d0,6);
                for (int d=-47; d<47; d+=25) c.drawLine(px+d,mark,px+d+14,mark,p);
            }
            if (i == a.strokes() && a.canFile()) {
                float y = tipY;
                float shift = finger == -1 ? 0 : Math.max(-94,Math.min(94,x-500));
                c.save();
                c.translate(px+shift, y);
                block(c,-260,-38,130,0,6,0xffa79d9c);
                stroke(0xff493f44,4);
                for (int k=-247;k<110;k+=12) c.drawLine(k,-4,k+16,-34,p);
                block(c,-330,-49,-186,9,15,0xffa56234);
                block(c,-217,-46,-199,5,3,0xffffca78);
                // Sleeve, thumb and curled fingers follow the file.
                block(c,-590,-73,-342,17,26,0xffc3987d);
                block(c,-379,-68,-272,10,25,0xffb87452);
                for (int k=0;k<4;k++) block(c,-325+k*25,-54,-303+k*25,7,10,0xffedab77);
                block(c,-324,-79,-215,-43,17,0xffffc290);
                c.restore();
                if (finger != -1) {
                    for (int k=0;k<9;k++) {
                        fill(0xfff2daa4);
                        c.drawCircle(px+(k*93+depth*3)%150-75,y+(k*41+depth*5)%75,3,p);
                    }
                }
            }
        }
        block(c,136,816,864,944,22,a.inTolerance() ? 0xff366d60 : 0xff784126);
        caption(c,!a.canFile() ? "원본 확인 중" : tip == 1 ? "조금 더 깎으세요" :
                a.strokes() == 2 ? "다듬기 완료" : "다음 이로",899,48,0xffffe9be);
    }

    private void knot(Canvas c) {
        displayedSafe = a.canMove();
        displayedWarning = a.warning();
        Bitmap pose = frames[a.watchFrame()];
        picture(c,pose,0,0,1000,1000f*pose.getHeight()/pose.getWidth());
        block(c,0,487,1000,1000,0,0xf4221d29);
        caption(c, a.warning() ? "손을 떼세요" : a.canMove() ? "풀린 끝을 바깥으로 당기세요" : "남자가 돌아설 때까지 기다리세요",
                563,43,a.canMove() ? 0xff9bedbf : 0xffffc28c);
        for (int side=-1;side<=1;side+=2) {
            c.save();
            c.translate(500,764);
            c.scale(side,1);
            boolean loose = side == a.looseEnd();
            float end = loose ? 256+Math.max(0,a.progress())*1.1f : 260;
            path.reset();
            path.moveTo(-25,0);
            if (loose) path.cubicTo(97,-165,118,129,end,0);
            else path.lineTo(end,0);
            for (int i=0;i<3;i++) {
                stroke(i==0?0xff362021:i==1?0xffac7041:0xffffcc81,54-19*i);
                c.drawPath(path,p);
            }
            if (loose) {
                stroke(0xffffd294,9);
                for (int k=-2;k<=2;k++) c.drawLine(end,0,end+40,k*15,p);
            }
            c.restore();
        }
        for (int i=0;i<3-a.strokes();i++) {
            stroke(0xff472a1c,53);
            c.drawOval(391+i*41,686,534+i*41,836,p);
            stroke(0xffd49b60,32);
            c.drawOval(391+i*41,686,534+i*41,836,p);
        }
        caption(c, a.progress()<0 ? "매듭이 조여졌다" : "풀어낸 고리  " + a.strokes() + " / 3",933,44,0xffecd4b8);
    }
    void cancel() {
        finger = selected = -1;
        filingActive = false;
        a.releaseEnd();
        if (a.submerged()) a.dive(false, SystemClock.elapsedRealtime());
    }

    private boolean decoyHit(float worldX, float y) {
        float seconds = renderedElapsed * .001f;
        for (int i=0;i<12;i++) {
            float u = 355+i*171+(float)Math.sin(seconds+i)*66;
            float v = 432+(float)Math.sin(seconds*1.8+i*2)*89;
            if (Math.hypot(worldX-u,y-v) < 84) return true;
        }
        return false;
    }

    private void chooseLeaf(float y) {
        float nearest = Float.MAX_VALUE;
        for (int i=0;i<3;i++) {
            float dx = (x-LEAF_X[i])/177f, dy = (y-LEAF_Y[i])/135f;
            float distance = dx*dx+dy*dy;
            if (distance <= 1f && distance < nearest) {
                nearest = distance;
                selected = i;
            }
        }
    }

    private void sample(float nx, float y, long now, boolean down, boolean up) {
        if (a.result() != Result.ACTIVE) return;
        a.tick(now);
        if (a.result() != Result.ACTIVE) return;
        x = nx;
        if (down) {
            start = last = x;
            startY = y;
            panStart = a.progress();
            moved = false;
            remainder = 0;
            selected = -1;
            tip = 0;
            filingActive = false;
        }
        moved |= Math.abs(x-start)>30 || Math.abs(y-startY)>30;
        switch (a.kind) {
            case LEAVES -> {
                if (down) chooseLeaf(y);
                if (selected>=0 && Math.abs(x-start)>122) a.uncover(selected);
                if (up && !moved) a.inspectLeaf(selected);
            }
            case LIGHTS -> {
                if (moved) a.pan(Math.round(panStart + (start-x)*.5f));
                if (up && !moved && y<880) {
                    // Off-object taps are not wrong guesses. Judge the light
                    // the player saw, not a pan/flash that has yet to be drawn.
                    float worldX = x + 2*renderedPan;
                    boolean signal = Math.abs(worldX-SIGNAL_X)<123 && Math.abs(y-SIGNAL_Y)<124;
                    if (signal || decoyHit(worldX,y)) a.inspectLight(signal);
                }
            }
            case DIVE -> {
                if (down || up) a.dive(down,now);
            }
            case FILING -> {
                if (down && a.canFile()) {
                    float px = 375 + 192*a.strokes();
                    float tipY = 650 - 26*a.strokes() - 1.2f*a.targetDepth() + 1.2f*a.progress();
                    filingActive = x >= Math.max(0,px-390) && x<=Math.min(1000,px+175)
                            && y>=tipY-145 && y<=tipY+100;
                }
                if (filingActive) {
                    remainder += Math.abs(x-last);
                    int amount = (int)(remainder / 19);
                    remainder -= amount*19;
                    if (amount>0) {
                        tip = 0;
                        a.fileMetal(amount);
                        if (now-lastSound>118) { scrape.run(); lastSound = now; }
                    }
                } else if (up && !moved && startY>=816 && startY<=944 && x>=136 && x<=864) {
                    tip = a.inTolerance() ? 0 : 1;
                    a.finishGroove();
                }
            }
            case KNOT -> {
                if (down && Math.abs(y-760)<145 && Math.abs(x-500)>117 && Math.abs(x-500)<480) {
                    selected = x<500 ? -1 : 1;
                    a.gripEndInView(selected, displayedSafe, displayedWarning);
                }
                if (a.pullingStrand()) {
                    remainder = Math.max(0, remainder + (x-last)*selected);
                    if (remainder>=2) {
                        int pull = (int)(remainder/2);
                        a.pullEnd(pull);
                        remainder -= 2*pull;
                    }
                }
            }
            default -> throw new IllegalStateException();
        }
        last = x;
    }

    void touch(MotionEvent event) {
        if (size <= 0 || a.result() != Result.ACTIVE) return;
        int type = event.getActionMasked();
        if (type == MotionEvent.ACTION_CANCEL) { cancel(); changed.run(); return; }
        boolean down = type == MotionEvent.ACTION_DOWN;
        if (down) {
            float px=(event.getX()-left)*1000/size, py=(event.getY()-top)*1000/size;
            if (px<0 || px>1000 || py<0 || py>1000) return;
            finger = event.getPointerId(0);
        }
        int index = event.findPointerIndex(finger);
        if (index < 0) { if (finger >= 0) cancel(); return; }
        boolean up = type == MotionEvent.ACTION_UP ||
                (type == MotionEvent.ACTION_POINTER_UP && event.getActionIndex() == index);
        if (!down && !up && type != MotionEvent.ACTION_MOVE) return;
        // Android may batch movement events when a frame is busy. Process the
        // entire path so fast filing / direction changes do not disappear.
        for (int i=0;i<event.getHistorySize() && a.result()==Result.ACTIVE;i++) {
            sample((event.getHistoricalX(index,i)-left)*1000/size,
                    (event.getHistoricalY(index,i)-top)*1000/size,
                    InputTiming.elapsed(event.getHistoricalEventTime(i)), false, false);
        }
        sample((event.getX(index)-left)*1000/size,(event.getY(index)-top)*1000/size,
                InputTiming.elapsed(event.getEventTime()), down, up);
        if (up || a.result()!=Result.ACTIVE) cancel();
        changed.run();
    }
}

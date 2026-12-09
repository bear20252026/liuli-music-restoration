package s0;

import android.view.MotionEvent;

/* renamed from: s0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1471f {

    /* renamed from: a, reason: collision with root package name */
    public static final C1471f f14614a = new Object();

    public final long a(MotionEvent motionEvent, int i5) {
        float rawX;
        float rawY;
        rawX = motionEvent.getRawX(i5);
        rawY = motionEvent.getRawY(i5);
        return e3.d.r(rawX, rawY);
    }
}

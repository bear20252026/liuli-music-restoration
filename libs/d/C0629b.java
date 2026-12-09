package d;

import android.window.BackEvent;

/* renamed from: d.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0629b {

    /* renamed from: a, reason: collision with root package name */
    public final float f9073a;

    /* renamed from: b, reason: collision with root package name */
    public final float f9074b;

    /* renamed from: c, reason: collision with root package name */
    public final float f9075c;

    /* renamed from: d, reason: collision with root package name */
    public final int f9076d;

    public C0629b(BackEvent backEvent) {
        C3.l.f(backEvent, "backEvent");
        C0628a c0628a = C0628a.f9072a;
        float d5 = c0628a.d(backEvent);
        float e5 = c0628a.e(backEvent);
        float b5 = c0628a.b(backEvent);
        int c5 = c0628a.c(backEvent);
        this.f9073a = d5;
        this.f9074b = e5;
        this.f9075c = b5;
        this.f9076d = c5;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackEventCompat{touchX=");
        sb.append(this.f9073a);
        sb.append(", touchY=");
        sb.append(this.f9074b);
        sb.append(", progress=");
        sb.append(this.f9075c);
        sb.append(", swipeEdge=");
        return B1.s.j(sb, this.f9076d, '}');
    }
}

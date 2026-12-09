package D1;

import java.util.HashMap;
import java.util.Iterator;

/* renamed from: D1.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0125j {

    /* renamed from: a, reason: collision with root package name */
    public final N1.e f1607a;

    /* renamed from: b, reason: collision with root package name */
    public final long f1608b;

    /* renamed from: c, reason: collision with root package name */
    public final long f1609c;

    /* renamed from: d, reason: collision with root package name */
    public final long f1610d;

    /* renamed from: e, reason: collision with root package name */
    public final long f1611e;

    /* renamed from: f, reason: collision with root package name */
    public final int f1612f;

    /* renamed from: g, reason: collision with root package name */
    public final long f1613g;

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f1614h;

    /* renamed from: i, reason: collision with root package name */
    public long f1615i;

    public C0125j() {
        N1.e eVar = new N1.e();
        a(2500, 0, "bufferForPlaybackMs", "0");
        a(5000, 0, "bufferForPlaybackAfterRebufferMs", "0");
        a(50000, 2500, "minBufferMs", "bufferForPlaybackMs");
        a(50000, 5000, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        a(50000, 50000, "maxBufferMs", "minBufferMs");
        a(0, 0, "backBufferDurationMs", "0");
        this.f1607a = eVar;
        long j5 = 50000;
        this.f1608b = x1.y.F(j5);
        this.f1609c = x1.y.F(j5);
        this.f1610d = x1.y.F(2500);
        this.f1611e = x1.y.F(5000);
        this.f1612f = -1;
        this.f1613g = x1.y.F(0);
        this.f1614h = new HashMap();
        this.f1615i = -1L;
    }

    public static void a(int i5, int i6, String str, String str2) {
        x1.c.c(str + " cannot be less than " + str2, i5 >= i6);
    }

    public final int b() {
        Iterator it = this.f1614h.values().iterator();
        int i5 = 0;
        while (it.hasNext()) {
            i5 += ((C0124i) it.next()).f1599b;
        }
        return i5;
    }

    public final boolean c(V v4) {
        int i5;
        C0124i c0124i = (C0124i) this.f1614h.get(v4.f1468a);
        c0124i.getClass();
        N1.e eVar = this.f1607a;
        synchronized (eVar) {
            i5 = eVar.f5920d * eVar.f5918b;
        }
        boolean z4 = i5 >= b();
        float f5 = v4.f1470c;
        long j5 = this.f1609c;
        long j6 = this.f1608b;
        if (f5 > 1.0f) {
            j6 = Math.min(x1.y.t(f5, j6), j5);
        }
        long max = Math.max(j6, 500000L);
        long j7 = v4.f1469b;
        if (j7 < max) {
            boolean z5 = !z4;
            c0124i.f1598a = z5;
            if (!z5 && j7 < 500000) {
                x1.c.x("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j7 >= j5 || z4) {
            c0124i.f1598a = false;
        }
        return c0124i.f1598a;
    }

    public final void d() {
        if (!this.f1614h.isEmpty()) {
            this.f1607a.a(b());
            return;
        }
        N1.e eVar = this.f1607a;
        synchronized (eVar) {
            if (eVar.f5917a) {
                eVar.a(0);
            }
        }
    }
}

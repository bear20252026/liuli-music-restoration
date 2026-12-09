package O1;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.SystemClock;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final l f6281a;

    /* renamed from: b, reason: collision with root package name */
    public final t f6282b;

    /* renamed from: c, reason: collision with root package name */
    public final long f6283c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f6284d;

    /* renamed from: g, reason: collision with root package name */
    public long f6287g;

    /* renamed from: j, reason: collision with root package name */
    public boolean f6290j;

    /* renamed from: e, reason: collision with root package name */
    public int f6285e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f6286f = -9223372036854775807L;

    /* renamed from: h, reason: collision with root package name */
    public long f6288h = -9223372036854775807L;

    /* renamed from: i, reason: collision with root package name */
    public long f6289i = -9223372036854775807L;

    /* renamed from: k, reason: collision with root package name */
    public float f6291k = 1.0f;

    /* renamed from: l, reason: collision with root package name */
    public x1.t f6292l = x1.t.f16712a;

    public p(Context context, l lVar, long j5) {
        this.f6281a = lVar;
        this.f6283c = j5;
        this.f6282b = new t(context);
    }

    /* JADX WARN: Code restructure failed: missing block: B:127:0x010f, code lost:
    
        if (r13 > 100000) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x011a, code lost:
    
        if (r25 >= r29) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006f, code lost:
    
        if ((r13 == 0 ? false : r10.f6223g[(int) ((r13 - 1) % 15)]) != false) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0122 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0243 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0245  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int a(long r23, long r25, long r27, long r29, boolean r31, O1.o r32) {
        /*
            Method dump skipped, instructions count: 618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: O1.p.a(long, long, long, long, boolean, O1.o):int");
    }

    public final void b(boolean z4) {
        long j5;
        this.f6290j = z4;
        long j6 = this.f6283c;
        if (j6 > 0) {
            this.f6292l.getClass();
            j5 = SystemClock.elapsedRealtime() + j6;
        } else {
            j5 = -9223372036854775807L;
        }
        this.f6289i = j5;
    }

    public final void c(int i5) {
        this.f6285e = Math.min(this.f6285e, i5);
    }

    public final void d() {
        this.f6284d = true;
        this.f6292l.getClass();
        this.f6287g = x1.y.F(SystemClock.elapsedRealtime());
        t tVar = this.f6282b;
        tVar.f6303d = true;
        tVar.f6312m = 0L;
        tVar.f6315p = -1L;
        tVar.f6313n = -1L;
        r rVar = tVar.f6301b;
        if (rVar != null) {
            s sVar = tVar.f6302c;
            sVar.getClass();
            sVar.f6297o.sendEmptyMessage(2);
            Handler l5 = x1.y.l(null);
            DisplayManager displayManager = rVar.f6293a;
            displayManager.registerDisplayListener(rVar, l5);
            t.a(rVar.f6294b, displayManager.getDisplay(0));
        }
        tVar.d(false);
    }

    public final void e() {
        this.f6284d = false;
        this.f6289i = -9223372036854775807L;
        t tVar = this.f6282b;
        tVar.f6303d = false;
        r rVar = tVar.f6301b;
        if (rVar != null) {
            rVar.f6293a.unregisterDisplayListener(rVar);
            s sVar = tVar.f6302c;
            sVar.getClass();
            sVar.f6297o.sendEmptyMessage(3);
        }
        tVar.b();
    }

    public final void f(float f5) {
        t tVar = this.f6282b;
        tVar.f6305f = f5;
        g gVar = tVar.f6300a;
        gVar.f6225a.c();
        gVar.f6226b.c();
        gVar.f6227c = false;
        gVar.f6228d = -9223372036854775807L;
        gVar.f6229e = 0;
        tVar.c();
    }
}

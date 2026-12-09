package O1;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import android.view.Surface;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final g f6300a;

    /* renamed from: b, reason: collision with root package name */
    public final r f6301b;

    /* renamed from: c, reason: collision with root package name */
    public final s f6302c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f6303d;

    /* renamed from: e, reason: collision with root package name */
    public Surface f6304e;

    /* renamed from: f, reason: collision with root package name */
    public float f6305f;

    /* renamed from: g, reason: collision with root package name */
    public float f6306g;

    /* renamed from: h, reason: collision with root package name */
    public float f6307h;

    /* renamed from: i, reason: collision with root package name */
    public float f6308i;

    /* renamed from: j, reason: collision with root package name */
    public int f6309j;

    /* renamed from: k, reason: collision with root package name */
    public long f6310k;

    /* renamed from: l, reason: collision with root package name */
    public long f6311l;

    /* renamed from: m, reason: collision with root package name */
    public long f6312m;

    /* renamed from: n, reason: collision with root package name */
    public long f6313n;

    /* renamed from: o, reason: collision with root package name */
    public long f6314o;

    /* renamed from: p, reason: collision with root package name */
    public long f6315p;

    /* renamed from: q, reason: collision with root package name */
    public long f6316q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, O1.g] */
    public t(Context context) {
        DisplayManager displayManager;
        ?? obj = new Object();
        obj.f6225a = new f();
        obj.f6226b = new f();
        obj.f6228d = -9223372036854775807L;
        this.f6300a = obj;
        r rVar = (context == null || (displayManager = (DisplayManager) context.getSystemService("display")) == null) ? null : new r(this, displayManager);
        this.f6301b = rVar;
        this.f6302c = rVar != null ? s.f6295r : null;
        this.f6310k = -9223372036854775807L;
        this.f6311l = -9223372036854775807L;
        this.f6305f = -1.0f;
        this.f6308i = 1.0f;
        this.f6309j = 0;
    }

    public static void a(t tVar, Display display) {
        tVar.getClass();
        if (display != null) {
            long refreshRate = (long) (1.0E9d / display.getRefreshRate());
            tVar.f6310k = refreshRate;
            tVar.f6311l = (refreshRate * 80) / 100;
        } else {
            x1.c.x("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            tVar.f6310k = -9223372036854775807L;
            tVar.f6311l = -9223372036854775807L;
        }
    }

    public final void b() {
        Surface surface;
        if (x1.y.f16720a < 30 || (surface = this.f6304e) == null || this.f6309j == Integer.MIN_VALUE || this.f6307h == 0.0f) {
            return;
        }
        this.f6307h = 0.0f;
        q.a(surface, 0.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c() {
        /*
            r9 = this;
            int r0 = x1.y.f16720a
            r1 = 30
            if (r0 < r1) goto L8d
            android.view.Surface r0 = r9.f6304e
            if (r0 != 0) goto Lc
            goto L8d
        Lc:
            O1.g r0 = r9.f6300a
            O1.f r2 = r0.f6225a
            boolean r2 = r2.a()
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r2 == 0) goto L39
            O1.f r2 = r0.f6225a
            boolean r2 = r2.a()
            if (r2 == 0) goto L37
            O1.f r2 = r0.f6225a
            long r4 = r2.f6221e
            r6 = 0
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 != 0) goto L2b
            goto L2e
        L2b:
            long r6 = r2.f6222f
            long r6 = r6 / r4
        L2e:
            double r4 = (double) r6
            r6 = 4741671816366391296(0x41cdcd6500000000, double:1.0E9)
            double r6 = r6 / r4
            float r2 = (float) r6
            goto L3b
        L37:
            r2 = r3
            goto L3b
        L39:
            float r2 = r9.f6305f
        L3b:
            float r4 = r9.f6306g
            int r5 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r5 != 0) goto L42
            return
        L42:
            int r5 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r5 == 0) goto L80
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 == 0) goto L80
            O1.f r1 = r0.f6225a
            boolean r1 = r1.a()
            if (r1 == 0) goto L71
            O1.f r1 = r0.f6225a
            boolean r1 = r1.a()
            if (r1 == 0) goto L5f
            O1.f r0 = r0.f6225a
            long r0 = r0.f6222f
            goto L64
        L5f:
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L64:
            r3 = 5000000000(0x12a05f200, double:2.470328229E-314)
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 < 0) goto L71
            r0 = 1017370378(0x3ca3d70a, float:0.02)
            goto L73
        L71:
            r0 = 1065353216(0x3f800000, float:1.0)
        L73:
            float r1 = r9.f6306g
            float r1 = r2 - r1
            float r1 = java.lang.Math.abs(r1)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L8d
            goto L87
        L80:
            if (r5 == 0) goto L83
            goto L87
        L83:
            int r0 = r0.f6229e
            if (r0 < r1) goto L8d
        L87:
            r9.f6306g = r2
            r0 = 0
            r9.d(r0)
        L8d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: O1.t.c():void");
    }

    public final void d(boolean z4) {
        Surface surface;
        float f5;
        if (x1.y.f16720a < 30 || (surface = this.f6304e) == null || this.f6309j == Integer.MIN_VALUE) {
            return;
        }
        if (this.f6303d) {
            float f6 = this.f6306g;
            if (f6 != -1.0f) {
                f5 = f6 * this.f6308i;
                if (z4 && this.f6307h == f5) {
                    return;
                }
                this.f6307h = f5;
                q.a(surface, f5);
            }
        }
        f5 = 0.0f;
        if (z4) {
        }
        this.f6307h = f5;
        q.a(surface, f5);
    }
}

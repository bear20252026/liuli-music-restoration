package z0;

import android.graphics.Outline;
import android.os.Build;
import e4.AbstractC0691c;
import f0.AbstractC0697a;
import f0.C0700d;
import f0.C0701e;
import f0.C0702f;
import g0.C0732i;

/* renamed from: z0.w0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1851w0 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f17705a = true;

    /* renamed from: b, reason: collision with root package name */
    public final Outline f17706b;

    /* renamed from: c, reason: collision with root package name */
    public g0.I f17707c;

    /* renamed from: d, reason: collision with root package name */
    public C0732i f17708d;

    /* renamed from: e, reason: collision with root package name */
    public g0.J f17709e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f17710f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f17711g;

    /* renamed from: h, reason: collision with root package name */
    public g0.J f17712h;

    /* renamed from: i, reason: collision with root package name */
    public C0701e f17713i;

    /* renamed from: j, reason: collision with root package name */
    public float f17714j;

    /* renamed from: k, reason: collision with root package name */
    public long f17715k;

    /* renamed from: l, reason: collision with root package name */
    public long f17716l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f17717m;

    public C1851w0() {
        Outline outline = new Outline();
        outline.setAlpha(1.0f);
        this.f17706b = outline;
        this.f17715k = 0L;
        this.f17716l = 0L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0065, code lost:
    
        if (f0.AbstractC0697a.b(r5.f9525e) == r2) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(g0.r r21) {
        /*
            r20 = this;
            r0 = r20
            r1 = r21
            r20.d()
            g0.J r2 = r0.f17709e
            r3 = 1
            if (r2 == 0) goto L11
            r1.h(r2, r3)
            goto Lf2
        L11:
            float r2 = r0.f17714j
            r4 = 0
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 <= 0) goto Lc6
            g0.J r4 = r0.f17712h
            f0.e r5 = r0.f17713i
            if (r4 == 0) goto L68
            long r6 = r0.f17715k
            long r8 = r0.f17716l
            if (r5 == 0) goto L68
            boolean r10 = e3.g.E(r5)
            if (r10 != 0) goto L2b
            goto L68
        L2b:
            float r10 = f0.C0699c.d(r6)
            float r11 = r5.f9521a
            int r10 = (r11 > r10 ? 1 : (r11 == r10 ? 0 : -1))
            if (r10 != 0) goto L68
            float r10 = f0.C0699c.e(r6)
            float r11 = r5.f9522b
            int r10 = (r11 > r10 ? 1 : (r11 == r10 ? 0 : -1))
            if (r10 != 0) goto L68
            float r10 = f0.C0699c.d(r6)
            float r11 = f0.C0702f.d(r8)
            float r11 = r11 + r10
            float r10 = r5.f9523c
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r10 != 0) goto L68
            float r6 = f0.C0699c.e(r6)
            float r7 = f0.C0702f.b(r8)
            float r7 = r7 + r6
            float r6 = r5.f9524d
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 != 0) goto L68
            long r5 = r5.f9525e
            float r5 = f0.AbstractC0697a.b(r5)
            int r2 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r2 != 0) goto L68
            goto Lc2
        L68:
            long r5 = r0.f17715k
            float r8 = f0.C0699c.d(r5)
            long r5 = r0.f17715k
            float r9 = f0.C0699c.e(r5)
            long r5 = r0.f17715k
            float r2 = f0.C0699c.d(r5)
            long r5 = r0.f17716l
            float r5 = f0.C0702f.d(r5)
            float r10 = r5 + r2
            long r5 = r0.f17715k
            float r2 = f0.C0699c.e(r5)
            long r5 = r0.f17716l
            float r5 = f0.C0702f.b(r5)
            float r11 = r5 + r2
            float r2 = r0.f17714j
            long r5 = e1.AbstractC0672c.b(r2, r2)
            float r2 = f0.AbstractC0697a.b(r5)
            float r5 = f0.AbstractC0697a.c(r5)
            long r18 = e1.AbstractC0672c.b(r2, r5)
            f0.e r2 = new f0.e
            r7 = r2
            r12 = r18
            r14 = r18
            r16 = r18
            r7.<init>(r8, r9, r10, r11, r12, r14, r16, r18)
            if (r4 != 0) goto Lb5
            g0.i r4 = g0.L.h()
            goto Lbb
        Lb5:
            r5 = r4
            g0.i r5 = (g0.C0732i) r5
            r5.f()
        Lbb:
            g0.J.b(r4, r2)
            r0.f17713i = r2
            r0.f17712h = r4
        Lc2:
            r1.h(r4, r3)
            goto Lf2
        Lc6:
            long r2 = r0.f17715k
            float r2 = f0.C0699c.d(r2)
            long r3 = r0.f17715k
            float r3 = f0.C0699c.e(r3)
            long r4 = r0.f17715k
            float r4 = f0.C0699c.d(r4)
            long r5 = r0.f17716l
            float r5 = f0.C0702f.d(r5)
            float r4 = r4 + r5
            long r5 = r0.f17715k
            float r5 = f0.C0699c.e(r5)
            long r6 = r0.f17716l
            float r6 = f0.C0702f.b(r6)
            float r5 = r5 + r6
            r6 = 1
            r1 = r21
            r1.i(r2, r3, r4, r5, r6)
        Lf2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.C1851w0.a(g0.r):void");
    }

    public final Outline b() {
        d();
        if (this.f17717m && this.f17705a) {
            return this.f17706b;
        }
        return null;
    }

    public final boolean c(g0.I i5, float f5, boolean z4, float f6, long j5) {
        this.f17706b.setAlpha(f5);
        boolean z5 = !C3.l.a(this.f17707c, i5);
        if (z5) {
            this.f17707c = i5;
            this.f17710f = true;
        }
        this.f17716l = j5;
        boolean z6 = i5 != null && (z4 || f6 > 0.0f);
        if (this.f17717m != z6) {
            this.f17717m = z6;
            this.f17710f = true;
        }
        return z5;
    }

    public final void d() {
        if (this.f17710f) {
            this.f17715k = 0L;
            this.f17714j = 0.0f;
            this.f17709e = null;
            this.f17710f = false;
            this.f17711g = false;
            g0.I i5 = this.f17707c;
            Outline outline = this.f17706b;
            if (i5 == null || !this.f17717m || C0702f.d(this.f17716l) <= 0.0f || C0702f.b(this.f17716l) <= 0.0f) {
                outline.setEmpty();
                return;
            }
            this.f17705a = true;
            if (i5 instanceof g0.G) {
                C0700d c0700d = ((g0.G) i5).f9592a;
                float f5 = c0700d.f9517a;
                float f6 = c0700d.f9518b;
                this.f17715k = e3.d.r(f5, f6);
                this.f17716l = AbstractC0691c.i(c0700d.d(), c0700d.c());
                outline.setRect(Math.round(c0700d.f9517a), Math.round(f6), Math.round(c0700d.f9519c), Math.round(c0700d.f9520d));
                return;
            }
            if (!(i5 instanceof g0.H)) {
                if (i5 instanceof g0.F) {
                    e(((g0.F) i5).f9591a);
                    return;
                }
                return;
            }
            C0701e c0701e = ((g0.H) i5).f9593a;
            float b5 = AbstractC0697a.b(c0701e.f9525e);
            float f7 = c0701e.f9521a;
            float f8 = c0701e.f9522b;
            this.f17715k = e3.d.r(f7, f8);
            this.f17716l = AbstractC0691c.i(c0701e.b(), c0701e.a());
            if (e3.g.E(c0701e)) {
                this.f17706b.setRoundRect(Math.round(f7), Math.round(f8), Math.round(c0701e.f9523c), Math.round(c0701e.f9524d), b5);
                this.f17714j = b5;
                return;
            }
            C0732i c0732i = this.f17708d;
            if (c0732i == null) {
                c0732i = g0.L.h();
                this.f17708d = c0732i;
            }
            c0732i.f();
            g0.J.b(c0732i, c0701e);
            e(c0732i);
        }
    }

    public final void e(g0.J j5) {
        int i5 = Build.VERSION.SDK_INT;
        Outline outline = this.f17706b;
        if (i5 <= 28 && !((C0732i) j5).f9667a.isConvex()) {
            this.f17705a = false;
            outline.setEmpty();
            this.f17711g = true;
        } else {
            if (!(j5 instanceof C0732i)) {
                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
            }
            outline.setConvexPath(((C0732i) j5).f9667a);
            this.f17711g = !outline.canClip();
        }
        this.f17709e = j5;
    }
}

package L2;

import N.C0346d;
import N.C0349e0;
import N.C0357i0;
import N.V;
import N.z0;
import N3.AbstractC0419y;
import N3.G;
import N3.n0;
import Q3.AbstractC0448i;
import Q3.T;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Trace;
import e1.AbstractC0672c;
import f0.C0702f;
import g0.C0730g;
import g0.C0735l;
import i0.InterfaceC0811d;
import l0.AbstractC0944b;
import l0.C0943a;
import w0.C1641k;
import w0.InterfaceC1642l;

/* loaded from: classes.dex */
public final class r extends AbstractC0944b implements z0 {

    /* renamed from: G, reason: collision with root package name */
    public static final C0337c f4949G = new C0337c(1);

    /* renamed from: A, reason: collision with root package name */
    public InterfaceC1642l f4950A;

    /* renamed from: B, reason: collision with root package name */
    public int f4951B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f4952C;

    /* renamed from: D, reason: collision with root package name */
    public final C0357i0 f4953D;

    /* renamed from: E, reason: collision with root package name */
    public final C0357i0 f4954E;

    /* renamed from: F, reason: collision with root package name */
    public final C0357i0 f4955F;

    /* renamed from: r, reason: collision with root package name */
    public S3.c f4956r;

    /* renamed from: s, reason: collision with root package name */
    public final T f4957s = AbstractC0448i.b(new C0702f(0));

    /* renamed from: t, reason: collision with root package name */
    public final C0357i0 f4958t;

    /* renamed from: u, reason: collision with root package name */
    public final C0349e0 f4959u;

    /* renamed from: v, reason: collision with root package name */
    public final C0357i0 f4960v;

    /* renamed from: w, reason: collision with root package name */
    public i f4961w;

    /* renamed from: x, reason: collision with root package name */
    public AbstractC0944b f4962x;

    /* renamed from: y, reason: collision with root package name */
    public B3.c f4963y;

    /* renamed from: z, reason: collision with root package name */
    public B3.c f4964z;

    public r(V2.i iVar, K2.l lVar) {
        V v4 = V.f5595s;
        this.f4958t = C0346d.Q(null, v4);
        this.f4959u = C0346d.N(1.0f);
        this.f4960v = C0346d.Q(null, v4);
        C0339e c0339e = C0339e.f4927a;
        this.f4961w = c0339e;
        this.f4963y = f4949G;
        this.f4950A = C1641k.f16075b;
        this.f4951B = 1;
        this.f4953D = C0346d.Q(c0339e, v4);
        this.f4954E = C0346d.Q(iVar, v4);
        this.f4955F = C0346d.Q(lVar, v4);
    }

    @Override // N.z0
    public final void a() {
        Trace.beginSection("AsyncImagePainter.onRemembered");
        try {
            if (this.f4956r == null) {
                n0 b5 = AbstractC0419y.b();
                U3.e eVar = G.f6020a;
                S3.c a5 = AbstractC0419y.a(AbstractC0672c.x(b5, S3.m.f7169a.f6357s));
                this.f4956r = a5;
                Object obj = this.f4962x;
                z0 z0Var = obj instanceof z0 ? (z0) obj : null;
                if (z0Var != null) {
                    z0Var.a();
                }
                if (this.f4952C) {
                    V2.h a6 = V2.i.a((V2.i) this.f4954E.getValue());
                    a6.f7405b = ((K2.l) this.f4955F.getValue()).f4658b;
                    a6.f7403O = null;
                    V2.i a7 = a6.a();
                    Drawable b6 = Z2.d.b(a7, a7.f7436G, a7.f7435F, a7.f7440M.f7365j);
                    k(new g(b6 != null ? j(b6) : null));
                } else {
                    AbstractC0419y.s(a5, null, null, new m(this, null), 3);
                }
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // N.z0
    public final void b() {
        S3.c cVar = this.f4956r;
        if (cVar != null) {
            AbstractC0419y.d(cVar, null);
        }
        this.f4956r = null;
        Object obj = this.f4962x;
        z0 z0Var = obj instanceof z0 ? (z0) obj : null;
        if (z0Var != null) {
            z0Var.b();
        }
    }

    @Override // l0.AbstractC0944b
    public final void c(float f5) {
        this.f4959u.k(f5);
    }

    @Override // N.z0
    public final void d() {
        S3.c cVar = this.f4956r;
        if (cVar != null) {
            AbstractC0419y.d(cVar, null);
        }
        this.f4956r = null;
        Object obj = this.f4962x;
        z0 z0Var = obj instanceof z0 ? (z0) obj : null;
        if (z0Var != null) {
            z0Var.d();
        }
    }

    @Override // l0.AbstractC0944b
    public final void e(C0735l c0735l) {
        this.f4960v.setValue(c0735l);
    }

    @Override // l0.AbstractC0944b
    public final long h() {
        AbstractC0944b abstractC0944b = (AbstractC0944b) this.f4958t.getValue();
        if (abstractC0944b != null) {
            return abstractC0944b.h();
        }
        return 9205357640488583168L;
    }

    @Override // l0.AbstractC0944b
    public final void i(InterfaceC0811d interfaceC0811d) {
        C0702f c0702f = new C0702f(interfaceC0811d.d());
        T t4 = this.f4957s;
        t4.getClass();
        t4.m(null, c0702f);
        AbstractC0944b abstractC0944b = (AbstractC0944b) this.f4958t.getValue();
        if (abstractC0944b != null) {
            abstractC0944b.g(interfaceC0811d, interfaceC0811d.d(), this.f4959u.j(), (C0735l) this.f4960v.getValue());
        }
    }

    public final AbstractC0944b j(Drawable drawable) {
        if (!(drawable instanceof BitmapDrawable)) {
            return new a3.b(drawable.mutate());
        }
        Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
        C0730g c0730g = new C0730g(bitmap);
        int i5 = this.f4951B;
        C0943a c0943a = new C0943a(c0730g, 0L, q0.c.d(bitmap.getWidth(), bitmap.getHeight()));
        c0943a.f11017u = i5;
        return c0943a;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k(L2.i r14) {
        /*
            r13 = this;
            L2.i r0 = r13.f4961w
            B3.c r1 = r13.f4963y
            java.lang.Object r14 = r1.invoke(r14)
            L2.i r14 = (L2.i) r14
            r13.f4961w = r14
            N.i0 r1 = r13.f4953D
            r1.setValue(r14)
            boolean r1 = r14 instanceof L2.h
            r2 = 0
            if (r1 == 0) goto L1c
            r1 = r14
            L2.h r1 = (L2.h) r1
            V2.p r1 = r1.f4932b
            goto L25
        L1c:
            boolean r1 = r14 instanceof L2.f
            if (r1 == 0) goto L63
            r1 = r14
            L2.f r1 = (L2.f) r1
            V2.e r1 = r1.f4929b
        L25:
            V2.i r3 = r1.b()
            Y2.e r3 = r3.f7453m
            L2.s r4 = L2.t.f4965a
            Y2.f r3 = r3.a(r4, r1)
            boolean r4 = r3 instanceof Y2.b
            if (r4 == 0) goto L63
            l0.b r4 = r0.a()
            boolean r5 = r0 instanceof L2.g
            if (r5 == 0) goto L3f
            r7 = r4
            goto L40
        L3f:
            r7 = r2
        L40:
            l0.b r8 = r14.a()
            w0.l r9 = r13.f4950A
            Y2.b r3 = (Y2.b) r3
            boolean r4 = r1 instanceof V2.p
            if (r4 == 0) goto L56
            V2.p r1 = (V2.p) r1
            boolean r1 = r1.f7492g
            if (r1 != 0) goto L53
            goto L56
        L53:
            r1 = 0
        L54:
            r11 = r1
            goto L58
        L56:
            r1 = 1
            goto L54
        L58:
            L2.z r1 = new L2.z
            boolean r12 = r3.f7856d
            int r10 = r3.f7855c
            r6 = r1
            r6.<init>(r7, r8, r9, r10, r11, r12)
            goto L64
        L63:
            r1 = r2
        L64:
            if (r1 == 0) goto L67
            goto L6b
        L67:
            l0.b r1 = r14.a()
        L6b:
            r13.f4962x = r1
            N.i0 r3 = r13.f4958t
            r3.setValue(r1)
            S3.c r1 = r13.f4956r
            if (r1 == 0) goto La1
            l0.b r1 = r0.a()
            l0.b r3 = r14.a()
            if (r1 == r3) goto La1
            l0.b r0 = r0.a()
            boolean r1 = r0 instanceof N.z0
            if (r1 == 0) goto L8b
            N.z0 r0 = (N.z0) r0
            goto L8c
        L8b:
            r0 = r2
        L8c:
            if (r0 == 0) goto L91
            r0.d()
        L91:
            l0.b r0 = r14.a()
            boolean r1 = r0 instanceof N.z0
            if (r1 == 0) goto L9c
            r2 = r0
            N.z0 r2 = (N.z0) r2
        L9c:
            if (r2 == 0) goto La1
            r2.a()
        La1:
            B3.c r0 = r13.f4964z
            if (r0 == 0) goto La8
            r0.invoke(r14)
        La8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: L2.r.k(L2.i):void");
    }
}

package L;

import B2.b0;
import N.C0346d;
import N.C0349e0;
import N.C0357i0;
import N.V;
import java.util.Collection;
import java.util.Iterator;
import p.A0;
import p.InterfaceC1260l;
import p3.C1315w;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final B3.c f4825a;

    /* renamed from: b, reason: collision with root package name */
    public final B3.a f4826b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1260l f4827c;

    /* renamed from: d, reason: collision with root package name */
    public final B3.c f4828d;

    /* renamed from: e, reason: collision with root package name */
    public final A f4829e = new A();

    /* renamed from: f, reason: collision with root package name */
    public final E.v f4830f = new E.v(this);

    /* renamed from: g, reason: collision with root package name */
    public final C0357i0 f4831g;

    /* renamed from: h, reason: collision with root package name */
    public final N.F f4832h;

    /* renamed from: i, reason: collision with root package name */
    public final N.F f4833i;

    /* renamed from: j, reason: collision with root package name */
    public final C0349e0 f4834j;

    /* renamed from: k, reason: collision with root package name */
    public final C0349e0 f4835k;

    /* renamed from: l, reason: collision with root package name */
    public final C0357i0 f4836l;

    /* renamed from: m, reason: collision with root package name */
    public final C0357i0 f4837m;

    /* renamed from: n, reason: collision with root package name */
    public final r f4838n;

    public t(Object obj, b0 b0Var, A.b bVar, A0 a02, B3.c cVar) {
        this.f4825a = b0Var;
        this.f4826b = bVar;
        this.f4827c = a02;
        this.f4828d = cVar;
        V v4 = V.f5595s;
        this.f4831g = C0346d.Q(obj, v4);
        this.f4832h = C0346d.F(new C0331l(this, 4));
        this.f4833i = C0346d.F(new C0331l(this, 2));
        this.f4834j = C0346d.N(Float.NaN);
        C0346d.G(new C0331l(this, 3), v4);
        this.f4835k = C0346d.N(0.0f);
        this.f4836l = C0346d.Q(null, v4);
        this.f4837m = C0346d.Q(new B(C1315w.f13648n), v4);
        this.f4838n = new r(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.Object r7, q.n0 r8, L.C0324e r9, s3.InterfaceC1488d r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof L.C0334o
            if (r0 == 0) goto L13
            r0 = r10
            L.o r0 = (L.C0334o) r0
            int r1 = r0.f4812q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4812q = r1
            goto L18
        L13:
            L.o r0 = new L.o
            r0.<init>(r6, r10)
        L18:
            java.lang.Object r10 = r0.f4810o
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f4812q
            r3 = 0
            r4 = 1056964608(0x3f000000, float:0.5)
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 != r5) goto L2f
            L.t r7 = r0.f4809n
            e3.d.a0(r10)     // Catch: java.lang.Throwable -> L2c
            goto L61
        L2c:
            r8 = move-exception
            goto La3
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            e3.d.a0(r10)
            L.B r10 = r6.d()
            java.util.Map r10 = r10.f4701a
            boolean r10 = r10.containsKey(r7)
            if (r10 == 0) goto Ldd
            L.A r10 = r6.f4829e     // Catch: java.lang.Throwable -> La1
            L.q r2 = new L.q     // Catch: java.lang.Throwable -> La1
            r2.<init>(r6, r7, r9, r3)     // Catch: java.lang.Throwable -> La1
            r0.f4809n = r6     // Catch: java.lang.Throwable -> La1
            r0.f4812q = r5     // Catch: java.lang.Throwable -> La1
            r10.getClass()     // Catch: java.lang.Throwable -> L9d
            L.z r7 = new L.z     // Catch: java.lang.Throwable -> L9d
            r7.<init>(r8, r10, r2, r3)     // Catch: java.lang.Throwable -> L9d
            java.lang.Object r7 = N3.AbstractC0419y.f(r7, r0)     // Catch: java.lang.Throwable -> L9d
            if (r7 != r1) goto L60
            return r1
        L60:
            r7 = r6
        L61:
            r7.i(r3)
            L.B r8 = r7.d()
            N.e0 r9 = r7.f4834j
            float r10 = r9.j()
            java.lang.Object r8 = r8.a(r10)
            if (r8 == 0) goto Le0
            float r9 = r9.j()
            L.B r10 = r7.d()
            float r10 = r10.d(r8)
            float r9 = r9 - r10
            float r9 = java.lang.Math.abs(r9)
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r9 > 0) goto Le0
            B3.c r9 = r7.f4828d
            java.lang.Object r9 = r9.invoke(r8)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto Le0
            r7.h(r8)
            goto Le0
        L9b:
            r8 = r7
            goto L9f
        L9d:
            r7 = move-exception
            goto L9b
        L9f:
            r7 = r6
            goto La3
        La1:
            r8 = move-exception
            goto L9f
        La3:
            r7.i(r3)
            L.B r9 = r7.d()
            N.e0 r10 = r7.f4834j
            float r0 = r10.j()
            java.lang.Object r9 = r9.a(r0)
            if (r9 == 0) goto Ldc
            float r10 = r10.j()
            L.B r0 = r7.d()
            float r0 = r0.d(r9)
            float r10 = r10 - r0
            float r10 = java.lang.Math.abs(r10)
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r10 > 0) goto Ldc
            B3.c r10 = r7.f4828d
            java.lang.Object r10 = r10.invoke(r9)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto Ldc
            r7.h(r9)
        Ldc:
            throw r8
        Ldd:
            r6.h(r7)
        Le0:
            o3.z r7 = o3.z.f13166a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: L.t.a(java.lang.Object, q.n0, L.e, s3.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(q.n0 r7, L.s r8, s3.InterfaceC1488d r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof L.C0330k
            if (r0 == 0) goto L13
            r0 = r9
            L.k r0 = (L.C0330k) r0
            int r1 = r0.f4799q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4799q = r1
            goto L18
        L13:
            L.k r0 = new L.k
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.f4797o
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f4799q
            r3 = 1056964608(0x3f000000, float:0.5)
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 != r4) goto L2d
            L.t r7 = r0.f4796n
            e3.d.a0(r9)     // Catch: java.lang.Throwable -> L2b
            goto L54
        L2b:
            r8 = move-exception
            goto L95
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            e3.d.a0(r9)
            L.A r9 = r6.f4829e     // Catch: java.lang.Throwable -> L93
            L.n r2 = new L.n     // Catch: java.lang.Throwable -> L93
            r5 = 0
            r2.<init>(r8, r6, r5)     // Catch: java.lang.Throwable -> L93
            r0.f4796n = r6     // Catch: java.lang.Throwable -> L93
            r0.f4799q = r4     // Catch: java.lang.Throwable -> L93
            r9.getClass()     // Catch: java.lang.Throwable -> L8f
            L.z r8 = new L.z     // Catch: java.lang.Throwable -> L8f
            r8.<init>(r7, r9, r2, r5)     // Catch: java.lang.Throwable -> L8f
            java.lang.Object r7 = N3.AbstractC0419y.f(r8, r0)     // Catch: java.lang.Throwable -> L8f
            if (r7 != r1) goto L53
            return r1
        L53:
            r7 = r6
        L54:
            L.B r8 = r7.d()
            N.e0 r9 = r7.f4834j
            float r0 = r9.j()
            java.lang.Object r8 = r8.a(r0)
            if (r8 == 0) goto L8a
            float r9 = r9.j()
            L.B r0 = r7.d()
            float r0 = r0.d(r8)
            float r9 = r9 - r0
            float r9 = java.lang.Math.abs(r9)
            int r9 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r9 > 0) goto L8a
            B3.c r9 = r7.f4828d
            java.lang.Object r9 = r9.invoke(r8)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L8a
            r7.h(r8)
        L8a:
            o3.z r7 = o3.z.f13166a
            return r7
        L8d:
            r8 = r7
            goto L91
        L8f:
            r7 = move-exception
            goto L8d
        L91:
            r7 = r6
            goto L95
        L93:
            r8 = move-exception
            goto L91
        L95:
            L.B r9 = r7.d()
            N.e0 r0 = r7.f4834j
            float r1 = r0.j()
            java.lang.Object r9 = r9.a(r1)
            if (r9 == 0) goto Lcb
            float r0 = r0.j()
            L.B r1 = r7.d()
            float r1 = r1.d(r9)
            float r0 = r0 - r1
            float r0 = java.lang.Math.abs(r0)
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 > 0) goto Lcb
            B3.c r0 = r7.f4828d
            java.lang.Object r0 = r0.invoke(r9)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lcb
            r7.h(r9)
        Lcb:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: L.t.b(q.n0, L.s, s3.d):java.lang.Object");
    }

    public final Object c(float f5, float f6, Object obj) {
        Object b5;
        B d5 = d();
        float d6 = d5.d(obj);
        float floatValue = ((Number) this.f4826b.a()).floatValue();
        if (d6 == f5 || Float.isNaN(d6)) {
            return obj;
        }
        B3.c cVar = this.f4825a;
        if (d6 < f5) {
            if (f6 >= floatValue) {
                Object b6 = d5.b(f5, true);
                C3.l.c(b6);
                return b6;
            }
            b5 = d5.b(f5, true);
            C3.l.c(b5);
            if (f5 < Math.abs(Math.abs(((Number) cVar.invoke(Float.valueOf(Math.abs(d5.d(b5) - d6)))).floatValue()) + d6)) {
                return obj;
            }
        } else {
            if (f6 <= (-floatValue)) {
                Object b7 = d5.b(f5, false);
                C3.l.c(b7);
                return b7;
            }
            b5 = d5.b(f5, false);
            C3.l.c(b5);
            float abs = Math.abs(d6 - Math.abs(((Number) cVar.invoke(Float.valueOf(Math.abs(d6 - d5.d(b5))))).floatValue()));
            if (f5 < 0.0f) {
                if (Math.abs(f5) < abs) {
                    return obj;
                }
            } else if (f5 > abs) {
                return obj;
            }
        }
        return b5;
    }

    public final B d() {
        return (B) this.f4837m.getValue();
    }

    public final float e() {
        return this.f4834j.j();
    }

    public final float f(float f5) {
        Float valueOf;
        float e5 = (Float.isNaN(e()) ? 0.0f : e()) + f5;
        float c5 = d().c();
        Collection values = d().f4701a.values();
        C3.l.f(values, "<this>");
        Iterator it = values.iterator();
        if (it.hasNext()) {
            float floatValue = ((Number) it.next()).floatValue();
            while (it.hasNext()) {
                floatValue = Math.max(floatValue, ((Number) it.next()).floatValue());
            }
            valueOf = Float.valueOf(floatValue);
        } else {
            valueOf = null;
        }
        return m4.d.p(e5, c5, valueOf != null ? valueOf.floatValue() : Float.NaN);
    }

    public final float g() {
        if (!Float.isNaN(e())) {
            return e();
        }
        throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?".toString());
    }

    public final void h(Object obj) {
        this.f4831g.setValue(obj);
    }

    public final void i(Object obj) {
        this.f4836l.setValue(obj);
    }
}

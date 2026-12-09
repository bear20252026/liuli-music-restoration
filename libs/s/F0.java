package s;

import f0.C0699c;
import r.C1370d;
import s3.InterfaceC1488d;
import y0.AbstractC1753f;

/* loaded from: classes.dex */
public final class F0 {

    /* renamed from: a, reason: collision with root package name */
    public InterfaceC1461y0 f14254a;

    /* renamed from: b, reason: collision with root package name */
    public q.u0 f14255b;

    /* renamed from: c, reason: collision with root package name */
    public Z f14256c;

    /* renamed from: d, reason: collision with root package name */
    public EnumC1418c0 f14257d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f14258e;

    /* renamed from: f, reason: collision with root package name */
    public B2.C f14259f;

    /* renamed from: g, reason: collision with root package name */
    public int f14260g = 1;

    /* renamed from: h, reason: collision with root package name */
    public InterfaceC1426g0 f14261h = androidx.compose.foundation.gestures.a.f8318a;

    /* renamed from: i, reason: collision with root package name */
    public final C0 f14262i = new C0(this);

    /* renamed from: j, reason: collision with root package name */
    public final C1370d f14263j = new C1370d(2, this);

    public F0(InterfaceC1461y0 interfaceC1461y0, q.u0 u0Var, Z z4, EnumC1418c0 enumC1418c0, boolean z5, B2.C c5) {
        this.f14254a = interfaceC1461y0;
        this.f14255b = u0Var;
        this.f14256c = z4;
        this.f14257d = enumC1418c0;
        this.f14258e = z5;
        this.f14259f = c5;
    }

    public static final long a(F0 f02, InterfaceC1426g0 interfaceC1426g0, long j5, int i5) {
        long j6;
        r0.f fVar = (r0.f) f02.f14259f.f450o;
        r0.f fVar2 = null;
        r0.f fVar3 = (fVar == null || !fVar.f7945z) ? null : (r0.f) AbstractC1753f.k(fVar);
        long j7 = 0;
        long q5 = fVar3 != null ? fVar3.q(j5, i5) : 0L;
        long g5 = C0699c.g(j5, q5);
        long d5 = f02.d(f02.g(interfaceC1426g0.a(f02.f(f02.d(C0699c.a(g5, 0.0f, f02.f14257d == EnumC1418c0.f14419o ? 1 : 2))))));
        long g6 = C0699c.g(g5, d5);
        r0.f fVar4 = (r0.f) f02.f14259f.f450o;
        if (fVar4 != null && fVar4.f7945z) {
            fVar2 = (r0.f) AbstractC1753f.k(fVar4);
        }
        r0.f fVar5 = fVar2;
        if (fVar5 != null) {
            j6 = d5;
            j7 = fVar5.N(i5, d5, g6);
        } else {
            j6 = d5;
        }
        return C0699c.h(C0699c.h(q5, j6), j7);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Type inference failed for: r14v2, types: [C3.v, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(long r12, s3.InterfaceC1488d r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof s.C1463z0
            if (r0 == 0) goto L13
            r0 = r14
            s.z0 r0 = (s.C1463z0) r0
            int r1 = r0.f14590q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14590q = r1
            goto L18
        L13:
            s.z0 r0 = new s.z0
            r0.<init>(r11, r14)
        L18:
            java.lang.Object r14 = r0.f14588o
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f14590q
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            C3.v r12 = r0.f14587n
            e3.d.a0(r14)
            goto L53
        L29:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L31:
            e3.d.a0(r14)
            C3.v r14 = new C3.v
            r14.<init>()
            r14.f1300n = r12
            q.n0 r2 = q.n0.f13843n
            s.B0 r10 = new s.B0
            r9 = 0
            r4 = r10
            r5 = r11
            r6 = r14
            r7 = r12
            r4.<init>(r5, r6, r7, r9)
            r0.f14587n = r14
            r0.f14590q = r3
            java.lang.Object r12 = r11.e(r2, r10, r0)
            if (r12 != r1) goto L52
            return r1
        L52:
            r12 = r14
        L53:
            long r12 = r12.f1300n
            T0.o r14 = new T0.o
            r14.<init>(r12)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: s.F0.b(long, s3.d):java.lang.Object");
    }

    public final float c(float f5) {
        return this.f14258e ? f5 * (-1) : f5;
    }

    public final long d(long j5) {
        return this.f14258e ? C0699c.i(-1.0f, j5) : j5;
    }

    public final Object e(q.n0 n0Var, B3.e eVar, InterfaceC1488d interfaceC1488d) {
        Object d5 = this.f14254a.d(n0Var, new E0(this, eVar, null), interfaceC1488d);
        return d5 == t3.a.f14864n ? d5 : o3.z.f13166a;
    }

    public final float f(long j5) {
        return this.f14257d == EnumC1418c0.f14419o ? C0699c.d(j5) : C0699c.e(j5);
    }

    public final long g(float f5) {
        if (f5 == 0.0f) {
            return 0L;
        }
        return this.f14257d == EnumC1418c0.f14419o ? e3.d.r(f5, 0.0f) : e3.d.r(0.0f, f5);
    }
}

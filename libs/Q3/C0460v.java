package Q3;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: Q3.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0460v extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f6881n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ J f6882o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0444e f6883p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ y f6884q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f6885r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0460v(P p4, InterfaceC0444e interfaceC0444e, T t4, Float f5, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f6882o = p4;
        this.f6883p = interfaceC0444e;
        this.f6884q = t4;
        this.f6885r = f5;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C0460v((P) this.f6882o, this.f6883p, (T) this.f6884q, (Float) this.f6885r, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0460v) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x005b A[RETURN] */
    /* JADX WARN: Type inference failed for: r1v3, types: [B3.e, u3.i] */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            t3.a r0 = t3.a.f14864n
            int r1 = r8.f6881n
            r2 = 4
            r3 = 3
            r4 = 1
            Q3.e r5 = r8.f6883p
            r6 = 2
            Q3.y r7 = r8.f6884q
            if (r1 == 0) goto L27
            if (r1 == r4) goto L23
            if (r1 == r6) goto L1f
            if (r1 == r3) goto L23
            if (r1 != r2) goto L17
            goto L23
        L17:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1f:
            e3.d.a0(r9)
            goto L53
        L23:
            e3.d.a0(r9)
            goto L7f
        L27:
            e3.d.a0(r9)
            Q3.K r9 = Q3.I.f6784a
            Q3.J r1 = r8.f6882o
            if (r1 != r9) goto L39
            r8.f6881n = r4
            java.lang.Object r9 = r5.a(r7, r8)
            if (r9 != r0) goto L7f
            return r0
        L39:
            Q3.K r9 = Q3.I.f6785b
            r4 = 0
            if (r1 != r9) goto L5c
            r9 = r7
            R3.b r9 = (R3.AbstractC0462b) r9
            R3.D r9 = r9.j()
            Q3.t r1 = new Q3.t
            r1.<init>(r6, r4)
            r8.f6881n = r6
            java.lang.Object r9 = Q3.AbstractC0448i.h(r9, r1, r8)
            if (r9 != r0) goto L53
            return r0
        L53:
            r8.f6881n = r3
            java.lang.Object r9 = r5.a(r7, r8)
            if (r9 != r0) goto L7f
            return r0
        L5c:
            r9 = r7
            R3.b r9 = (R3.AbstractC0462b) r9
            R3.D r9 = r9.j()
            Q3.e r9 = r1.a(r9)
            Q3.e r9 = Q3.AbstractC0448i.f(r9)
            Q3.u r1 = new Q3.u
            Q3.T r7 = (Q3.T) r7
            java.lang.Object r3 = r8.f6885r
            java.lang.Float r3 = (java.lang.Float) r3
            r1.<init>(r5, r7, r3, r4)
            r8.f6881n = r2
            java.lang.Object r9 = Q3.AbstractC0448i.e(r9, r1, r8)
            if (r9 != r0) goto L7f
            return r0
        L7f:
            o3.z r9 = o3.z.f13166a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: Q3.C0460v.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

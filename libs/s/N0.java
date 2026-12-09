package s;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1547h;

/* loaded from: classes.dex */
public final class N0 extends AbstractC1547h implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public int f14321o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f14322p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0417w f14323q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ B3.f f14324r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ B3.c f14325s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ C1424f0 f14326t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N0(InterfaceC0417w interfaceC0417w, B3.f fVar, B3.c cVar, C1424f0 c1424f0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14323q = interfaceC0417w;
        this.f14324r = fVar;
        this.f14325s = cVar;
        this.f14326t = c1424f0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        N0 n02 = new N0(this.f14323q, this.f14324r, this.f14325s, this.f14326t, interfaceC1488d);
        n02.f14322p = obj;
        return n02;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((N0) create((s0.z) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0065  */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            t3.a r0 = t3.a.f14864n
            int r1 = r9.f14321o
            N3.w r2 = r9.f14323q
            r3 = 3
            r4 = 0
            r5 = 2
            r6 = 1
            s.f0 r7 = r9.f14326t
            if (r1 == 0) goto L26
            if (r1 == r6) goto L1e
            if (r1 != r5) goto L16
            e3.d.a0(r10)
            goto L61
        L16:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1e:
            java.lang.Object r1 = r9.f14322p
            s0.z r1 = (s0.z) r1
            e3.d.a0(r10)
            goto L41
        L26:
            e3.d.a0(r10)
            java.lang.Object r10 = r9.f14322p
            r1 = r10
            s0.z r1 = (s0.z) r1
            s.J0 r10 = new s.J0
            r10.<init>(r7, r4)
            N3.AbstractC0419y.s(r2, r4, r4, r10, r3)
            r9.f14322p = r1
            r9.f14321o = r6
            java.lang.Object r10 = s.e1.c(r1, r9, r3)
            if (r10 != r0) goto L41
            return r0
        L41:
            s0.q r10 = (s0.q) r10
            r10.a()
            s.S r6 = s.e1.f14444a
            B3.f r8 = r9.f14324r
            if (r8 == r6) goto L54
            s.K0 r6 = new s.K0
            r6.<init>(r8, r7, r10, r4)
            N3.AbstractC0419y.s(r2, r4, r4, r6, r3)
        L54:
            r9.f14322p = r4
            r9.f14321o = r5
            s0.i r10 = s0.EnumC1474i.f14627o
            java.lang.Object r10 = s.e1.e(r1, r10, r9)
            if (r10 != r0) goto L61
            return r0
        L61:
            s0.q r10 = (s0.q) r10
            if (r10 != 0) goto L6e
            s.L0 r10 = new s.L0
            r10.<init>(r7, r4)
            N3.AbstractC0419y.s(r2, r4, r4, r10, r3)
            goto L87
        L6e:
            r10.a()
            s.M0 r0 = new s.M0
            r0.<init>(r7, r4)
            N3.AbstractC0419y.s(r2, r4, r4, r0, r3)
            B3.c r0 = r9.f14325s
            if (r0 == 0) goto L87
            f0.c r1 = new f0.c
            long r2 = r10.f14640c
            r1.<init>(r2)
            r0.invoke(r1)
        L87:
            o3.z r10 = o3.z.f13166a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: s.N0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

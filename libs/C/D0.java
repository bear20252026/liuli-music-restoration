package C;

import N.InterfaceC0341a0;
import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class D0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public Object f692n;

    /* renamed from: o, reason: collision with root package name */
    public int f693o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f694p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ long f695q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ u.l f696r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D0(InterfaceC0341a0 interfaceC0341a0, long j5, u.l lVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f694p = interfaceC0341a0;
        this.f695q = j5;
        this.f696r = lVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new D0(this.f694p, this.f695q, this.f696r, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((D0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            t3.a r0 = t3.a.f14864n
            int r1 = r8.f693o
            u.l r2 = r8.f696r
            r3 = 2
            r4 = 1
            N.a0 r5 = r8.f694p
            if (r1 == 0) goto L28
            if (r1 == r4) goto L20
            if (r1 != r3) goto L18
            java.lang.Object r0 = r8.f692n
            u.n r0 = (u.n) r0
            e3.d.a0(r9)
            goto L5f
        L18:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L20:
            java.lang.Object r1 = r8.f692n
            N.a0 r1 = (N.InterfaceC0341a0) r1
            e3.d.a0(r9)
            goto L46
        L28:
            e3.d.a0(r9)
            java.lang.Object r9 = r5.getValue()
            u.n r9 = (u.n) r9
            if (r9 == 0) goto L4a
            u.m r1 = new u.m
            r1.<init>(r9)
            if (r2 == 0) goto L45
            r8.f692n = r5
            r8.f693o = r4
            java.lang.Object r9 = r2.a(r1, r8)
            if (r9 != r0) goto L45
            return r0
        L45:
            r1 = r5
        L46:
            r9 = 0
            r1.setValue(r9)
        L4a:
            u.n r9 = new u.n
            long r6 = r8.f695q
            r9.<init>(r6)
            if (r2 == 0) goto L60
            r8.f692n = r9
            r8.f693o = r3
            java.lang.Object r1 = r2.a(r9, r8)
            if (r1 != r0) goto L5e
            return r0
        L5e:
            r0 = r9
        L5f:
            r9 = r0
        L60:
            r5.setValue(r9)
            o3.z r9 = o3.z.f13166a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: C.D0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

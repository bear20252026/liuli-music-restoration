package r;

import s0.z;
import s3.InterfaceC1488d;
import u3.AbstractC1547h;

/* renamed from: r.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1372f extends AbstractC1547h implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public int f14019o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f14020p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.c f14021q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1372f(C1370d c1370d, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14021q = c1370d;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C1372f c1372f = new C1372f((C1370d) this.f14021q, interfaceC1488d);
        c1372f.f14020p = obj;
        return c1372f;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1372f) create((z) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0056  */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            t3.a r0 = t3.a.f14864n
            int r1 = r6.f14019o
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            e3.d.a0(r7)
            goto L52
        L10:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L18:
            java.lang.Object r1 = r6.f14020p
            s0.z r1 = (s0.z) r1
            e3.d.a0(r7)
            goto L33
        L20:
            e3.d.a0(r7)
            java.lang.Object r7 = r6.f14020p
            r1 = r7
            s0.z r1 = (s0.z) r1
            r6.f14020p = r1
            r6.f14019o = r3
            java.lang.Object r7 = e4.l.n(r1, r6)
            if (r7 != r0) goto L33
            return r0
        L33:
            s0.q r7 = (s0.q) r7
            r7.a()
            f0.c r3 = new f0.c
            long r4 = r7.f14640c
            r3.<init>(r4)
            B3.c r7 = r6.f14021q
            r7.invoke(r3)
            r7 = 0
            r6.f14020p = r7
            r6.f14019o = r2
            s0.i r7 = s0.EnumC1474i.f14627o
            java.lang.Object r7 = s.e1.e(r1, r7, r6)
            if (r7 != r0) goto L52
            return r0
        L52:
            s0.q r7 = (s0.q) r7
            if (r7 == 0) goto L59
            r7.a()
        L59:
            o3.z r7 = o3.z.f13166a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: r.C1372f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

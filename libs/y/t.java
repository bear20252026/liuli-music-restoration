package y;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class t extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f16905n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ D f16906o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(C1739d c1739d, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f16906o = c1739d;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new t((C1739d) this.f16906o, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((t) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0036, code lost:
    
        if (r6 == r0) goto L14;
     */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            t3.a r0 = t3.a.f14864n
            int r1 = r5.f16905n
            o3.z r2 = o3.z.f13166a
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            e3.d.a0(r6)
            goto L3d
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L17:
            e3.d.a0(r6)
            r5.f16905n = r3
            float r6 = y.I.f16829a
            y.D r6 = r5.f16906o
            int r1 = r6.j()
            int r1 = r1 + r3
            int r4 = r6.l()
            if (r1 >= r4) goto L39
            int r1 = r6.j()
            int r1 = r1 + r3
            y.d r6 = (y.C1739d) r6
            java.lang.Object r6 = y.D.g(r6, r1, r5)
            if (r6 != r0) goto L39
            goto L3a
        L39:
            r6 = r2
        L3a:
            if (r6 != r0) goto L3d
            return r0
        L3d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: y.t.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

package y;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class s extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f16903n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ D f16904o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(C1739d c1739d, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f16904o = c1739d;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new s((C1739d) this.f16904o, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((s) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0032, code lost:
    
        if (r5 == r0) goto L14;
     */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            t3.a r0 = t3.a.f14864n
            int r1 = r4.f16903n
            o3.z r2 = o3.z.f13166a
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            e3.d.a0(r5)
            goto L39
        Lf:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L17:
            e3.d.a0(r5)
            r4.f16903n = r3
            float r5 = y.I.f16829a
            y.D r5 = r4.f16904o
            int r1 = r5.j()
            int r1 = r1 - r3
            if (r1 < 0) goto L35
            int r1 = r5.j()
            int r1 = r1 - r3
            y.d r5 = (y.C1739d) r5
            java.lang.Object r5 = y.D.g(r5, r1, r4)
            if (r5 != r0) goto L35
            goto L36
        L35:
            r5 = r2
        L36:
            if (r5 != r0) goto L39
            return r0
        L39:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: y.s.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

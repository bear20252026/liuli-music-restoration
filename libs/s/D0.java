package s;

import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class D0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public long f14235n;

    /* renamed from: o, reason: collision with root package name */
    public int f14236o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ long f14237p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ F0 f14238q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D0(F0 f02, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14238q = f02;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        D0 d02 = new D0(this.f14238q, interfaceC1488d);
        d02.f14237p = ((T0.o) obj).f7213a;
        return d02;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        long j5 = ((T0.o) obj).f7213a;
        D0 d02 = new D0(this.f14238q, (InterfaceC1488d) obj2);
        d02.f14237p = j5;
        return d02.invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0074 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0075  */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            t3.a r6 = t3.a.f14864n
            int r0 = r11.f14236o
            r1 = 3
            r2 = 2
            r3 = 1
            s.F0 r4 = r11.f14238q
            if (r0 == 0) goto L33
            if (r0 == r3) goto L2c
            if (r0 == r2) goto L23
            if (r0 != r1) goto L1b
            long r0 = r11.f14235n
            long r2 = r11.f14237p
            e3.d.a0(r12)
            r9 = r0
            r0 = r12
            goto L76
        L1b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L23:
            long r2 = r11.f14235n
            long r7 = r11.f14237p
            e3.d.a0(r12)
            r0 = r12
            goto L5b
        L2c:
            long r7 = r11.f14237p
            e3.d.a0(r12)
            r0 = r12
            goto L45
        L33:
            e3.d.a0(r12)
            long r7 = r11.f14237p
            B2.C r0 = r4.f14259f
            r11.f14237p = r7
            r11.f14236o = r3
            java.lang.Object r0 = r0.F(r7, r11)
            if (r0 != r6) goto L45
            return r6
        L45:
            T0.o r0 = (T0.o) r0
            long r9 = r0.f7213a
            long r9 = T0.o.d(r7, r9)
            r11.f14237p = r7
            r11.f14235n = r9
            r11.f14236o = r2
            java.lang.Object r0 = r4.b(r9, r11)
            if (r0 != r6) goto L5a
            return r6
        L5a:
            r2 = r9
        L5b:
            T0.o r0 = (T0.o) r0
            long r9 = r0.f7213a
            B2.C r0 = r4.f14259f
            long r2 = T0.o.d(r2, r9)
            r11.f14237p = r7
            r11.f14235n = r9
            r11.f14236o = r1
            r1 = r2
            r3 = r9
            r5 = r11
            java.lang.Object r0 = r0.E(r1, r3, r5)
            if (r0 != r6) goto L75
            return r6
        L75:
            r2 = r7
        L76:
            T0.o r0 = (T0.o) r0
            long r0 = r0.f7213a
            long r0 = T0.o.d(r9, r0)
            long r0 = T0.o.d(r2, r0)
            T0.o r2 = new T0.o
            r2.<init>(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: s.D0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

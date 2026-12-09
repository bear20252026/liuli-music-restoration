package s0;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class x extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f14671n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f14672o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ z f14673p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(long j5, z zVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14672o = j5;
        this.f14673p = zVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new x(this.f14672o, this.f14673p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((x) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x003d  */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            t3.a r0 = t3.a.f14864n
            int r1 = r10.f14671n
            r2 = 1
            long r4 = r10.f14672o
            r6 = 2
            r7 = 1
            if (r1 == 0) goto L20
            if (r1 == r7) goto L1c
            if (r1 != r6) goto L14
            e3.d.a0(r11)
            goto L37
        L14:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L1c:
            e3.d.a0(r11)
            goto L2e
        L20:
            e3.d.a0(r11)
            long r8 = r4 - r2
            r10.f14671n = r7
            java.lang.Object r11 = N3.AbstractC0419y.g(r8, r10)
            if (r11 != r0) goto L2e
            return r0
        L2e:
            r10.f14671n = r6
            java.lang.Object r11 = N3.AbstractC0419y.g(r2, r10)
            if (r11 != r0) goto L37
            return r0
        L37:
            s0.z r11 = r10.f14673p
            N3.f r11 = r11.f14679p
            if (r11 == 0) goto L49
            s0.j r0 = new s0.j
            r0.<init>(r4)
            o3.l r0 = e3.d.J(r0)
            r11.resumeWith(r0)
        L49:
            o3.z r11 = o3.z.f13166a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.x.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

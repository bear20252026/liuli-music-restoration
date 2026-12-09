package s;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: s.q0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1446q0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f14530n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1459x0 f14531o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ long f14532p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1446q0(C1459x0 c1459x0, long j5, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14531o = c1459x0;
        this.f14532p = j5;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C1446q0(this.f14531o, this.f14532p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1446q0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0051, code lost:
    
        if (r9 == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        r9 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0065, code lost:
    
        if (r9 != r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0067, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0063, code lost:
    
        if (r9 == r0) goto L24;
     */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            t3.a r0 = t3.a.f14864n
            int r1 = r8.f14530n
            o3.z r2 = o3.z.f13166a
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            e3.d.a0(r9)
            goto L68
        Lf:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L17:
            e3.d.a0(r9)
            s.x0 r9 = r8.f14531o
            s.F0 r9 = r9.f14569P
            r8.f14530n = r3
            s.c0 r1 = r9.f14257d
            s.c0 r4 = s.EnumC1418c0.f14419o
            r5 = 0
            long r6 = r8.f14532p
            if (r1 != r4) goto L2e
            long r3 = T0.o.a(r5, r5, r3, r6)
            goto L33
        L2e:
            r1 = 2
            long r3 = T0.o.a(r5, r5, r1, r6)
        L33:
            s.D0 r1 = new s.D0
            r5 = 0
            r1.<init>(r9, r5)
            q.u0 r5 = r9.f14255b
            if (r5 == 0) goto L56
            s.y0 r6 = r9.f14254a
            boolean r6 = r6.c()
            if (r6 != 0) goto L4d
            s.y0 r9 = r9.f14254a
            boolean r9 = r9.a()
            if (r9 == 0) goto L56
        L4d:
            java.lang.Object r9 = r5.f(r3, r1, r8)
            if (r9 != r0) goto L54
            goto L65
        L54:
            r9 = r2
            goto L65
        L56:
            s.D0 r9 = new s.D0
            s.F0 r1 = r1.f14238q
            r9.<init>(r1, r8)
            r9.f14237p = r3
            java.lang.Object r9 = r9.invokeSuspend(r2)
            if (r9 != r0) goto L54
        L65:
            if (r9 != r0) goto L68
            return r0
        L68:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: s.C1446q0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

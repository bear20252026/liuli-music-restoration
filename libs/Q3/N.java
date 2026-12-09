package Q3;

import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class N extends AbstractC1548i implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public int f6793n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ InterfaceC0445f f6794o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ int f6795p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ P f6796q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(P p4, InterfaceC1488d interfaceC1488d) {
        super(3, interfaceC1488d);
        this.f6796q = p4;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        int intValue = ((Number) obj2).intValue();
        N n5 = new N(this.f6796q, (InterfaceC1488d) obj3);
        n5.f6794o = (InterfaceC0445f) obj;
        n5.f6795p = intValue;
        return n5.invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0086 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0078 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005f  */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            t3.a r0 = t3.a.f14864n
            int r1 = r10.f6793n
            r2 = 5
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            Q3.P r7 = r10.f6796q
            if (r1 == 0) goto L36
            if (r1 == r6) goto L32
            if (r1 == r5) goto L2c
            if (r1 == r4) goto L26
            if (r1 == r3) goto L20
            if (r1 != r2) goto L18
            goto L32
        L18:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L20:
            Q3.f r1 = r10.f6794o
            e3.d.a0(r11)
            goto L79
        L26:
            Q3.f r1 = r10.f6794o
            e3.d.a0(r11)
            goto L6c
        L2c:
            Q3.f r1 = r10.f6794o
            e3.d.a0(r11)
            goto L57
        L32:
            e3.d.a0(r11)
            goto L87
        L36:
            e3.d.a0(r11)
            Q3.f r1 = r10.f6794o
            int r11 = r10.f6795p
            if (r11 <= 0) goto L4a
            Q3.H r11 = Q3.H.f6780n
            r10.f6793n = r6
            java.lang.Object r11 = r1.g(r11, r10)
            if (r11 != r0) goto L87
            return r0
        L4a:
            long r8 = r7.f6798a
            r10.f6794o = r1
            r10.f6793n = r5
            java.lang.Object r11 = N3.AbstractC0419y.g(r8, r10)
            if (r11 != r0) goto L57
            return r0
        L57:
            long r5 = r7.f6799b
            r8 = 0
            int r11 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r11 <= 0) goto L79
            Q3.H r11 = Q3.H.f6781o
            r10.f6794o = r1
            r10.f6793n = r4
            java.lang.Object r11 = r1.g(r11, r10)
            if (r11 != r0) goto L6c
            return r0
        L6c:
            long r4 = r7.f6799b
            r10.f6794o = r1
            r10.f6793n = r3
            java.lang.Object r11 = N3.AbstractC0419y.g(r4, r10)
            if (r11 != r0) goto L79
            return r0
        L79:
            Q3.H r11 = Q3.H.f6782p
            r3 = 0
            r10.f6794o = r3
            r10.f6793n = r2
            java.lang.Object r11 = r1.g(r11, r10)
            if (r11 != r0) goto L87
            return r0
        L87:
            o3.z r11 = o3.z.f13166a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: Q3.N.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

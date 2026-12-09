package s;

import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: s.O, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1410O extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public C3.w f14327n;

    /* renamed from: o, reason: collision with root package name */
    public int f14328o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f14329p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C3.w f14330q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ AbstractC1412Q f14331r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1410O(C3.w wVar, AbstractC1412Q abstractC1412Q, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14330q = wVar;
        this.f14331r = abstractC1412Q;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C1410O c1410o = new C1410O(this.f14330q, this.f14331r, interfaceC1488d);
        c1410o.f14329p = obj;
        return c1410o;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1410O) create((B3.c) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0041 -> B:6:0x0053). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x004d -> B:5:0x0050). Please report as a decompilation issue!!! */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            t3.a r0 = t3.a.f14864n
            int r1 = r6.f14328o
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            C3.w r1 = r6.f14327n
            java.lang.Object r3 = r6.f14329p
            B3.c r3 = (B3.c) r3
            e3.d.a0(r7)
            goto L50
        L13:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1b:
            e3.d.a0(r7)
            java.lang.Object r7 = r6.f14329p
            B3.c r7 = (B3.c) r7
            r3 = r7
        L23:
            C3.w r1 = r6.f14330q
            java.lang.Object r7 = r1.f1301n
            boolean r4 = r7 instanceof s.C1454v
            if (r4 != 0) goto L56
            boolean r4 = r7 instanceof s.C1448s
            if (r4 != 0) goto L56
            boolean r4 = r7 instanceof s.C1450t
            r5 = 0
            if (r4 == 0) goto L37
            s.t r7 = (s.C1450t) r7
            goto L38
        L37:
            r7 = r5
        L38:
            if (r7 == 0) goto L3d
            r3.invoke(r7)
        L3d:
            s.Q r7 = r6.f14331r
            P3.k r7 = r7.f14348G
            if (r7 == 0) goto L53
            r6.f14329p = r3
            r6.f14327n = r1
            r6.f14328o = r2
            java.lang.Object r7 = r7.a(r6)
            if (r7 != r0) goto L50
            return r0
        L50:
            r5 = r7
            s.w r5 = (s.AbstractC1456w) r5
        L53:
            r1.f1301n = r5
            goto L23
        L56:
            o3.z r7 = o3.z.f13166a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: s.C1410O.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

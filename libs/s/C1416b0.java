package s;

import s3.InterfaceC1488d;
import s3.InterfaceC1493i;
import u3.AbstractC1547h;

/* renamed from: s.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1416b0 extends AbstractC1547h implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public int f14402o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f14403p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1493i f14404q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ B3.e f14405r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1416b0(InterfaceC1493i interfaceC1493i, B3.e eVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14404q = interfaceC1493i;
        this.f14405r = eVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C1416b0 c1416b0 = new C1416b0(this.f14404q, this.f14405r, interfaceC1488d);
        c1416b0.f14403p = obj;
        return c1416b0;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1416b0) create((s0.z) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0059 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006f  */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, s0.z] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0057 -> B:8:0x0028). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x006c -> B:8:0x0028). Please report as a decompilation issue!!! */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            t3.a r0 = t3.a.f14864n
            int r1 = r8.f14402o
            s3.i r2 = r8.f14404q
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L34
            if (r1 == r5) goto L2c
            if (r1 == r4) goto L21
            if (r1 != r3) goto L19
            java.lang.Object r1 = r8.f14403p
            s0.z r1 = (s0.z) r1
            e3.d.a0(r9)
            goto L28
        L19:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L21:
            java.lang.Object r1 = r8.f14403p
            s0.z r1 = (s0.z) r1
            e3.d.a0(r9)     // Catch: java.util.concurrent.CancellationException -> L2a
        L28:
            r9 = r1
            goto L3b
        L2a:
            r9 = move-exception
            goto L5e
        L2c:
            java.lang.Object r1 = r8.f14403p
            s0.z r1 = (s0.z) r1
            e3.d.a0(r9)     // Catch: java.util.concurrent.CancellationException -> L2a
            goto L4f
        L34:
            e3.d.a0(r9)
            java.lang.Object r9 = r8.f14403p
            s0.z r9 = (s0.z) r9
        L3b:
            boolean r1 = N3.AbstractC0419y.q(r2)
            if (r1 == 0) goto L70
            B3.e r1 = r8.f14405r     // Catch: java.util.concurrent.CancellationException -> L5a
            r8.f14403p = r9     // Catch: java.util.concurrent.CancellationException -> L5a
            r8.f14402o = r5     // Catch: java.util.concurrent.CancellationException -> L5a
            java.lang.Object r1 = r1.invoke(r9, r8)     // Catch: java.util.concurrent.CancellationException -> L5a
            if (r1 != r0) goto L4e
            return r0
        L4e:
            r1 = r9
        L4f:
            r8.f14403p = r1     // Catch: java.util.concurrent.CancellationException -> L2a
            r8.f14402o = r4     // Catch: java.util.concurrent.CancellationException -> L2a
            java.lang.Object r9 = e4.AbstractC0691c.m(r1, r8)     // Catch: java.util.concurrent.CancellationException -> L2a
            if (r9 != r0) goto L28
            return r0
        L5a:
            r1 = move-exception
            r7 = r1
            r1 = r9
            r9 = r7
        L5e:
            boolean r6 = N3.AbstractC0419y.q(r2)
            if (r6 == 0) goto L6f
            r8.f14403p = r1
            r8.f14402o = r3
            java.lang.Object r9 = e4.AbstractC0691c.m(r1, r8)
            if (r9 != r0) goto L28
            return r0
        L6f:
            throw r9
        L70:
            o3.z r9 = o3.z.f13166a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: s.C1416b0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

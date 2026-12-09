package z0;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: z0.n0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1833n0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public P3.v f17586n;

    /* renamed from: o, reason: collision with root package name */
    public P3.c f17587o;

    /* renamed from: p, reason: collision with root package name */
    public int f17588p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ P3.k f17589q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1833n0(P3.g gVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f17589q = gVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C1833n0((P3.g) this.f17589q, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1833n0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0032 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003b A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:6:0x000e, B:7:0x0033, B:9:0x003b, B:10:0x0049, B:17:0x0060, B:19:0x0026, B:23:0x0063, B:26:0x0067, B:27:0x0068, B:34:0x0021, B:12:0x004a, B:14:0x0056), top: B:2:0x0006, inners: #2 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0030 -> B:7:0x0033). Please report as a decompilation issue!!! */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            t3.a r0 = t3.a.f14864n
            int r1 = r7.f17588p
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 != r3) goto L14
            P3.c r1 = r7.f17587o
            P3.v r4 = r7.f17586n
            e3.d.a0(r8)     // Catch: java.lang.Throwable -> L12
            goto L33
        L12:
            r8 = move-exception
            goto L6f
        L14:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1c:
            e3.d.a0(r8)
            P3.k r4 = r7.f17589q
            P3.c r8 = r4.iterator()     // Catch: java.lang.Throwable -> L12
            r1 = r8
        L26:
            r7.f17586n = r4     // Catch: java.lang.Throwable -> L12
            r7.f17587o = r1     // Catch: java.lang.Throwable -> L12
            r7.f17588p = r3     // Catch: java.lang.Throwable -> L12
            java.lang.Object r8 = r1.b(r7)     // Catch: java.lang.Throwable -> L12
            if (r8 != r0) goto L33
            return r0
        L33:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L12
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L12
            if (r8 == 0) goto L69
            java.lang.Object r8 = r1.c()     // Catch: java.lang.Throwable -> L12
            o3.z r8 = (o3.z) r8     // Catch: java.lang.Throwable -> L12
            java.util.concurrent.atomic.AtomicBoolean r8 = z0.AbstractC1835o0.f17593b     // Catch: java.lang.Throwable -> L12
            r5 = 0
            r8.set(r5)     // Catch: java.lang.Throwable -> L12
            java.lang.Object r8 = X.n.f7749b     // Catch: java.lang.Throwable -> L12
            monitor-enter(r8)     // Catch: java.lang.Throwable -> L12
            java.util.concurrent.atomic.AtomicReference r6 = X.n.f7756i     // Catch: java.lang.Throwable -> L5e
            java.lang.Object r6 = r6.get()     // Catch: java.lang.Throwable -> L5e
            X.b r6 = (X.C0467b) r6     // Catch: java.lang.Throwable -> L5e
            m.A r6 = r6.f7712h     // Catch: java.lang.Throwable -> L5e
            if (r6 == 0) goto L60
            boolean r6 = r6.h()     // Catch: java.lang.Throwable -> L5e
            if (r6 != r3) goto L60
            r5 = r3
            goto L60
        L5e:
            r0 = move-exception
            goto L67
        L60:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L12
            if (r5 == 0) goto L26
            X.n.a()     // Catch: java.lang.Throwable -> L12
            goto L26
        L67:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L12
            throw r0     // Catch: java.lang.Throwable -> L12
        L69:
            r4.c(r2)
            o3.z r8 = o3.z.f13166a
            return r8
        L6f:
            throw r8     // Catch: java.lang.Throwable -> L70
        L70:
            r0 = move-exception
            boolean r1 = r8 instanceof java.util.concurrent.CancellationException
            if (r1 == 0) goto L78
            r2 = r8
            java.util.concurrent.CancellationException r2 = (java.util.concurrent.CancellationException) r2
        L78:
            if (r2 != 0) goto L84
            java.util.concurrent.CancellationException r2 = new java.util.concurrent.CancellationException
            java.lang.String r1 = "Channel was consumed, consumer had failed"
            r2.<init>(r1)
            r2.initCause(r8)
        L84:
            r4.c(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.C1833n0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

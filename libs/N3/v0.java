package N3;

import s3.InterfaceC1488d;
import s3.InterfaceC1493i;

/* loaded from: classes.dex */
public final class v0 extends S3.q {

    /* renamed from: r, reason: collision with root package name */
    public final ThreadLocal f6104r;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public v0(s3.InterfaceC1488d r3, s3.InterfaceC1493i r4) {
        /*
            r2 = this;
            N3.w0 r0 = N3.w0.f6105n
            s3.g r1 = r4.i(r0)
            if (r1 != 0) goto Ld
            s3.i r0 = r4.g(r0)
            goto Le
        Ld:
            r0 = r4
        Le:
            r2.<init>(r3, r0)
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            r2.f6104r = r0
            s3.i r3 = r3.getContext()
            s3.e r0 = s3.C1489e.f14695n
            s3.g r3 = r3.i(r0)
            boolean r3 = r3 instanceof N3.AbstractC0413s
            if (r3 != 0) goto L31
            r3 = 0
            java.lang.Object r3 = S3.a.n(r4, r3)
            S3.a.i(r4, r3)
            r2.m0(r4, r3)
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: N3.v0.<init>(s3.d, s3.i):void");
    }

    public final boolean l0() {
        boolean z4 = this.threadLocalIsSet && this.f6104r.get() == null;
        this.f6104r.remove();
        return !z4;
    }

    public final void m0(InterfaceC1493i interfaceC1493i, Object obj) {
        this.threadLocalIsSet = true;
        this.f6104r.set(new o3.j(interfaceC1493i, obj));
    }

    @Override // S3.q, N3.f0
    public final void t(Object obj) {
        if (this.threadLocalIsSet) {
            o3.j jVar = (o3.j) this.f6104r.get();
            if (jVar != null) {
                S3.a.i((InterfaceC1493i) jVar.f13145n, jVar.f13146o);
            }
            this.f6104r.remove();
        }
        Object u4 = AbstractC0419y.u(obj);
        InterfaceC1488d interfaceC1488d = this.f7174q;
        InterfaceC1493i context = interfaceC1488d.getContext();
        Object n5 = S3.a.n(context, null);
        v0 A4 = n5 != S3.a.f7135d ? AbstractC0419y.A(interfaceC1488d, context, n5) : null;
        try {
            this.f7174q.resumeWith(u4);
        } finally {
            if (A4 == null || A4.l0()) {
                S3.a.i(context, n5);
            }
        }
    }
}

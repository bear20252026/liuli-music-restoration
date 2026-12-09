package X;

/* renamed from: X.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0467b extends C0468c {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0467b(int r6, X.l r7) {
        /*
            r5 = this;
            java.lang.Object r0 = X.n.f7749b
            monitor-enter(r0)
            java.util.List r1 = X.n.f7755h     // Catch: java.lang.Throwable -> L24
            java.lang.String r2 = "<this>"
            C3.l.f(r1, r2)     // Catch: java.lang.Throwable -> L24
            int r2 = r1.size()     // Catch: java.lang.Throwable -> L24
            r3 = 1
            r4 = 0
            if (r2 != r3) goto L18
            r2 = 0
            java.lang.Object r2 = r1.get(r2)     // Catch: java.lang.Throwable -> L24
            goto L19
        L18:
            r2 = r4
        L19:
            B3.c r2 = (B3.c) r2     // Catch: java.lang.Throwable -> L24
            if (r2 != 0) goto L26
            G.J r2 = new G.J     // Catch: java.lang.Throwable -> L24
            r3 = 3
            r2.<init>(r3, r1)     // Catch: java.lang.Throwable -> L24
            goto L26
        L24:
            r6 = move-exception
            goto L2b
        L26:
            monitor-exit(r0)
            r5.<init>(r6, r7, r4, r2)
            return
        L2b:
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0467b.<init>(int, X.l):void");
    }

    @Override // X.C0468c
    public final C0468c B(B3.c cVar, B3.c cVar2) {
        return (C0468c) ((AbstractC0472g) n.f(new C2.H(3, new C0466a(cVar, cVar2, 0))));
    }

    @Override // X.C0468c, X.AbstractC0472g
    public final void c() {
        synchronized (n.f7749b) {
            int i5 = this.f7727d;
            if (i5 >= 0) {
                n.u(i5);
                this.f7727d = -1;
            }
        }
    }

    @Override // X.C0468c, X.AbstractC0472g
    public final void k() {
        t.g();
        throw null;
    }

    @Override // X.C0468c, X.AbstractC0472g
    public final void l() {
        t.g();
        throw null;
    }

    @Override // X.C0468c, X.AbstractC0472g
    public final void m() {
        n.a();
    }

    @Override // X.C0468c, X.AbstractC0472g
    public final AbstractC0472g t(B3.c cVar) {
        return (AbstractC0472g) n.f(new C2.H(3, new C2.H(2, cVar)));
    }

    @Override // X.C0468c
    public final t v() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot".toString());
    }
}

package Q3;

/* renamed from: Q3.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0446g implements InterfaceC0444e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f6825n;

    /* renamed from: o, reason: collision with root package name */
    public final Object f6826o;

    public C0446g(B3.e eVar) {
        this.f6825n = 1;
        this.f6826o = eVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003a  */
    @Override // Q3.InterfaceC0444e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(Q3.InterfaceC0445f r7, s3.InterfaceC1488d r8) {
        /*
            r6 = this;
            int r0 = r6.f6825n
            switch(r0) {
                case 0: goto L69;
                default: goto L5;
            }
        L5:
            boolean r0 = r8 instanceof Q3.C0440a
            if (r0 == 0) goto L18
            r0 = r8
            Q3.a r0 = (Q3.C0440a) r0
            int r1 = r0.f6815q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L18
            int r1 = r1 - r2
            r0.f6815q = r1
            goto L1d
        L18:
            Q3.a r0 = new Q3.a
            r0.<init>(r6, r8)
        L1d:
            java.lang.Object r8 = r0.f6813o
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f6815q
            o3.z r3 = o3.z.f13166a
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 != r4) goto L32
            R3.y r7 = r0.f6812n
            e3.d.a0(r8)     // Catch: java.lang.Throwable -> L30
            goto L5a
        L30:
            r8 = move-exception
            goto L65
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            e3.d.a0(r8)
            R3.y r8 = new R3.y
            s3.i r2 = r0.getContext()
            r8.<init>(r7, r2)
            r0.f6812n = r8     // Catch: java.lang.Throwable -> L63
            r0.f6815q = r4     // Catch: java.lang.Throwable -> L63
            java.lang.Object r7 = r6.f6826o     // Catch: java.lang.Throwable -> L63
            B3.e r7 = (B3.e) r7     // Catch: java.lang.Throwable -> L63
            java.lang.Object r7 = r7.invoke(r8, r0)     // Catch: java.lang.Throwable -> L63
            if (r7 != r1) goto L55
            goto L56
        L55:
            r7 = r3
        L56:
            if (r7 != r1) goto L59
            goto L5e
        L59:
            r7 = r8
        L5a:
            r7.releaseIntercepted()
            r1 = r3
        L5e:
            return r1
        L5f:
            r5 = r8
            r8 = r7
            r7 = r5
            goto L65
        L63:
            r7 = move-exception
            goto L5f
        L65:
            r7.releaseIntercepted()
            throw r8
        L69:
            java.lang.Object r0 = r6.f6826o
            java.lang.Object r7 = r7.g(r0, r8)
            t3.a r8 = t3.a.f14864n
            if (r7 != r8) goto L74
            goto L76
        L74:
            o3.z r7 = o3.z.f13166a
        L76:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: Q3.C0446g.a(Q3.f, s3.d):java.lang.Object");
    }

    public C0446g() {
        this.f6825n = 0;
        this.f6826o = H.f6780n;
    }
}

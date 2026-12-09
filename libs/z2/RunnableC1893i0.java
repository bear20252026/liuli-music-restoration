package z2;

/* renamed from: z2.i0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1893i0 implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f18071n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f18072o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f18073p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f18074q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f18075r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f18076s;

    public /* synthetic */ RunnableC1893i0(int i5, Object obj, Object obj2, Object obj3, Object obj4, boolean z4) {
        this.f18071n = i5;
        this.f18073p = obj;
        this.f18074q = obj2;
        this.f18075r = obj3;
        this.f18076s = obj4;
        this.f18072o = z4;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0067 A[ORIG_RETURN, RETURN] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r13 = this;
            int r0 = r13.f18071n
            switch(r0) {
                case 0: goto L6e;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r13.f18075r
            r2 = r0
            A2.k0 r2 = (A2.k0) r2
            java.lang.Object r0 = r13.f18076s
            z2.h r0 = (z2.C1890h) r0
            boolean r5 = r13.f18072o
            java.lang.Object r1 = r13.f18073p
            z2.N0 r1 = (z2.N0) r1
            java.util.Set r3 = r1.f17873f
            java.lang.Object r4 = r13.f18074q
            r8 = r4
            z2.n r8 = (z2.InterfaceC1902n) r8
            r3.remove(r8)
            r9 = 0
            r10 = 1
            java.lang.ref.WeakReference r1 = r1.f17870c     // Catch: java.lang.Throwable -> L5a
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> L5a
            r11 = r1
            z2.O0 r11 = (z2.O0) r11     // Catch: java.lang.Throwable -> L5a
            if (r11 != 0) goto L2f
        L2b:
            r8.q(r9)     // Catch: android.os.RemoteException -> L67
            goto L67
        L2f:
            z2.s0 r12 = new z2.s0     // Catch: java.lang.Throwable -> L5a
            int r3 = r0.f18060a     // Catch: java.lang.Throwable -> L5a
            int r4 = r0.f18061b     // Catch: java.lang.Throwable -> L5a
            z2.e1 r6 = new z2.e1     // Catch: java.lang.Throwable -> L5a
            r6.<init>(r8)     // Catch: java.lang.Throwable -> L5a
            android.os.Bundle r7 = r0.f18064e     // Catch: java.lang.Throwable -> L5a
            r1 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L5a
            r0 = r11
            com.liuli.music.player.PlaybackService r0 = (com.liuli.music.player.PlaybackService) r0     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            z2.u0 r0 = r0.f9043u     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            if (r0 != 0) goto L48
            goto L2b
        L48:
            r11.a(r0)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            z2.B0 r0 = r0.f18260a     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57
            z2.i1 r0 = r0.f17747g     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57
            r0.n1(r8, r12)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57
            r10 = r9
            goto L64
        L54:
            r0 = move-exception
            r10 = r9
            goto L68
        L57:
            r0 = move-exception
            r10 = r9
            goto L5d
        L5a:
            r0 = move-exception
            goto L68
        L5c:
            r0 = move-exception
        L5d:
            java.lang.String r1 = "MSessionService"
            java.lang.String r2 = "Failed to add a session to session service"
            x1.c.y(r1, r2, r0)     // Catch: java.lang.Throwable -> L5a
        L64:
            if (r10 == 0) goto L67
            goto L2b
        L67:
            return
        L68:
            if (r10 == 0) goto L6d
            r8.q(r9)     // Catch: android.os.RemoteException -> L6d
        L6d:
            throw r0
        L6e:
            java.lang.Object r0 = r13.f18073p
            z2.n0 r0 = (z2.C1903n0) r0
            I1.A r1 = r0.f18129c
            c4.u r2 = r0.f18128b
            java.lang.Object r3 = r13.f18075r
            c3.K r3 = (c3.AbstractC0582K) r3
            java.lang.Object r4 = r13.f18076s
            D1.D r4 = (D1.D) r4
            java.lang.Object r5 = r13.f18074q
            z2.u0 r5 = (z2.C1916u0) r5
            I1.A r1 = r2.n(r5, r3, r1, r4)
            z2.j0 r2 = new z2.j0
            boolean r3 = r13.f18072o
            r2.<init>(r0, r5, r1, r3)
            F1.S r0 = r0.f18131e
            r0.execute(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z2.RunnableC1893i0.run():void");
    }
}

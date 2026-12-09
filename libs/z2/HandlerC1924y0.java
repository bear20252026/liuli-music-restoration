package z2;

import android.os.Handler;
import android.os.Looper;

/* renamed from: z2.y0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class HandlerC1924y0 extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public boolean f18289a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f18290b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B0 f18291c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC1924y0(B0 b02, Looper looper) {
        super(looper);
        this.f18291c = b02;
        this.f18289a = true;
        this.f18290b = true;
    }

    public final void a(boolean z4, boolean z5) {
        boolean z6 = false;
        this.f18289a = this.f18289a && z4;
        if (this.f18290b && z5) {
            z6 = true;
        }
        this.f18290b = z6;
        if (hasMessages(1)) {
            return;
        }
        sendEmptyMessage(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078 A[SYNTHETIC] */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleMessage(android.os.Message r20) {
        /*
            r19 = this;
            r1 = r19
            r0 = r20
            int r2 = r0.what
            r3 = 1
            if (r2 != r3) goto Lc9
            z2.B0 r2 = r1.f18291c
            z2.n1 r0 = r2.f17758r
            z2.r1 r4 = r2.f17759s
            u1.g0 r4 = r4.a1()
            z2.r1 r5 = r2.f17759s
            z2.y1 r5 = r5.V0()
            z2.n1 r6 = r2.f17758r
            int r6 = r6.f18183k
            z2.n1 r0 = r0.n(r4, r5, r6)
            r2.f17758r = r0
            boolean r11 = r1.f18289a
            boolean r12 = r1.f18290b
            z2.i1 r13 = r2.f17747g
            z2.n1 r14 = r13.p1(r0)
            D2.a r15 = r13.f18080e
            c3.K r10 = r15.t()
            r16 = 0
            r9 = r16
        L37:
            int r0 = r10.size()
            if (r9 >= r0) goto Lc4
            java.lang.Object r0 = r10.get(r9)
            r8 = r0
            z2.s0 r8 = (z2.C1912s0) r8
            y0.T r0 = r15.x(r8)     // Catch: android.os.RemoteException -> L50 android.os.DeadObjectException -> L58
            if (r0 == 0) goto L5f
            int r0 = r0.b()     // Catch: android.os.RemoteException -> L50 android.os.DeadObjectException -> L58
            r5 = r0
            goto L7b
        L50:
            r0 = move-exception
            r20 = r8
            r17 = r9
            r18 = r10
            goto L9f
        L58:
            r20 = r8
            r17 = r9
            r18 = r10
            goto Lb7
        L5f:
            D2.a r0 = r13.f18080e     // Catch: android.os.RemoteException -> L50 android.os.DeadObjectException -> L58
            boolean r0 = r0.A(r8)     // Catch: android.os.RemoteException -> L50 android.os.DeadObjectException -> L58
            if (r0 != 0) goto L75
            z2.L0 r0 = r2.f17748h     // Catch: android.os.RemoteException -> L50 android.os.DeadObjectException -> L58
            D2.a r0 = r0.f17851f     // Catch: android.os.RemoteException -> L50 android.os.DeadObjectException -> L58
            boolean r0 = r0.A(r8)     // Catch: android.os.RemoteException -> L50 android.os.DeadObjectException -> L58
            if (r0 == 0) goto L72
            goto L75
        L72:
            r0 = r16
            goto L76
        L75:
            r0 = r3
        L76:
            if (r0 != 0) goto L79
            goto Lc4
        L79:
            r5 = r16
        L7b:
            u1.T r0 = r15.s(r8)     // Catch: android.os.RemoteException -> L50 android.os.DeadObjectException -> L58
            z2.r1 r4 = r2.f17759s     // Catch: android.os.RemoteException -> L50 android.os.DeadObjectException -> L58
            u1.T r4 = r4.z()     // Catch: android.os.RemoteException -> L50 android.os.DeadObjectException -> L58
            u1.T r7 = z2.k1.h(r0, r4)     // Catch: android.os.RemoteException -> L50 android.os.DeadObjectException -> L58
            z2.r0 r4 = r8.f18233d     // Catch: android.os.RemoteException -> L50 android.os.DeadObjectException -> L58
            x1.c.j(r4)     // Catch: android.os.RemoteException -> L50 android.os.DeadObjectException -> L58
            int r0 = r8.f18232c     // Catch: android.os.RemoteException -> L50 android.os.DeadObjectException -> L58
            r6 = r14
            r20 = r8
            r8 = r11
            r17 = r9
            r9 = r12
            r18 = r10
            r10 = r0
            r4.e(r5, r6, r7, r8, r9, r10)     // Catch: android.os.RemoteException -> L9e android.os.DeadObjectException -> Lb7
            goto Lbe
        L9e:
            r0 = move-exception
        L9f:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Exception in "
            r4.<init>(r5)
            java.lang.String r5 = r20.toString()
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "MediaSessionImpl"
            x1.c.y(r5, r4, r0)
            goto Lbe
        Lb7:
            D2.a r0 = r13.f18080e
            r4 = r20
            r0.K(r4)
        Lbe:
            int r9 = r17 + 1
            r10 = r18
            goto L37
        Lc4:
            r1.f18289a = r3
            r1.f18290b = r3
            return
        Lc9:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Invalid message what="
            r3.<init>(r4)
            int r0 = r0.what
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: z2.HandlerC1924y0.handleMessage(android.os.Message):void");
    }
}

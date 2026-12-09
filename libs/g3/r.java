package g3;

import android.animation.ValueAnimator;
import android.view.View;
import h1.C0781E;

/* loaded from: classes.dex */
public final class r implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f9777n;

    /* renamed from: o, reason: collision with root package name */
    public Object f9778o;

    /* renamed from: p, reason: collision with root package name */
    public final Object f9779p;

    public /* synthetic */ r(int i5, Object obj, Object obj2, boolean z4) {
        this.f9777n = i5;
        this.f9779p = obj;
        this.f9778o = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b9  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r8 = this;
            int r0 = r8.f9777n
            switch(r0) {
                case 0: goto L93;
                case 1: goto L50;
                case 2: goto L44;
                case 3: goto L14;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r8.f9778o
            android.view.View r0 = (android.view.View) r0
            h1.C0777A.g(r0)
            java.lang.Object r0 = r8.f9779p
            android.animation.ValueAnimator r0 = (android.animation.ValueAnimator) r0
            r0.start()
            return
        L14:
            r0 = 0
        L15:
            java.lang.Object r1 = r8.f9778o     // Catch: java.lang.Throwable -> L1d
            java.lang.Runnable r1 = (java.lang.Runnable) r1     // Catch: java.lang.Throwable -> L1d
            r1.run()     // Catch: java.lang.Throwable -> L1d
            goto L23
        L1d:
            r1 = move-exception
            s3.j r2 = s3.C1494j.f14697n
            N3.AbstractC0419y.n(r1, r2)
        L23:
            java.lang.Object r1 = r8.f9779p
            S3.g r1 = (S3.g) r1
            java.lang.Runnable r2 = r1.W()
            if (r2 != 0) goto L2e
            goto L43
        L2e:
            r8.f9778o = r2
            int r0 = r0 + 1
            r2 = 16
            if (r0 < r2) goto L15
            N3.s r2 = r1.f7151q
            boolean r2 = r2.U(r1)
            if (r2 == 0) goto L15
            N3.s r0 = r1.f7151q
            r0.S(r1, r8)
        L43:
            return
        L44:
            java.lang.Object r0 = r8.f9778o
            N3.f r0 = (N3.InterfaceC0401f) r0
            java.lang.Object r1 = r8.f9779p
            O3.e r1 = (O3.e) r1
            r0.e(r1)
            return
        L50:
            java.lang.Object r0 = r8.f9779p
            A2.p r0 = (A2.AbstractC0027p) r0
            java.util.ArrayList r1 = r0.f268a
            boolean r2 = r1.isEmpty()
            java.lang.Object r3 = r8.f9778o
            A2.d0 r3 = (A2.d0) r3
            if (r2 != 0) goto L83
            A2.f r2 = r3.a()
            if (r2 == 0) goto L80
            java.util.Iterator r4 = r1.iterator()
        L6a:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L80
            java.lang.Object r5 = r4.next()
            android.os.Bundle r5 = (android.os.Bundle) r5
            java.lang.String r6 = "extra_session_binder"
            android.os.IBinder r7 = r2.asBinder()
            r5.putBinder(r6, r7)
            goto L6a
        L80:
            r1.clear()
        L83:
            A2.r r0 = r0.f269b
            r0.getClass()
            java.lang.Object r1 = r3.f210o
            android.media.session.MediaSession$Token r1 = (android.media.session.MediaSession.Token) r1
            r1.getClass()
            r0.setSessionToken(r1)
            return
        L93:
            java.lang.Object r0 = r8.f9778o
            java.util.concurrent.Future r0 = (java.util.concurrent.Future) r0
            boolean r1 = r0 instanceof h3.AbstractC0807a
            java.lang.Object r2 = r8.f9779p
            g3.q r2 = (g3.q) r2
            if (r1 == 0) goto Lbd
            r1 = r0
            h3.a r1 = (h3.AbstractC0807a) r1
            g3.n r1 = (g3.n) r1
            r1.getClass()
            boolean r3 = r1 instanceof g3.h
            if (r3 == 0) goto Lb6
            java.lang.Object r1 = r1.f9772n
            boolean r3 = r1 instanceof g3.C0755c
            if (r3 == 0) goto Lb6
            g3.c r1 = (g3.C0755c) r1
            java.lang.Throwable r1 = r1.f9747a
            goto Lb7
        Lb6:
            r1 = 0
        Lb7:
            if (r1 == 0) goto Lbd
            r2.g(r1)
            goto Ld2
        Lbd:
            java.lang.Object r0 = e4.AbstractC0691c.u(r0)     // Catch: java.lang.Throwable -> Lc5 java.util.concurrent.ExecutionException -> Lca
            r2.h(r0)
            goto Ld2
        Lc5:
            r0 = move-exception
            r2.g(r0)
            goto Ld2
        Lca:
            r0 = move-exception
            java.lang.Throwable r0 = r0.getCause()
            r2.g(r0)
        Ld2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.r.run():void");
    }

    public String toString() {
        switch (this.f9777n) {
            case 0:
                B2.C c5 = new B2.C(r.class.getSimpleName(), 12);
                E.v vVar = new E.v(27, false);
                ((E.v) c5.f452q).f1835p = vVar;
                c5.f452q = vVar;
                vVar.f1834o = (q) this.f9779p;
                return c5.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ r(Object obj, int i5, Object obj2) {
        this.f9777n = i5;
        this.f9778o = obj;
        this.f9779p = obj2;
    }

    public r(View view, C0781E c0781e, E.v vVar, ValueAnimator valueAnimator) {
        this.f9777n = 4;
        this.f9778o = view;
        this.f9779p = valueAnimator;
    }
}

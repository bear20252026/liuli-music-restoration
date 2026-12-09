package z0;

import android.view.ViewGroup;

/* loaded from: classes.dex */
public abstract class m1 {

    /* renamed from: a, reason: collision with root package name */
    public static final ViewGroup.LayoutParams f17583a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final z0.k1 a(z0.AbstractC1806a r6, N.AbstractC0375s r7, V.a r8) {
        /*
            java.util.concurrent.atomic.AtomicBoolean r0 = z0.AbstractC1835o0.f17592a
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r1, r2)
            r3 = 0
            if (r0 == 0) goto L3f
            r0 = 6
            P3.g r0 = q0.c.a(r2, r0, r3)
            o3.o r2 = z0.V.f17454z
            java.lang.Object r2 = r2.getValue()
            s3.i r2 = (s3.InterfaceC1493i) r2
            S3.c r2 = N3.AbstractC0419y.a(r2)
            z0.n0 r4 = new z0.n0
            r4.<init>(r0, r3)
            r5 = 3
            N3.AbstractC0419y.s(r2, r3, r3, r4, r5)
            r.d r2 = new r.d
            r4 = 13
            r2.<init>(r4, r0)
            java.lang.Object r0 = X.n.f7749b
            monitor-enter(r0)
            java.util.List r4 = X.n.f7755h     // Catch: java.lang.Throwable -> L3c
            java.util.ArrayList r2 = p3.AbstractC1306n.y0(r4, r2)     // Catch: java.lang.Throwable -> L3c
            X.n.f7755h = r2     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r0)
            X.n.a()
            goto L3f
        L3c:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        L3f:
            int r0 = r6.getChildCount()
            if (r0 <= 0) goto L52
            android.view.View r0 = r6.getChildAt(r1)
            boolean r1 = r0 instanceof z0.C1842s
            if (r1 == 0) goto L50
            z0.s r0 = (z0.C1842s) r0
            goto L56
        L50:
            r0 = r3
            goto L56
        L52:
            r6.removeAllViews()
            goto L50
        L56:
            if (r0 != 0) goto L6e
            z0.s r0 = new z0.s
            android.content.Context r1 = r6.getContext()
            s3.i r2 = r7.h()
            r0.<init>(r1, r2)
            android.view.View r1 = r0.getView()
            android.view.ViewGroup$LayoutParams r2 = z0.m1.f17583a
            r6.addView(r1, r2)
        L6e:
            y0.q0 r6 = new y0.q0
            y0.D r1 = r0.getRoot()
            r6.<init>(r1)
            N.v r1 = new N.v
            r1.<init>(r7, r6)
            android.view.View r6 = r0.getView()
            r2 = 2131034207(0x7f05005f, float:1.7678925E38)
            java.lang.Object r6 = r6.getTag(r2)
            boolean r4 = r6 instanceof z0.k1
            if (r4 == 0) goto L8e
            r3 = r6
            z0.k1 r3 = (z0.k1) r3
        L8e:
            if (r3 != 0) goto L9c
            z0.k1 r3 = new z0.k1
            r3.<init>(r0, r1)
            android.view.View r6 = r0.getView()
            r6.setTag(r2, r3)
        L9c:
            r3.d(r8)
            s3.i r6 = r0.getCoroutineContext()
            s3.i r8 = r7.h()
            boolean r6 = C3.l.a(r6, r8)
            if (r6 != 0) goto Lb4
            s3.i r6 = r7.h()
            r0.setCoroutineContext(r6)
        Lb4:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.m1.a(z0.a, N.s, V.a):z0.k1");
    }
}

package W0;

import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import p.AbstractC1254i;

/* loaded from: classes.dex */
public final class r extends d.m {

    /* renamed from: q, reason: collision with root package name */
    public B3.a f7597q;

    /* renamed from: r, reason: collision with root package name */
    public q f7598r;

    /* renamed from: s, reason: collision with root package name */
    public final View f7599s;

    /* renamed from: t, reason: collision with root package name */
    public final p f7600t;

    /* renamed from: u, reason: collision with root package name */
    public final int f7601u;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public r(B3.a r5, W0.q r6, android.view.View r7, T0.k r8, T0.b r9, java.util.UUID r10) {
        /*
            r4 = this;
            android.view.ContextThemeWrapper r0 = new android.view.ContextThemeWrapper
            android.content.Context r1 = r7.getContext()
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 31
            if (r2 >= r3) goto Lf
            r6.getClass()
        Lf:
            r2 = 2131427328(0x7f0b0000, float:1.847627E38)
            r0.<init>(r1, r2)
            r4.<init>(r0)
            r4.f7597q = r5
            r4.f7598r = r6
            r4.f7599s = r7
            r5 = 8
            float r5 = (float) r5
            android.view.Window r6 = r4.getWindow()
            if (r6 == 0) goto Lb1
            android.view.WindowManager$LayoutParams r0 = r6.getAttributes()
            int r0 = r0.softInputMode
            r0 = r0 & 240(0xf0, float:3.36E-43)
            r4.f7601u = r0
            r0 = 1
            r6.requestFeature(r0)
            r1 = 17170445(0x106000d, float:2.461195E-38)
            r6.setBackgroundDrawableResource(r1)
            W0.q r1 = r4.f7598r
            r1.getClass()
            e3.d.V(r6, r0)
            W0.p r0 = new W0.p
            android.content.Context r1 = r4.getContext()
            r0.<init>(r1, r6)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Dialog:"
            r1.<init>(r2)
            r1.append(r10)
            java.lang.String r10 = r1.toString()
            r1 = 2131034157(0x7f05002d, float:1.7678824E38)
            r0.setTag(r1, r10)
            r10 = 0
            r0.setClipChildren(r10)
            float r5 = r9.B(r5)
            r0.setElevation(r5)
            K.Z r5 = new K.Z
            r9 = 1
            r5.<init>(r9)
            r0.setOutlineProvider(r5)
            r4.f7600t = r0
            android.view.View r5 = r6.getDecorView()
            boolean r6 = r5 instanceof android.view.ViewGroup
            if (r6 == 0) goto L80
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            goto L81
        L80:
            r5 = 0
        L81:
            if (r5 == 0) goto L86
            g(r5)
        L86:
            r4.setContentView(r0)
            androidx.lifecycle.t r5 = androidx.lifecycle.J.h(r7)
            androidx.lifecycle.J.o(r0, r5)
            androidx.lifecycle.V r5 = androidx.lifecycle.J.i(r7)
            androidx.lifecycle.J.p(r0, r5)
            F2.f r5 = E3.a.P(r7)
            E3.a.i0(r0, r5)
            B3.a r5 = r4.f7597q
            W0.q r6 = r4.f7598r
            r4.h(r5, r6, r8)
            d.C r5 = r4.f9120p
            W0.a r6 = new W0.a
            r7 = 1
            r6.<init>(r4, r7)
            q0.c.l(r5, r4, r6)
            return
        Lb1:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Dialog has no window"
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: W0.r.<init>(B3.a, W0.q, android.view.View, T0.k, T0.b, java.util.UUID):void");
    }

    public static final void g(ViewGroup viewGroup) {
        viewGroup.setClipChildren(false);
        if (viewGroup instanceof p) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = viewGroup.getChildAt(i5);
            ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            if (viewGroup2 != null) {
                g(viewGroup2);
            }
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }

    public final void h(B3.a aVar, q qVar, T0.k kVar) {
        Window window;
        Window window2;
        this.f7597q = aVar;
        this.f7598r = qVar;
        qVar.getClass();
        boolean b5 = k.b(this.f7599s);
        int i5 = 1;
        int c5 = AbstractC1254i.c(1);
        if (c5 != 0) {
            if (c5 == 1) {
                b5 = true;
            } else {
                if (c5 != 2) {
                    throw new RuntimeException();
                }
                b5 = false;
            }
        }
        Window window3 = getWindow();
        C3.l.c(window3);
        window3.setFlags(b5 ? 8192 : -8193, 8192);
        int ordinal = kVar.ordinal();
        if (ordinal == 0) {
            i5 = 0;
        } else if (ordinal != 1) {
            throw new RuntimeException();
        }
        p pVar = this.f7600t;
        pVar.setLayoutDirection(i5);
        boolean z4 = qVar.f7596c;
        if (z4 && !pVar.f7592x && (window2 = getWindow()) != null) {
            window2.setLayout(-2, -2);
        }
        pVar.f7592x = z4;
        if (Build.VERSION.SDK_INT >= 31 || (window = getWindow()) == null) {
            return;
        }
        window.setSoftInputMode(this.f7601u);
    }

    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        if (onTouchEvent && this.f7598r.f7595b) {
            this.f7597q.a();
        }
        return onTouchEvent;
    }
}

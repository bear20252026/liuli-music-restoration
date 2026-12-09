package K;

import N.C0346d;
import N.C0357i0;
import N.C0372q;
import N.C0374r0;
import N3.InterfaceC0417w;
import android.content.Context;
import android.os.Build;
import p.C1242c;
import z0.AbstractC1806a;

/* loaded from: classes.dex */
public final class Y extends AbstractC1806a {

    /* renamed from: A, reason: collision with root package name */
    public Object f3842A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f3843B;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f3844v;

    /* renamed from: w, reason: collision with root package name */
    public final B3.a f3845w;

    /* renamed from: x, reason: collision with root package name */
    public final C1242c f3846x;

    /* renamed from: y, reason: collision with root package name */
    public final InterfaceC0417w f3847y;

    /* renamed from: z, reason: collision with root package name */
    public final C0357i0 f3848z;

    public Y(Context context, boolean z4, B3.a aVar, C1242c c1242c, S3.c cVar) {
        super(context);
        this.f3844v = z4;
        this.f3845w = aVar;
        this.f3846x = c1242c;
        this.f3847y = cVar;
        this.f3848z = C0346d.Q(C.f3466a, N.V.f5595s);
    }

    @Override // z0.AbstractC1806a
    public final void a(int i5, C0372q c0372q) {
        int i6;
        c0372q.Z(576708319);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.i(this) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i6 & 3) == 2 && c0372q.D()) {
            c0372q.S();
        } else {
            ((B3.e) this.f3848z.getValue()).invoke(c0372q, 0);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C.S(i5, 3, this);
        }
    }

    @Override // z0.AbstractC1806a
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f3843B;
    }

    @Override // z0.AbstractC1806a, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        int i5;
        super.onAttachedToWindow();
        if (!this.f3844v || (i5 = Build.VERSION.SDK_INT) < 33) {
            return;
        }
        if (this.f3842A == null) {
            B3.a aVar = this.f3845w;
            this.f3842A = i5 >= 34 ? E.h.k(X.a(aVar, this.f3846x, this.f3847y)) : S.a(aVar);
        }
        S.b(this, this.f3842A);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (Build.VERSION.SDK_INT >= 33) {
            S.c(this, this.f3842A);
        }
        this.f3842A = null;
    }
}

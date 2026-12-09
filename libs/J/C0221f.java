package J;

import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0341a0;
import N.U0;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import f1.AbstractC0703a;
import g0.C0743u;
import q.X;
import q.Y;

/* renamed from: J.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0221f implements X {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f3281a;

    /* renamed from: b, reason: collision with root package name */
    public final float f3282b;

    /* renamed from: c, reason: collision with root package name */
    public final U0 f3283c;

    public C0221f(boolean z4, float f5, InterfaceC0341a0 interfaceC0341a0) {
        this.f3281a = z4;
        this.f3282b = f5;
        this.f3283c = interfaceC0341a0;
    }

    @Override // q.X
    public final Y a(u.l lVar, C0372q c0372q) {
        long b5;
        c0372q.X(988743187);
        y yVar = (y) c0372q.l(A.f3241a);
        U0 u02 = this.f3283c;
        if (((C0743u) u02.getValue()).f9689a != 16) {
            c0372q.X(-303571590);
            c0372q.q(false);
            b5 = ((C0743u) u02.getValue()).f9689a;
        } else {
            c0372q.X(-303521246);
            b5 = yVar.b(c0372q);
            c0372q.q(false);
        }
        InterfaceC0341a0 U4 = C0346d.U(new C0743u(b5), c0372q);
        InterfaceC0341a0 U5 = C0346d.U(yVar.a(c0372q), c0372q);
        c0372q.X(331259447);
        ViewGroup b6 = B.b((View) c0372q.l(AndroidCompositionLocals_androidKt.f8494f));
        boolean g5 = c0372q.g(lVar) | c0372q.g(this) | c0372q.g(b6);
        Object N4 = c0372q.N();
        Object obj = C0364m.f5651a;
        if (g5 || N4 == obj) {
            N4 = new C0216a(this.f3281a, this.f3282b, U4, U5, b6);
            c0372q.h0(N4);
        }
        C0216a c0216a = (C0216a) N4;
        c0372q.q(false);
        boolean g6 = c0372q.g(lVar) | c0372q.i(c0216a);
        Object N5 = c0372q.N();
        if (g6 || N5 == obj) {
            N5 = new C0222g(lVar, c0216a, null);
            c0372q.h0(N5);
        }
        C0346d.f(c0216a, lVar, (B3.e) N5, c0372q);
        c0372q.q(false);
        return c0216a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0221f)) {
            return false;
        }
        C0221f c0221f = (C0221f) obj;
        return this.f3281a == c0221f.f3281a && T0.e.a(this.f3282b, c0221f.f3282b) && C3.l.a(this.f3283c, c0221f.f3283c);
    }

    public final int hashCode() {
        return this.f3283c.hashCode() + AbstractC0703a.a(this.f3282b, Boolean.hashCode(this.f3281a) * 31, 31);
    }
}

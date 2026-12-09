package E;

import B2.C0054s;
import B2.b0;
import C.C0076h;
import H0.G;
import H0.I;
import N3.AbstractC0419y;
import N3.EnumC0418x;
import N3.m0;
import Q3.AbstractC0448i;
import android.graphics.Rect;
import android.view.View;
import f0.C0700d;
import java.lang.ref.WeakReference;
import y0.AbstractC1753f;
import z0.AbstractC1819g0;
import z0.C1823i0;
import z0.K0;

/* renamed from: E.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0146f implements N0.t {

    /* renamed from: a, reason: collision with root package name */
    public x f1815a;

    /* renamed from: b, reason: collision with root package name */
    public m0 f1816b;

    /* renamed from: c, reason: collision with root package name */
    public B f1817c;

    /* renamed from: d, reason: collision with root package name */
    public Q3.F f1818d;

    @Override // N0.t
    public final void a() {
        j(null);
    }

    @Override // N0.t
    public final void b() {
        K0 k02;
        x xVar = this.f1815a;
        if (xVar == null || (k02 = (K0) AbstractC1753f.i(xVar, AbstractC1819g0.f17543n)) == null) {
            return;
        }
        ((C1823i0) k02).b();
    }

    @Override // N0.t
    public final void c(N0.y yVar, N0.s sVar, G g5, b0 b0Var, C0700d c0700d, C0700d c0700d2) {
        B b5 = this.f1817c;
        if (b5 != null) {
            y yVar2 = b5.f1782m;
            synchronized (yVar2.f1845c) {
                try {
                    yVar2.f1852j = yVar;
                    yVar2.f1854l = sVar;
                    yVar2.f1853k = g5;
                    yVar2.f1855m = c0700d;
                    yVar2.f1856n = c0700d2;
                    if (!yVar2.f1847e) {
                        if (yVar2.f1846d) {
                        }
                    }
                    yVar2.a();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // N0.t
    public final void d(N0.y yVar, N0.y yVar2) {
        B b5 = this.f1817c;
        if (b5 != null) {
            boolean z4 = (I.a(b5.f1777h.f5907b, yVar2.f5907b) && C3.l.a(b5.f1777h.f5908c, yVar2.f5908c)) ? false : true;
            b5.f1777h = yVar2;
            int size = b5.f1779j.size();
            for (int i5 = 0; i5 < size; i5++) {
                D d5 = (D) ((WeakReference) b5.f1779j.get(i5)).get();
                if (d5 != null) {
                    d5.f1790g = yVar2;
                }
            }
            y yVar3 = b5.f1782m;
            synchronized (yVar3.f1845c) {
                yVar3.f1852j = null;
                yVar3.f1854l = null;
                yVar3.f1853k = null;
                yVar3.f1855m = null;
                yVar3.f1856n = null;
            }
            if (C3.l.a(yVar, yVar2)) {
                if (z4) {
                    v vVar = b5.f1771b;
                    int e5 = I.e(yVar2.f5907b);
                    int d6 = I.d(yVar2.f5907b);
                    I i6 = b5.f1777h.f5908c;
                    int e6 = i6 != null ? I.e(i6.f2848a) : -1;
                    I i7 = b5.f1777h.f5908c;
                    vVar.t().updateSelection((View) vVar.f1834o, e5, d6, e6, i7 != null ? I.d(i7.f2848a) : -1);
                    return;
                }
                return;
            }
            if (yVar != null && (!C3.l.a(yVar.f5906a.f2873a, yVar2.f5906a.f2873a) || (I.a(yVar.f5907b, yVar2.f5907b) && !C3.l.a(yVar.f5908c, yVar2.f5908c)))) {
                v vVar2 = b5.f1771b;
                vVar2.t().restartInput((View) vVar2.f1834o);
                return;
            }
            int size2 = b5.f1779j.size();
            for (int i8 = 0; i8 < size2; i8++) {
                D d7 = (D) ((WeakReference) b5.f1779j.get(i8)).get();
                if (d7 != null) {
                    N0.y yVar4 = b5.f1777h;
                    v vVar3 = b5.f1771b;
                    if (d7.f1794k) {
                        d7.f1790g = yVar4;
                        if (d7.f1792i) {
                            vVar3.t().updateExtractedText((View) vVar3.f1834o, d7.f1791h, J2.a.C(yVar4));
                        }
                        I i9 = yVar4.f5908c;
                        int e7 = i9 != null ? I.e(i9.f2848a) : -1;
                        I i10 = yVar4.f5908c;
                        int d8 = i10 != null ? I.d(i10.f2848a) : -1;
                        long j5 = yVar4.f5907b;
                        vVar3.t().updateSelection((View) vVar3.f1834o, I.e(j5), I.d(j5), e7, d8);
                    }
                }
            }
        }
    }

    @Override // N0.t
    public final void e(N0.y yVar, N0.m mVar, C0076h c0076h, B3.c cVar) {
        j(new C0054s(yVar, this, mVar, c0076h, cVar, 2));
    }

    @Override // N0.t
    public final void f() {
        K0 k02;
        x xVar = this.f1815a;
        if (xVar == null || (k02 = (K0) AbstractC1753f.i(xVar, AbstractC1819g0.f17543n)) == null) {
            return;
        }
        ((C1823i0) k02).a();
    }

    @Override // N0.t
    public final void g() {
        m0 m0Var = this.f1816b;
        if (m0Var != null) {
            m0Var.c(null);
        }
        this.f1816b = null;
        Q3.y i5 = i();
        if (i5 != null) {
            ((Q3.F) i5).d();
        }
    }

    @Override // N0.t
    public final void h(C0700d c0700d) {
        Rect rect;
        B b5 = this.f1817c;
        if (b5 != null) {
            b5.f1781l = new Rect(E3.a.g0(c0700d.f9517a), E3.a.g0(c0700d.f9518b), E3.a.g0(c0700d.f9519c), E3.a.g0(c0700d.f9520d));
            if (!b5.f1779j.isEmpty() || (rect = b5.f1781l) == null) {
                return;
            }
            b5.f1770a.requestRectangleOnScreen(new Rect(rect));
        }
    }

    public final Q3.y i() {
        Q3.F f5 = this.f1818d;
        if (f5 != null) {
            return f5;
        }
        if (!D.e.f1318a) {
            return null;
        }
        Q3.F a5 = AbstractC0448i.a(1, 0, P3.a.f6450p, 2);
        this.f1818d = a5;
        return a5;
    }

    public final void j(C0054s c0054s) {
        x xVar = this.f1815a;
        if (xVar == null) {
            return;
        }
        this.f1816b = xVar.f7945z ? AbstractC0419y.s(xVar.D0(), null, EnumC0418x.f6109q, new w(xVar, new C0145e(c0054s, this, xVar, null), null), 1) : null;
    }

    public final void k(x xVar) {
        if (this.f1815a == xVar) {
            this.f1815a = null;
            return;
        }
        throw new IllegalStateException(("Expected textInputModifierNode to be " + xVar + " but was " + this.f1815a).toString());
    }
}

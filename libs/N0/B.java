package N0;

import B2.b0;
import C.C0076h;
import F1.I;
import H0.G;
import android.graphics.Rect;
import android.view.Choreographer;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import f0.C0700d;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import p3.AbstractC1291E;

/* loaded from: classes.dex */
public final class B implements t {

    /* renamed from: a, reason: collision with root package name */
    public final View f5821a;

    /* renamed from: b, reason: collision with root package name */
    public final B2.C f5822b;

    /* renamed from: c, reason: collision with root package name */
    public final Executor f5823c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f5824d;

    /* renamed from: e, reason: collision with root package name */
    public B3.c f5825e;

    /* renamed from: f, reason: collision with root package name */
    public B3.c f5826f;

    /* renamed from: g, reason: collision with root package name */
    public y f5827g;

    /* renamed from: h, reason: collision with root package name */
    public m f5828h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f5829i;

    /* renamed from: j, reason: collision with root package name */
    public final o3.g f5830j;

    /* renamed from: k, reason: collision with root package name */
    public Rect f5831k;

    /* renamed from: l, reason: collision with root package name */
    public final C0394e f5832l;

    /* renamed from: m, reason: collision with root package name */
    public final P.d f5833m;

    /* renamed from: n, reason: collision with root package name */
    public I f5834n;

    public B(View view, s0.u uVar) {
        B2.C c5 = new B2.C(view);
        C c6 = new C(0, Choreographer.getInstance());
        this.f5821a = view;
        this.f5822b = c5;
        this.f5823c = c6;
        this.f5825e = C0393d.f5846r;
        this.f5826f = C0393d.f5847s;
        this.f5827g = new y("", H0.I.f2846b, 4);
        this.f5828h = m.f5880g;
        this.f5829i = new ArrayList();
        this.f5830j = AbstractC1291E.t(o3.h.f13143o, new A.b(20, this));
        this.f5832l = new C0394e(uVar, c5);
        this.f5833m = new P.d(new A[16]);
    }

    @Override // N0.t
    public final void a() {
        i(A.f5816n);
    }

    @Override // N0.t
    public final void b() {
        i(A.f5818p);
    }

    @Override // N0.t
    public final void c(y yVar, s sVar, G g5, b0 b0Var, C0700d c0700d, C0700d c0700d2) {
        C0394e c0394e = this.f5832l;
        synchronized (c0394e.f5853c) {
            try {
                c0394e.f5860j = yVar;
                c0394e.f5862l = sVar;
                c0394e.f5861k = g5;
                c0394e.f5863m = b0Var;
                c0394e.f5864n = c0700d;
                c0394e.f5865o = c0700d2;
                if (!c0394e.f5855e) {
                    if (c0394e.f5854d) {
                    }
                }
                c0394e.a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // N0.t
    public final void d(y yVar, y yVar2) {
        boolean z4 = (H0.I.a(this.f5827g.f5907b, yVar2.f5907b) && C3.l.a(this.f5827g.f5908c, yVar2.f5908c)) ? false : true;
        this.f5827g = yVar2;
        int size = this.f5829i.size();
        for (int i5 = 0; i5 < size; i5++) {
            u uVar = (u) ((WeakReference) this.f5829i.get(i5)).get();
            if (uVar != null) {
                uVar.f5895d = yVar2;
            }
        }
        C0394e c0394e = this.f5832l;
        synchronized (c0394e.f5853c) {
            c0394e.f5860j = null;
            c0394e.f5862l = null;
            c0394e.f5861k = null;
            c0394e.f5863m = C0393d.f5844p;
            c0394e.f5864n = null;
            c0394e.f5865o = null;
        }
        if (C3.l.a(yVar, yVar2)) {
            if (z4) {
                B2.C c5 = this.f5822b;
                int e5 = H0.I.e(yVar2.f5907b);
                int d5 = H0.I.d(yVar2.f5907b);
                H0.I i6 = this.f5827g.f5908c;
                int e6 = i6 != null ? H0.I.e(i6.f2848a) : -1;
                H0.I i7 = this.f5827g.f5908c;
                ((InputMethodManager) ((o3.g) c5.f451p).getValue()).updateSelection((View) c5.f450o, e5, d5, e6, i7 != null ? H0.I.d(i7.f2848a) : -1);
                return;
            }
            return;
        }
        if (yVar != null && (!C3.l.a(yVar.f5906a.f2873a, yVar2.f5906a.f2873a) || (H0.I.a(yVar.f5907b, yVar2.f5907b) && !C3.l.a(yVar.f5908c, yVar2.f5908c)))) {
            B2.C c6 = this.f5822b;
            ((InputMethodManager) ((o3.g) c6.f451p).getValue()).restartInput((View) c6.f450o);
            return;
        }
        int size2 = this.f5829i.size();
        for (int i8 = 0; i8 < size2; i8++) {
            u uVar2 = (u) ((WeakReference) this.f5829i.get(i8)).get();
            if (uVar2 != null) {
                y yVar3 = this.f5827g;
                B2.C c7 = this.f5822b;
                if (uVar2.f5899h) {
                    uVar2.f5895d = yVar3;
                    if (uVar2.f5897f) {
                        ((InputMethodManager) ((o3.g) c7.f451p).getValue()).updateExtractedText((View) c7.f450o, uVar2.f5896e, m4.d.R(yVar3));
                    }
                    H0.I i9 = yVar3.f5908c;
                    int e7 = i9 != null ? H0.I.e(i9.f2848a) : -1;
                    H0.I i10 = yVar3.f5908c;
                    int d6 = i10 != null ? H0.I.d(i10.f2848a) : -1;
                    long j5 = yVar3.f5907b;
                    ((InputMethodManager) ((o3.g) c7.f451p).getValue()).updateSelection((View) c7.f450o, H0.I.e(j5), H0.I.d(j5), e7, d6);
                }
            }
        }
    }

    @Override // N0.t
    public final void e(y yVar, m mVar, C0076h c0076h, B3.c cVar) {
        this.f5824d = true;
        this.f5827g = yVar;
        this.f5828h = mVar;
        this.f5825e = c0076h;
        this.f5826f = cVar;
        i(A.f5816n);
    }

    @Override // N0.t
    public final void f() {
        i(A.f5819q);
    }

    @Override // N0.t
    public final void g() {
        this.f5824d = false;
        this.f5825e = C0393d.f5848t;
        this.f5826f = C0393d.f5849u;
        this.f5831k = null;
        i(A.f5817o);
    }

    @Override // N0.t
    public final void h(C0700d c0700d) {
        Rect rect;
        this.f5831k = new Rect(E3.a.g0(c0700d.f9517a), E3.a.g0(c0700d.f9518b), E3.a.g0(c0700d.f9519c), E3.a.g0(c0700d.f9520d));
        if (!this.f5829i.isEmpty() || (rect = this.f5831k) == null) {
            return;
        }
        this.f5821a.requestRectangleOnScreen(new Rect(rect));
    }

    public final void i(A a5) {
        this.f5833m.b(a5);
        if (this.f5834n == null) {
            I i5 = new I(5, this);
            this.f5823c.execute(i5);
            this.f5834n = i5;
        }
    }
}

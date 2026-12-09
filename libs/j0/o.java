package j0;

import B2.C;
import K.Z;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.view.View;
import e4.AbstractC0691c;
import g0.C0726c;
import g0.C0741s;
import g0.r;
import i0.AbstractC0810c;
import i0.C0809b;

/* loaded from: classes.dex */
public final class o extends View {

    /* renamed from: x, reason: collision with root package name */
    public static final Z f10331x = new Z(3);

    /* renamed from: n, reason: collision with root package name */
    public final View f10332n;

    /* renamed from: o, reason: collision with root package name */
    public final C0741s f10333o;

    /* renamed from: p, reason: collision with root package name */
    public final C0809b f10334p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f10335q;

    /* renamed from: r, reason: collision with root package name */
    public Outline f10336r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f10337s;

    /* renamed from: t, reason: collision with root package name */
    public T0.b f10338t;

    /* renamed from: u, reason: collision with root package name */
    public T0.k f10339u;

    /* renamed from: v, reason: collision with root package name */
    public B3.c f10340v;

    /* renamed from: w, reason: collision with root package name */
    public C0839b f10341w;

    public o(View view, C0741s c0741s, C0809b c0809b) {
        super(view.getContext());
        this.f10332n = view;
        this.f10333o = c0741s;
        this.f10334p = c0809b;
        setOutlineProvider(f10331x);
        this.f10337s = true;
        this.f10338t = AbstractC0810c.f9977a;
        this.f10339u = T0.k.f7205n;
        InterfaceC0841d.f10247a.getClass();
        this.f10340v = C0838a.f10221q;
        setWillNotDraw(false);
        setClipBounds(null);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        C0741s c0741s = this.f10333o;
        C0726c c0726c = c0741s.f9680a;
        Canvas canvas2 = c0726c.f9656a;
        c0726c.f9656a = canvas;
        T0.b bVar = this.f10338t;
        T0.k kVar = this.f10339u;
        long i5 = AbstractC0691c.i(getWidth(), getHeight());
        C0839b c0839b = this.f10341w;
        B3.c cVar = this.f10340v;
        C0809b c0809b = this.f10334p;
        T0.b M4 = c0809b.H().M();
        T0.k O4 = c0809b.H().O();
        r I = c0809b.H().I();
        long P4 = c0809b.H().P();
        C0839b c0839b2 = (C0839b) c0809b.H().f451p;
        C H = c0809b.H();
        H.X(bVar);
        H.Z(kVar);
        H.W(c0726c);
        H.b0(i5);
        H.f451p = c0839b;
        c0726c.n();
        try {
            cVar.invoke(c0809b);
            c0726c.m();
            C H2 = c0809b.H();
            H2.X(M4);
            H2.Z(O4);
            H2.W(I);
            H2.b0(P4);
            H2.f451p = c0839b2;
            c0741s.f9680a.f9656a = canvas2;
            this.f10335q = false;
        } catch (Throwable th) {
            c0726c.m();
            C H4 = c0809b.H();
            H4.X(M4);
            H4.Z(O4);
            H4.W(I);
            H4.b0(P4);
            H4.f451p = c0839b2;
            throw th;
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    public final boolean getCanUseCompositingLayer$ui_graphics_release() {
        return this.f10337s;
    }

    public final C0741s getCanvasHolder() {
        return this.f10333o;
    }

    public final View getOwnerView() {
        return this.f10332n;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.f10337s;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.f10335q) {
            return;
        }
        this.f10335q = true;
        super.invalidate();
    }

    @Override // android.view.View
    public final void onLayout(boolean z4, int i5, int i6, int i7, int i8) {
    }

    public final void setCanUseCompositingLayer$ui_graphics_release(boolean z4) {
        if (this.f10337s != z4) {
            this.f10337s = z4;
            invalidate();
        }
    }

    public final void setInvalidated(boolean z4) {
        this.f10335q = z4;
    }
}

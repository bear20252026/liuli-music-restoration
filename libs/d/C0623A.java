package d;

import p3.C1303k;

/* renamed from: d.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0623A implements InterfaceC0630c {

    /* renamed from: n, reason: collision with root package name */
    public final t f9054n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0625C f9055o;

    public C0623A(C0625C c0625c, t tVar) {
        C3.l.f(tVar, "onBackPressedCallback");
        this.f9055o = c0625c;
        this.f9054n = tVar;
    }

    @Override // d.InterfaceC0630c
    public final void cancel() {
        C0625C c0625c = this.f9055o;
        C1303k c1303k = c0625c.f9058b;
        t tVar = this.f9054n;
        c1303k.remove(tVar);
        if (C3.l.a(c0625c.f9059c, tVar)) {
            tVar.a();
            c0625c.f9059c = null;
        }
        tVar.getClass();
        tVar.f9127b.remove(this);
        B3.a aVar = tVar.f9128c;
        if (aVar != null) {
            aVar.a();
        }
        tVar.f9128c = null;
    }
}

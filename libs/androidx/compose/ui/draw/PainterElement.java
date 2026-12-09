package androidx.compose.ui.draw;

import C3.l;
import Z.c;
import Z.n;
import d0.i;
import f0.C0702f;
import f1.AbstractC0703a;
import g0.C0735l;
import l0.AbstractC0944b;
import w0.InterfaceC1642l;
import y0.AbstractC1753f;
import y0.Q;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class PainterElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0944b f8431b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f8432c;

    /* renamed from: d, reason: collision with root package name */
    public final c f8433d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC1642l f8434e;

    /* renamed from: f, reason: collision with root package name */
    public final float f8435f;

    /* renamed from: g, reason: collision with root package name */
    public final C0735l f8436g;

    public PainterElement(AbstractC0944b abstractC0944b, boolean z4, c cVar, InterfaceC1642l interfaceC1642l, float f5, C0735l c0735l) {
        this.f8431b = abstractC0944b;
        this.f8432c = z4;
        this.f8433d = cVar;
        this.f8434e = interfaceC1642l;
        this.f8435f = f5;
        this.f8436g = c0735l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PainterElement)) {
            return false;
        }
        PainterElement painterElement = (PainterElement) obj;
        return l.a(this.f8431b, painterElement.f8431b) && this.f8432c == painterElement.f8432c && l.a(this.f8433d, painterElement.f8433d) && l.a(this.f8434e, painterElement.f8434e) && Float.compare(this.f8435f, painterElement.f8435f) == 0 && l.a(this.f8436g, painterElement.f8436g);
    }

    public final int hashCode() {
        int a5 = AbstractC0703a.a(this.f8435f, (this.f8434e.hashCode() + ((this.f8433d.hashCode() + AbstractC0703a.d(this.f8431b.hashCode() * 31, 31, this.f8432c)) * 31)) * 31, 31);
        C0735l c0735l = this.f8436g;
        return a5 + (c0735l == null ? 0 : c0735l.hashCode());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [d0.i, Z.n] */
    @Override // y0.Q
    public final n j() {
        ?? nVar = new n();
        nVar.f9157A = this.f8431b;
        nVar.f9158B = this.f8432c;
        nVar.f9159C = this.f8433d;
        nVar.f9160D = this.f8434e;
        nVar.f9161E = this.f8435f;
        nVar.f9162F = this.f8436g;
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        i iVar = (i) nVar;
        boolean z4 = iVar.f9158B;
        AbstractC0944b abstractC0944b = this.f8431b;
        boolean z5 = this.f8432c;
        boolean z6 = z4 != z5 || (z5 && !C0702f.a(iVar.f9157A.h(), abstractC0944b.h()));
        iVar.f9157A = abstractC0944b;
        iVar.f9158B = z5;
        iVar.f9159C = this.f8433d;
        iVar.f9160D = this.f8434e;
        iVar.f9161E = this.f8435f;
        iVar.f9162F = this.f8436g;
        if (z6) {
            AbstractC1753f.n(iVar);
        }
        AbstractC1753f.m(iVar);
    }

    public final String toString() {
        return "PainterElement(painter=" + this.f8431b + ", sizeToIntrinsics=" + this.f8432c + ", alignment=" + this.f8433d + ", contentScale=" + this.f8434e + ", alpha=" + this.f8435f + ", colorFilter=" + this.f8436g + ')';
    }
}

package coil.compose;

import C3.l;
import L2.y;
import Z.c;
import Z.n;
import f0.C0702f;
import f1.AbstractC0703a;
import g0.C0735l;
import l0.AbstractC0944b;
import w0.InterfaceC1642l;
import y0.AbstractC1753f;
import y0.Q;

/* loaded from: classes.dex */
public final class ContentPainterElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0944b f8999b;

    /* renamed from: c, reason: collision with root package name */
    public final c f9000c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC1642l f9001d;

    /* renamed from: e, reason: collision with root package name */
    public final float f9002e;

    /* renamed from: f, reason: collision with root package name */
    public final C0735l f9003f;

    public ContentPainterElement(AbstractC0944b abstractC0944b, c cVar, InterfaceC1642l interfaceC1642l, float f5, C0735l c0735l) {
        this.f8999b = abstractC0944b;
        this.f9000c = cVar;
        this.f9001d = interfaceC1642l;
        this.f9002e = f5;
        this.f9003f = c0735l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ContentPainterElement)) {
            return false;
        }
        ContentPainterElement contentPainterElement = (ContentPainterElement) obj;
        return l.a(this.f8999b, contentPainterElement.f8999b) && l.a(this.f9000c, contentPainterElement.f9000c) && l.a(this.f9001d, contentPainterElement.f9001d) && Float.compare(this.f9002e, contentPainterElement.f9002e) == 0 && l.a(this.f9003f, contentPainterElement.f9003f);
    }

    public final int hashCode() {
        int a5 = AbstractC0703a.a(this.f9002e, (this.f9001d.hashCode() + ((this.f9000c.hashCode() + (this.f8999b.hashCode() * 31)) * 31)) * 31, 31);
        C0735l c0735l = this.f9003f;
        return a5 + (c0735l == null ? 0 : c0735l.hashCode());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [L2.y, Z.n] */
    @Override // y0.Q
    public final n j() {
        ?? nVar = new n();
        nVar.f4976A = this.f8999b;
        nVar.f4977B = this.f9000c;
        nVar.f4978C = this.f9001d;
        nVar.f4979D = this.f9002e;
        nVar.f4980E = this.f9003f;
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        y yVar = (y) nVar;
        long h5 = yVar.f4976A.h();
        AbstractC0944b abstractC0944b = this.f8999b;
        boolean z4 = !C0702f.a(h5, abstractC0944b.h());
        yVar.f4976A = abstractC0944b;
        yVar.f4977B = this.f9000c;
        yVar.f4978C = this.f9001d;
        yVar.f4979D = this.f9002e;
        yVar.f4980E = this.f9003f;
        if (z4) {
            AbstractC1753f.n(yVar);
        }
        AbstractC1753f.m(yVar);
    }

    public final String toString() {
        return "ContentPainterElement(painter=" + this.f8999b + ", alignment=" + this.f9000c + ", contentScale=" + this.f9001d + ", alpha=" + this.f9002e + ", colorFilter=" + this.f9003f + ')';
    }
}

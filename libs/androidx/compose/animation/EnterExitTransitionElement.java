package androidx.compose.animation;

import C3.l;
import Z.n;
import o.C1163B;
import o.C1170I;
import o.C1171J;
import o.C1172K;
import p.q0;
import p.v0;
import y0.Q;

/* loaded from: classes.dex */
final class EnterExitTransitionElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final v0 f8239b;

    /* renamed from: c, reason: collision with root package name */
    public final q0 f8240c;

    /* renamed from: d, reason: collision with root package name */
    public final q0 f8241d;

    /* renamed from: e, reason: collision with root package name */
    public final q0 f8242e;

    /* renamed from: f, reason: collision with root package name */
    public final C1171J f8243f;

    /* renamed from: g, reason: collision with root package name */
    public final C1172K f8244g;

    /* renamed from: h, reason: collision with root package name */
    public final B3.a f8245h;

    /* renamed from: i, reason: collision with root package name */
    public final C1163B f8246i;

    public EnterExitTransitionElement(v0 v0Var, q0 q0Var, q0 q0Var2, q0 q0Var3, C1171J c1171j, C1172K c1172k, B3.a aVar, C1163B c1163b) {
        this.f8239b = v0Var;
        this.f8240c = q0Var;
        this.f8241d = q0Var2;
        this.f8242e = q0Var3;
        this.f8243f = c1171j;
        this.f8244g = c1172k;
        this.f8245h = aVar;
        this.f8246i = c1163b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterExitTransitionElement)) {
            return false;
        }
        EnterExitTransitionElement enterExitTransitionElement = (EnterExitTransitionElement) obj;
        return l.a(this.f8239b, enterExitTransitionElement.f8239b) && l.a(this.f8240c, enterExitTransitionElement.f8240c) && l.a(this.f8241d, enterExitTransitionElement.f8241d) && l.a(this.f8242e, enterExitTransitionElement.f8242e) && l.a(this.f8243f, enterExitTransitionElement.f8243f) && l.a(this.f8244g, enterExitTransitionElement.f8244g) && l.a(this.f8245h, enterExitTransitionElement.f8245h) && l.a(this.f8246i, enterExitTransitionElement.f8246i);
    }

    public final int hashCode() {
        int hashCode = this.f8239b.hashCode() * 31;
        q0 q0Var = this.f8240c;
        int hashCode2 = (hashCode + (q0Var == null ? 0 : q0Var.hashCode())) * 31;
        q0 q0Var2 = this.f8241d;
        int hashCode3 = (hashCode2 + (q0Var2 == null ? 0 : q0Var2.hashCode())) * 31;
        q0 q0Var3 = this.f8242e;
        return this.f8246i.hashCode() + ((this.f8245h.hashCode() + ((this.f8244g.f12843a.hashCode() + ((this.f8243f.f12840a.hashCode() + ((hashCode3 + (q0Var3 != null ? q0Var3.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }

    @Override // y0.Q
    public final n j() {
        return new C1170I(this.f8239b, this.f8240c, this.f8241d, this.f8242e, this.f8243f, this.f8244g, this.f8245h, this.f8246i);
    }

    @Override // y0.Q
    public final void k(n nVar) {
        C1170I c1170i = (C1170I) nVar;
        c1170i.f12829A = this.f8239b;
        c1170i.f12830B = this.f8240c;
        c1170i.f12831C = this.f8241d;
        c1170i.f12832D = this.f8242e;
        c1170i.f12833E = this.f8243f;
        c1170i.f12834F = this.f8244g;
        c1170i.f12835G = this.f8245h;
        c1170i.H = this.f8246i;
    }

    public final String toString() {
        return "EnterExitTransitionElement(transition=" + this.f8239b + ", sizeAnimation=" + this.f8240c + ", offsetAnimation=" + this.f8241d + ", slideAnimation=" + this.f8242e + ", enter=" + this.f8243f + ", exit=" + this.f8244g + ", isEnabled=" + this.f8245h + ", graphicsLayerBlock=" + this.f8246i + ')';
    }
}

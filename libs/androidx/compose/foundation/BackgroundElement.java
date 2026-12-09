package androidx.compose.foundation;

import C3.l;
import Z.n;
import f1.AbstractC0703a;
import g0.AbstractC0739p;
import g0.C0743u;
import g0.P;
import g0.S;
import q.C1346o;
import y0.Q;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class BackgroundElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final long f8250b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC0739p f8251c;

    /* renamed from: d, reason: collision with root package name */
    public final float f8252d;

    /* renamed from: e, reason: collision with root package name */
    public final S f8253e;

    public BackgroundElement(long j5, P p4, float f5, S s5, int i5) {
        j5 = (i5 & 1) != 0 ? C0743u.f9687g : j5;
        p4 = (i5 & 2) != 0 ? null : p4;
        this.f8250b = j5;
        this.f8251c = p4;
        this.f8252d = f5;
        this.f8253e = s5;
    }

    public final boolean equals(Object obj) {
        BackgroundElement backgroundElement = obj instanceof BackgroundElement ? (BackgroundElement) obj : null;
        return backgroundElement != null && C0743u.d(this.f8250b, backgroundElement.f8250b) && l.a(this.f8251c, backgroundElement.f8251c) && this.f8252d == backgroundElement.f8252d && l.a(this.f8253e, backgroundElement.f8253e);
    }

    public final int hashCode() {
        int i5 = C0743u.f9688h;
        int hashCode = Long.hashCode(this.f8250b) * 31;
        AbstractC0739p abstractC0739p = this.f8251c;
        return this.f8253e.hashCode() + AbstractC0703a.a(this.f8252d, (hashCode + (abstractC0739p != null ? abstractC0739p.hashCode() : 0)) * 31, 31);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [q.o, Z.n] */
    @Override // y0.Q
    public final n j() {
        ?? nVar = new n();
        nVar.f13846A = this.f8250b;
        nVar.f13847B = this.f8251c;
        nVar.f13848C = this.f8252d;
        nVar.f13849D = this.f8253e;
        nVar.f13850E = 9205357640488583168L;
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        C1346o c1346o = (C1346o) nVar;
        c1346o.f13846A = this.f8250b;
        c1346o.f13847B = this.f8251c;
        c1346o.f13848C = this.f8252d;
        c1346o.f13849D = this.f8253e;
    }
}

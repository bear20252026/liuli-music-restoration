package androidx.compose.material3;

import K.S1;
import Z.n;
import p.AbstractC1244d;
import u.l;
import y0.AbstractC1753f;
import y0.Q;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class ThumbElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final l f8416b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f8417c;

    public ThumbElement(l lVar, boolean z4) {
        this.f8416b = lVar;
        this.f8417c = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThumbElement)) {
            return false;
        }
        ThumbElement thumbElement = (ThumbElement) obj;
        return C3.l.a(this.f8416b, thumbElement.f8416b) && this.f8417c == thumbElement.f8417c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f8417c) + (this.f8416b.hashCode() * 31);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [K.S1, Z.n] */
    @Override // y0.Q
    public final n j() {
        ?? nVar = new n();
        nVar.f3782A = this.f8416b;
        nVar.f3783B = this.f8417c;
        nVar.f3787F = Float.NaN;
        nVar.f3788G = Float.NaN;
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        S1 s12 = (S1) nVar;
        s12.f3782A = this.f8416b;
        boolean z4 = s12.f3783B;
        boolean z5 = this.f8417c;
        if (z4 != z5) {
            AbstractC1753f.n(s12);
        }
        s12.f3783B = z5;
        if (s12.f3786E == null && !Float.isNaN(s12.f3788G)) {
            s12.f3786E = AbstractC1244d.a(s12.f3788G);
        }
        if (s12.f3785D != null || Float.isNaN(s12.f3787F)) {
            return;
        }
        s12.f3785D = AbstractC1244d.a(s12.f3787F);
    }

    public final String toString() {
        return "ThumbElement(interactionSource=" + this.f8416b + ", checked=" + this.f8417c + ')';
    }
}

package androidx.compose.foundation;

import F0.f;
import Z.n;
import f1.AbstractC0703a;
import q.C1354x;
import q.InterfaceC1328c0;
import u.l;
import y0.Q;

/* loaded from: classes.dex */
final class ClickableElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final l f8257b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1328c0 f8258c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f8259d;

    /* renamed from: e, reason: collision with root package name */
    public final String f8260e;

    /* renamed from: f, reason: collision with root package name */
    public final f f8261f;

    /* renamed from: g, reason: collision with root package name */
    public final B3.a f8262g;

    public ClickableElement(l lVar, InterfaceC1328c0 interfaceC1328c0, boolean z4, String str, f fVar, B3.a aVar) {
        this.f8257b = lVar;
        this.f8258c = interfaceC1328c0;
        this.f8259d = z4;
        this.f8260e = str;
        this.f8261f = fVar;
        this.f8262g = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ClickableElement.class != obj.getClass()) {
            return false;
        }
        ClickableElement clickableElement = (ClickableElement) obj;
        return C3.l.a(this.f8257b, clickableElement.f8257b) && C3.l.a(this.f8258c, clickableElement.f8258c) && this.f8259d == clickableElement.f8259d && C3.l.a(this.f8260e, clickableElement.f8260e) && C3.l.a(this.f8261f, clickableElement.f8261f) && this.f8262g == clickableElement.f8262g;
    }

    public final int hashCode() {
        l lVar = this.f8257b;
        int hashCode = (lVar != null ? lVar.hashCode() : 0) * 31;
        InterfaceC1328c0 interfaceC1328c0 = this.f8258c;
        int d5 = AbstractC0703a.d((hashCode + (interfaceC1328c0 != null ? interfaceC1328c0.hashCode() : 0)) * 31, 31, this.f8259d);
        String str = this.f8260e;
        int hashCode2 = (d5 + (str != null ? str.hashCode() : 0)) * 31;
        f fVar = this.f8261f;
        return this.f8262g.hashCode() + ((hashCode2 + (fVar != null ? Integer.hashCode(fVar.f2122a) : 0)) * 31);
    }

    @Override // y0.Q
    public final n j() {
        return new C1354x(this.f8257b, this.f8258c, this.f8259d, this.f8260e, this.f8261f, this.f8262g);
    }

    @Override // y0.Q
    public final void k(n nVar) {
        ((C1354x) nVar).V0(this.f8257b, this.f8258c, this.f8259d, this.f8260e, this.f8261f, this.f8262g);
    }
}

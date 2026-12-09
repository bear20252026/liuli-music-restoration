package androidx.compose.foundation.layout;

import B3.e;
import C3.l;
import Z.n;
import f1.AbstractC0703a;
import p.AbstractC1254i;
import v.d0;
import y0.Q;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class WrapContentElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final int f8346b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f8347c;

    /* renamed from: d, reason: collision with root package name */
    public final e f8348d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f8349e;

    public WrapContentElement(int i5, boolean z4, e eVar, Object obj) {
        this.f8346b = i5;
        this.f8347c = z4;
        this.f8348d = eVar;
        this.f8349e = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || WrapContentElement.class != obj.getClass()) {
            return false;
        }
        WrapContentElement wrapContentElement = (WrapContentElement) obj;
        return this.f8346b == wrapContentElement.f8346b && this.f8347c == wrapContentElement.f8347c && l.a(this.f8349e, wrapContentElement.f8349e);
    }

    public final int hashCode() {
        return this.f8349e.hashCode() + AbstractC0703a.d(AbstractC1254i.c(this.f8346b) * 31, 31, this.f8347c);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [v.d0, Z.n] */
    @Override // y0.Q
    public final n j() {
        ?? nVar = new n();
        nVar.f15664A = this.f8346b;
        nVar.f15665B = this.f8347c;
        nVar.f15666C = this.f8348d;
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        d0 d0Var = (d0) nVar;
        d0Var.f15664A = this.f8346b;
        d0Var.f15665B = this.f8347c;
        d0Var.f15666C = this.f8348d;
    }
}

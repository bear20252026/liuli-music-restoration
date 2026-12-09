package androidx.compose.ui.input.nestedscroll;

import B2.C;
import C3.l;
import Z.n;
import p3.C1305m;
import r0.InterfaceC1378a;
import r0.f;
import y0.Q;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class NestedScrollElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1378a f8476b;

    /* renamed from: c, reason: collision with root package name */
    public final C f8477c;

    public NestedScrollElement(InterfaceC1378a interfaceC1378a, C c5) {
        this.f8476b = interfaceC1378a;
        this.f8477c = c5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof NestedScrollElement)) {
            return false;
        }
        NestedScrollElement nestedScrollElement = (NestedScrollElement) obj;
        return l.a(nestedScrollElement.f8476b, this.f8476b) && l.a(nestedScrollElement.f8477c, this.f8477c);
    }

    public final int hashCode() {
        int hashCode = this.f8476b.hashCode() * 31;
        C c5 = this.f8477c;
        return hashCode + (c5 != null ? c5.hashCode() : 0);
    }

    @Override // y0.Q
    public final n j() {
        return new f(this.f8476b, this.f8477c);
    }

    @Override // y0.Q
    public final void k(n nVar) {
        f fVar = (f) nVar;
        fVar.f14061A = this.f8476b;
        C c5 = fVar.f14062B;
        if (((f) c5.f450o) == fVar) {
            c5.f450o = null;
        }
        C c6 = this.f8477c;
        if (c6 == null) {
            fVar.f14062B = new C(16);
        } else if (!c6.equals(c5)) {
            fVar.f14062B = c6;
        }
        if (fVar.f7945z) {
            C c7 = fVar.f14062B;
            c7.f450o = fVar;
            c7.f451p = new C1305m(5, fVar);
            c7.f452q = fVar.D0();
        }
    }
}

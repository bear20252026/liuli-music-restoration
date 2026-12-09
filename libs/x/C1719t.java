package x;

import f1.AbstractC0703a;
import java.util.ArrayList;
import y0.InterfaceC1762o;

/* renamed from: x.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1719t extends Z.n implements InterfaceC1762o {

    /* renamed from: A, reason: collision with root package name */
    public androidx.compose.foundation.lazy.layout.a f16636A;

    @Override // Z.n
    public final void H0() {
        this.f16636A.getClass();
    }

    @Override // Z.n
    public final void I0() {
        this.f16636A.d();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1719t) && C3.l.a(this.f16636A, ((C1719t) obj).f16636A);
    }

    @Override // y0.InterfaceC1762o
    public final void g(y0.F f5) {
        ArrayList arrayList = this.f16636A.f8376h;
        if (arrayList.size() <= 0) {
            f5.b();
        } else {
            AbstractC0703a.p(arrayList.get(0));
            throw null;
        }
    }

    public final int hashCode() {
        return this.f16636A.hashCode();
    }

    public final String toString() {
        return "DisplayingDisappearingItemsNode(animator=" + this.f16636A + ')';
    }
}

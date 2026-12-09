package androidx.compose.foundation.lazy.layout;

import C3.l;
import Z.n;
import f1.AbstractC0703a;
import s.EnumC1418c0;
import w.C1598e;
import x.C1692M;
import y0.AbstractC1753f;
import y0.Q;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class LazyLayoutSemanticsModifier extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final B3.a f8363b;

    /* renamed from: c, reason: collision with root package name */
    public final C1598e f8364c;

    /* renamed from: d, reason: collision with root package name */
    public final EnumC1418c0 f8365d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f8366e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f8367f;

    public LazyLayoutSemanticsModifier(I3.c cVar, C1598e c1598e, EnumC1418c0 enumC1418c0, boolean z4, boolean z5) {
        this.f8363b = cVar;
        this.f8364c = c1598e;
        this.f8365d = enumC1418c0;
        this.f8366e = z4;
        this.f8367f = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LazyLayoutSemanticsModifier)) {
            return false;
        }
        LazyLayoutSemanticsModifier lazyLayoutSemanticsModifier = (LazyLayoutSemanticsModifier) obj;
        return this.f8363b == lazyLayoutSemanticsModifier.f8363b && l.a(this.f8364c, lazyLayoutSemanticsModifier.f8364c) && this.f8365d == lazyLayoutSemanticsModifier.f8365d && this.f8366e == lazyLayoutSemanticsModifier.f8366e && this.f8367f == lazyLayoutSemanticsModifier.f8367f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f8367f) + AbstractC0703a.d((this.f8365d.hashCode() + ((this.f8364c.hashCode() + (this.f8363b.hashCode() * 31)) * 31)) * 31, 31, this.f8366e);
    }

    @Override // y0.Q
    public final n j() {
        return new C1692M((I3.c) this.f8363b, this.f8364c, this.f8365d, this.f8366e, this.f8367f);
    }

    @Override // y0.Q
    public final void k(n nVar) {
        C1692M c1692m = (C1692M) nVar;
        c1692m.f16550A = this.f8363b;
        c1692m.f16551B = this.f8364c;
        EnumC1418c0 enumC1418c0 = c1692m.f16552C;
        EnumC1418c0 enumC1418c02 = this.f8365d;
        if (enumC1418c0 != enumC1418c02) {
            c1692m.f16552C = enumC1418c02;
            AbstractC1753f.o(c1692m);
        }
        boolean z4 = c1692m.f16553D;
        boolean z5 = this.f8366e;
        boolean z6 = this.f8367f;
        if (z4 == z5 && c1692m.f16554E == z6) {
            return;
        }
        c1692m.f16553D = z5;
        c1692m.f16554E = z6;
        c1692m.P0();
        AbstractC1753f.o(c1692m);
    }
}

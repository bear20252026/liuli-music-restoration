package x0;

import e1.AbstractC0672c;

/* renamed from: x0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1726a extends AbstractC0672c {

    /* renamed from: a, reason: collision with root package name */
    public InterfaceC1730e f16653a;

    @Override // e1.AbstractC0672c
    public final boolean o(C1732g c1732g) {
        return c1732g == this.f16653a.getKey();
    }

    @Override // e1.AbstractC0672c
    public final Object r(C1732g c1732g) {
        if (c1732g == this.f16653a.getKey()) {
            return this.f16653a.getValue();
        }
        e3.d.Y("Check failed.");
        throw null;
    }
}

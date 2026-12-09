package androidx.compose.foundation;

import B3.f;
import C3.m;
import N.C0372q;
import Z.o;
import e1.AbstractC0672c;
import q.H0;
import s.EnumC1418c0;
import s.Z;

/* loaded from: classes.dex */
public final class e extends m implements f {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ H0 f8297o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f8298p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Z f8299q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ boolean f8300r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ boolean f8301s = true;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(H0 h02, boolean z4, Z z5, boolean z6) {
        super(3);
        this.f8297o = h02;
        this.f8298p = z4;
        this.f8299q = z5;
        this.f8300r = z6;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        C0372q c0372q = (C0372q) obj2;
        ((Number) obj3).intValue();
        c0372q.X(1478351300);
        H0 h02 = this.f8297o;
        boolean z4 = this.f8298p;
        Z z5 = this.f8299q;
        boolean z6 = this.f8300r;
        o i5 = AbstractC0672c.A(new ScrollSemanticsElement(h02, z4, z5, z6), h02, this.f8301s ? EnumC1418c0.f14418n : EnumC1418c0.f14419o, z6, z4, z5, h02.f13695c, null, c0372q, 64).i(new ScrollingLayoutElement(h02, this.f8298p));
        c0372q.q(false);
        return i5;
    }
}

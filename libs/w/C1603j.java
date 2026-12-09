package w;

import N.C0346d;
import N.C0372q;
import x.InterfaceC1725z;

/* renamed from: w.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1603j extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f15865o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f15866p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f15867q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f15868r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1725z f15869s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1603j(InterfaceC1725z interfaceC1725z, int i5, Object obj, int i6, int i7) {
        super(2);
        this.f15865o = i7;
        this.f15869s = interfaceC1725z;
        this.f15866p = i5;
        this.f15867q = obj;
        this.f15868r = i6;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        int i5 = this.f15865o;
        C0372q c0372q = (C0372q) obj;
        ((Number) obj2).intValue();
        switch (i5) {
            case 0:
                int c02 = C0346d.c0(this.f15868r | 1);
                ((C1604k) this.f15869s).e(this.f15866p, this.f15867q, c0372q, c02);
                return o3.z.f13166a;
            default:
                int c03 = C0346d.c0(this.f15868r | 1);
                ((y.v) this.f15869s).e(this.f15866p, this.f15867q, c0372q, c03);
                return o3.z.f13166a;
        }
    }
}

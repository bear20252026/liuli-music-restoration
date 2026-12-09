package v;

import N.C0346d;
import N.C0372q;

/* renamed from: v.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1572s extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Z.o f15703o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Z.c f15704p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f15705q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ B3.f f15706r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f15707s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f15708t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1572s(Z.o oVar, Z.c cVar, boolean z4, V.a aVar, int i5, int i6) {
        super(2);
        this.f15703o = oVar;
        this.f15704p = cVar;
        this.f15705q = z4;
        this.f15706r = aVar;
        this.f15707s = i5;
        this.f15708t = i6;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int c02 = C0346d.c0(this.f15707s | 1);
        int i5 = this.f15708t;
        V.a aVar = (V.a) this.f15706r;
        AbstractC1557c.a(this.f15703o, this.f15704p, this.f15705q, aVar, (C0372q) obj, c02, i5);
        return o3.z.f13166a;
    }
}

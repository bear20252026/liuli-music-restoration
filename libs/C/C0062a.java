package C;

import N.C0346d;
import N.C0372q;

/* renamed from: C.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0062a extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Z.o f840o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f841p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f842q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0062a(Z.o oVar, int i5, int i6) {
        super(2);
        this.f840o = oVar;
        this.f841p = i5;
        this.f842q = i6;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int c02 = C0346d.c0(this.f841p | 1);
        int i5 = this.f842q;
        AbstractC0070e.b(this.f840o, (C0372q) obj, c02, i5);
        return o3.z.f13166a;
    }
}

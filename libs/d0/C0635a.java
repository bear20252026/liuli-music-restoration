package d0;

import C3.m;
import d.F;
import g0.C0738o;
import g0.L;
import g0.O;
import g0.S;
import o3.z;

/* renamed from: d0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0635a extends m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ float f9143o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ float f9144p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f9145q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ S f9146r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ boolean f9147s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0635a(float f5, float f6, int i5, boolean z4) {
        super(1);
        F f7 = L.f9599a;
        this.f9143o = f5;
        this.f9144p = f6;
        this.f9145q = i5;
        this.f9146r = f7;
        this.f9147s = z4;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        O o5 = (O) obj;
        float a5 = o5.f9610F.a() * this.f9143o;
        float a6 = o5.f9610F.a() * this.f9144p;
        o5.g((a5 <= 0.0f || a6 <= 0.0f) ? null : new C0738o(a5, a6, this.f9145q));
        S s5 = this.f9146r;
        if (s5 == null) {
            s5 = L.f9599a;
        }
        o5.n(s5);
        o5.e(this.f9147s);
        return z.f13166a;
    }
}

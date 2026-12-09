package o;

import N.C0346d;
import N.C0372q;

/* renamed from: o.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1206t extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f12961o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f12962p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Z.o f12963q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C1171J f12964r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ C1172K f12965s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ String f12966t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ B3.f f12967u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ int f12968v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1206t(boolean z4, Z.o oVar, C1171J c1171j, C1172K c1172k, String str, V.a aVar, int i5, int i6) {
        super(2);
        this.f12961o = i6;
        this.f12962p = z4;
        this.f12963q = oVar;
        this.f12964r = c1171j;
        this.f12965s = c1172k;
        this.f12966t = str;
        this.f12967u = aVar;
        this.f12968v = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f12961o) {
            case 0:
                ((Number) obj2).intValue();
                int c02 = C0346d.c0(this.f12968v | 1);
                C1172K c1172k = this.f12965s;
                V.a aVar = (V.a) this.f12967u;
                androidx.compose.animation.a.b(this.f12962p, this.f12963q, this.f12964r, c1172k, this.f12966t, aVar, (C0372q) obj, c02);
                return o3.z.f13166a;
            default:
                ((Number) obj2).intValue();
                int c03 = C0346d.c0(this.f12968v | 1);
                C1172K c1172k2 = this.f12965s;
                V.a aVar2 = (V.a) this.f12967u;
                androidx.compose.animation.a.c(this.f12962p, this.f12963q, this.f12964r, c1172k2, this.f12966t, aVar2, (C0372q) obj, c03);
                return o3.z.f13166a;
        }
    }
}

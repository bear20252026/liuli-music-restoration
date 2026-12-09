package C2;

import B2.I;
import B2.M;
import N.C0346d;
import N.C0372q;

/* loaded from: classes.dex */
public final class F extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f1172o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ M f1173p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ I f1174q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Z.o f1175r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Z.c f1176s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ B3.c f1177t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ B3.c f1178u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ B3.c f1179v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ B3.c f1180w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ B3.c f1181x;

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ int f1182y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ F(M m2, I i5, Z.o oVar, Z.c cVar, B3.c cVar2, B3.c cVar3, B3.c cVar4, B3.c cVar5, B3.c cVar6, int i6, int i7) {
        super(2);
        this.f1172o = i7;
        this.f1173p = m2;
        this.f1174q = i5;
        this.f1175r = oVar;
        this.f1176s = cVar;
        this.f1177t = cVar2;
        this.f1178u = cVar3;
        this.f1179v = cVar4;
        this.f1180w = cVar5;
        this.f1181x = cVar6;
        this.f1182y = i6;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1172o) {
            case 0:
                ((Number) obj2).intValue();
                int c02 = C0346d.c0(this.f1182y | 1);
                B3.c cVar = this.f1178u;
                B3.c cVar2 = this.f1179v;
                android.support.v4.media.session.b.b(this.f1173p, this.f1174q, this.f1175r, this.f1176s, this.f1177t, cVar, cVar2, this.f1180w, this.f1181x, (C0372q) obj, c02);
                return o3.z.f13166a;
            case 1:
                ((Number) obj2).intValue();
                int c03 = C0346d.c0(this.f1182y | 1);
                B3.c cVar3 = this.f1178u;
                B3.c cVar4 = this.f1179v;
                android.support.v4.media.session.b.b(this.f1173p, this.f1174q, this.f1175r, this.f1176s, this.f1177t, cVar3, cVar4, this.f1180w, this.f1181x, (C0372q) obj, c03);
                return o3.z.f13166a;
            default:
                ((Number) obj2).intValue();
                int c04 = C0346d.c0(this.f1182y | 1);
                B3.c cVar5 = this.f1178u;
                B3.c cVar6 = this.f1179v;
                android.support.v4.media.session.b.b(this.f1173p, this.f1174q, this.f1175r, this.f1176s, this.f1177t, cVar5, cVar6, this.f1180w, this.f1181x, (C0372q) obj, c04);
                return o3.z.f13166a;
        }
    }
}

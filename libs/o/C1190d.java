package o;

import N.C0346d;
import N.C0372q;
import java.io.Serializable;

/* renamed from: o.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1190d extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f12901o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Z.o f12902p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.c f12903q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Z.c f12904r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ String f12905s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ B3.c f12906t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ B3.g f12907u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ int f12908v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ int f12909w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1190d(Serializable serializable, Z.o oVar, B3.c cVar, Z.c cVar2, String str, B3.c cVar3, V.a aVar, int i5, int i6) {
        super(2);
        this.f12901o = serializable;
        this.f12902p = oVar;
        this.f12903q = cVar;
        this.f12904r = cVar2;
        this.f12905s = str;
        this.f12906t = cVar3;
        this.f12907u = aVar;
        this.f12908v = i5;
        this.f12909w = i6;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int c02 = C0346d.c0(this.f12908v | 1);
        Serializable serializable = (Serializable) this.f12901o;
        V.a aVar = (V.a) this.f12907u;
        e3.g.a(serializable, this.f12902p, this.f12903q, this.f12904r, this.f12905s, this.f12906t, aVar, (C0372q) obj, c02, this.f12909w);
        return o3.z.f13166a;
    }
}

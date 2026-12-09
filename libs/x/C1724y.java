package x;

import N.C0346d;
import N.C0372q;
import p3.AbstractC1291E;

/* renamed from: x.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1724y extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f16647o = 1;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f16648p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f16649q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f16650r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f16651s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f16652t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1724y(Object obj, int i5, C1684E c1684e, V.a aVar, int i6) {
        super(2);
        this.f16648p = obj;
        this.f16649q = i5;
        this.f16651s = c1684e;
        this.f16652t = aVar;
        this.f16650r = i6;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f16647o) {
            case 0:
                ((Number) obj2).intValue();
                int c02 = C0346d.c0(this.f16650r | 1);
                int i5 = this.f16649q;
                Object obj3 = this.f16652t;
                AbstractC1291E.g((InterfaceC1725z) this.f16651s, this.f16648p, i5, obj3, (C0372q) obj, c02);
                return o3.z.f13166a;
            default:
                ((Number) obj2).intValue();
                int c03 = C0346d.c0(this.f16650r | 1);
                int i6 = this.f16649q;
                V.a aVar = (V.a) ((B3.e) this.f16652t);
                e3.g.g(this.f16648p, i6, (C1684E) this.f16651s, aVar, (C0372q) obj, c03);
                return o3.z.f13166a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1724y(InterfaceC1725z interfaceC1725z, Object obj, int i5, Object obj2, int i6) {
        super(2);
        this.f16651s = interfaceC1725z;
        this.f16648p = obj;
        this.f16649q = i5;
        this.f16652t = obj2;
        this.f16650r = i6;
    }
}

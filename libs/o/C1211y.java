package o;

import B2.C0055t;
import N.C0346d;
import N.C0372q;
import e4.AbstractC0691c;
import o3.InterfaceC1230e;
import p.InterfaceC1233B;
import p.v0;
import r.C1368b;
import r.C1374h;

/* renamed from: o.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1211y extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f12978o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Z.o f12979p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f12980q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1230e f12981r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f12982s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f12983t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f12984u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1211y(Object obj, Z.o oVar, InterfaceC1233B interfaceC1233B, Object obj2, V.a aVar, int i5, int i6) {
        super(2);
        this.f12978o = i6;
        this.f12983t = obj;
        this.f12979p = oVar;
        this.f12980q = interfaceC1233B;
        this.f12984u = obj2;
        this.f12981r = aVar;
        this.f12982s = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f12978o) {
            case 0:
                ((Number) obj2).intValue();
                int c02 = C0346d.c0(this.f12982s | 1);
                o3.j jVar = (o3.j) this.f12983t;
                V.a aVar = (V.a) ((B3.f) this.f12981r);
                AbstractC0691c.c(jVar, this.f12979p, (InterfaceC1233B) this.f12980q, (String) this.f12984u, aVar, (C0372q) obj, c02);
                return o3.z.f13166a;
            case 1:
                ((Number) obj2).intValue();
                int c03 = C0346d.c0(this.f12982s | 1);
                InterfaceC1233B interfaceC1233B = (InterfaceC1233B) this.f12980q;
                V.a aVar2 = (V.a) ((B3.f) this.f12981r);
                AbstractC0691c.d((v0) this.f12983t, this.f12979p, interfaceC1233B, (B3.c) this.f12984u, aVar2, (C0372q) obj, c03);
                return o3.z.f13166a;
            default:
                ((Number) obj2).intValue();
                int c04 = C0346d.c0(this.f12982s | 1);
                C1374h c1374h = (C1374h) ((W0.x) this.f12983t);
                C0055t c0055t = (C0055t) ((B3.c) this.f12981r);
                r.o.d(c1374h, (B3.a) this.f12980q, this.f12979p, (C1368b) this.f12984u, c0055t, (C0372q) obj, c04);
                return o3.z.f13166a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1211y(C1374h c1374h, B3.a aVar, Z.o oVar, C1368b c1368b, C0055t c0055t, int i5) {
        super(2);
        this.f12978o = 2;
        this.f12983t = c1374h;
        this.f12980q = aVar;
        this.f12979p = oVar;
        this.f12984u = c1368b;
        this.f12981r = c0055t;
        this.f12982s = i5;
    }
}

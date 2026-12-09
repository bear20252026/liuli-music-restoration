package l3;

import N.C0346d;
import N.C0372q;
import e1.AbstractC0672c;

/* renamed from: l3.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0976s implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f11341n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Z.o f11342o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f11343p;

    public /* synthetic */ C0976s(Z.o oVar, int i5, int i6) {
        this.f11341n = i6;
        this.f11342o = oVar;
        this.f11343p = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        C0372q c0372q = (C0372q) obj;
        Integer num = (Integer) obj2;
        switch (this.f11341n) {
            case 0:
                num.getClass();
                e3.d.a(this.f11342o, c0372q, C0346d.c0(this.f11343p | 1));
                return o3.z.f13166a;
            default:
                num.intValue();
                AbstractC0672c.d(this.f11342o, c0372q, C0346d.c0(this.f11343p | 1));
                return o3.z.f13166a;
        }
    }
}

package l3;

import N.C0346d;
import N.C0372q;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class G implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f11114n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ List f11115o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.a f11116p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f11117q;

    public /* synthetic */ G(List list, B3.a aVar, int i5, int i6) {
        this.f11114n = i6;
        this.f11115o = list;
        this.f11116p = aVar;
        this.f11117q = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        int i5 = this.f11114n;
        C0372q c0372q = (C0372q) obj;
        ((Integer) obj2).intValue();
        switch (i5) {
            case 0:
                w0.g(this.f11115o, this.f11116p, c0372q, C0346d.c0(this.f11117q | 1));
                return o3.z.f13166a;
            default:
                w0.e(this.f11115o, this.f11116p, c0372q, C0346d.c0(this.f11117q | 1));
                return o3.z.f13166a;
        }
    }
}

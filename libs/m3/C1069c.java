package m3;

import N.C0346d;
import N.C0372q;
import java.util.List;
import o3.InterfaceC1230e;

/* renamed from: m3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1069c implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12294n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f12295o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f12296p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f12297q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f12298r;

    public /* synthetic */ C1069c(String str, boolean z4, InterfaceC1230e interfaceC1230e, int i5, int i6) {
        this.f12294n = i6;
        this.f12295o = str;
        this.f12296p = z4;
        this.f12298r = interfaceC1230e;
        this.f12297q = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        C0372q c0372q = (C0372q) obj;
        Integer num = (Integer) obj2;
        switch (this.f12294n) {
            case 0:
                num.getClass();
                int c02 = C0346d.c0(this.f12297q | 1);
                AbstractC1111q.f(this.f12295o, this.f12296p, (V.a) ((B3.f) this.f12298r), c0372q, c02);
                return o3.z.f13166a;
            case 1:
                num.intValue();
                AbstractC1111q.b(this.f12295o, this.f12296p, (B3.c) this.f12298r, c0372q, C0346d.c0(this.f12297q | 1));
                return o3.z.f13166a;
            default:
                num.intValue();
                e3.g.d((List) this.f12298r, this.f12295o, this.f12296p, c0372q, C0346d.c0(this.f12297q | 1));
                return o3.z.f13166a;
        }
    }

    public /* synthetic */ C1069c(List list, String str, boolean z4, int i5) {
        this.f12294n = 2;
        this.f12298r = list;
        this.f12295o = str;
        this.f12296p = z4;
        this.f12297q = i5;
    }
}

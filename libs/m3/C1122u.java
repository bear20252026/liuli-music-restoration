package m3;

import N.C0346d;
import N.C0372q;
import e4.AbstractC0691c;
import p3.AbstractC1291E;

/* renamed from: m3.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1122u implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12569n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f12570o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f12571p;

    public /* synthetic */ C1122u(int i5, int i6, String str) {
        this.f12569n = i6;
        this.f12570o = str;
        this.f12571p = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        int i5 = this.f12569n;
        C0372q c0372q = (C0372q) obj;
        ((Integer) obj2).intValue();
        switch (i5) {
            case 0:
                e3.d.f(this.f12570o, c0372q, C0346d.c0(this.f12571p | 1));
                return o3.z.f13166a;
            case 1:
                AbstractC0691c.f(this.f12570o, c0372q, C0346d.c0(this.f12571p | 1));
                return o3.z.f13166a;
            case 2:
                AbstractC1291E.e(this.f12570o, c0372q, C0346d.c0(this.f12571p | 1));
                return o3.z.f13166a;
            default:
                e3.d.n(this.f12570o, c0372q, C0346d.c0(this.f12571p | 1));
                return o3.z.f13166a;
        }
    }
}

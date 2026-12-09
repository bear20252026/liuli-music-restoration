package m3;

import N.C0346d;
import N.C0372q;
import e1.AbstractC0672c;

/* renamed from: m3.h1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1086h1 implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12412n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f12413o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f12414p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f12415q;

    public /* synthetic */ C1086h1(int i5, int i6, String str, String str2) {
        this.f12412n = i6;
        this.f12413o = str;
        this.f12414p = str2;
        this.f12415q = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        int i5 = this.f12412n;
        C0372q c0372q = (C0372q) obj;
        ((Integer) obj2).intValue();
        switch (i5) {
            case 0:
                e4.l.h(this.f12413o, this.f12414p, c0372q, C0346d.c0(this.f12415q | 1));
                return o3.z.f13166a;
            default:
                AbstractC0672c.h(this.f12413o, this.f12414p, c0372q, C0346d.c0(this.f12415q | 1));
                return o3.z.f13166a;
        }
    }
}

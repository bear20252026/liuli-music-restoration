package e0;

import C.A0;
import d.C0624B;
import m.AbstractC0992F;
import m.C0987A;

/* renamed from: e0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0662e {

    /* renamed from: a, reason: collision with root package name */
    public final B3.c f9200a;

    /* renamed from: b, reason: collision with root package name */
    public final B3.a f9201b;

    /* renamed from: c, reason: collision with root package name */
    public final C0987A f9202c;

    /* renamed from: d, reason: collision with root package name */
    public final C0987A f9203d;

    /* renamed from: e, reason: collision with root package name */
    public final C0987A f9204e;

    /* renamed from: f, reason: collision with root package name */
    public final C0987A f9205f;

    public C0662e(A0 a02, C0624B c0624b) {
        this.f9200a = a02;
        this.f9201b = c0624b;
        int i5 = AbstractC0992F.f11541a;
        this.f9202c = new C0987A();
        this.f9203d = new C0987A();
        this.f9204e = new C0987A();
        this.f9205f = new C0987A();
    }

    public final boolean a() {
        return this.f9202c.h() || this.f9204e.h() || this.f9203d.h();
    }

    public final void b(C0987A c0987a, Object obj) {
        if (c0987a.a(obj) && this.f9202c.f11535d + this.f9203d.f11535d + this.f9204e.f11535d == 1) {
            this.f9200a.invoke(new C0624B(0, this, C0662e.class, "invalidateNodes", "invalidateNodes()V", 0, 2));
        }
    }
}

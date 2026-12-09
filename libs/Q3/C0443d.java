package Q3;

import L.C0328i;
import L2.C0337c;
import N3.C0412q;
import R3.AbstractC0463c;
import s3.InterfaceC1488d;

/* renamed from: Q3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0443d implements InterfaceC0444e {

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC0444e f6822n;

    /* renamed from: o, reason: collision with root package name */
    public final B3.c f6823o;

    /* renamed from: p, reason: collision with root package name */
    public final B3.e f6824p;

    public C0443d(InterfaceC0444e interfaceC0444e) {
        C0337c c0337c = AbstractC0448i.f6833a;
        C0412q c0412q = AbstractC0448i.f6834b;
        this.f6822n = interfaceC0444e;
        this.f6823o = c0337c;
        this.f6824p = c0412q;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [C3.w, java.lang.Object] */
    @Override // Q3.InterfaceC0444e
    public final Object a(InterfaceC0445f interfaceC0445f, InterfaceC1488d interfaceC1488d) {
        ?? obj = new Object();
        obj.f1301n = AbstractC0463c.f6959b;
        Object a5 = this.f6822n.a(new C0328i(this, obj, interfaceC0445f), interfaceC1488d);
        return a5 == t3.a.f14864n ? a5 : o3.z.f13166a;
    }
}

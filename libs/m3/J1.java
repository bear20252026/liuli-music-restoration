package m3;

import C.C0075g0;
import e0.InterfaceC0664g;

/* loaded from: classes.dex */
public final /* synthetic */ class J1 implements B3.c {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12022n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0664g f12023o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ T1 f12024p;

    public /* synthetic */ J1(InterfaceC0664g interfaceC0664g, T1 t12, int i5) {
        this.f12022n = i5;
        this.f12023o = interfaceC0664g;
        this.f12024p = t12;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f12022n) {
            case 0:
                C3.l.f((C0075g0) obj, "$this$KeyboardActions");
                InterfaceC0664g.a(this.f12023o);
                T1 t12 = this.f12024p;
                t12.j((String) t12.f12173b.getValue());
                return o3.z.f13166a;
            default:
                String str = (String) obj;
                C3.l.f(str, "k");
                InterfaceC0664g.a(this.f12023o);
                this.f12024p.j(str);
                return o3.z.f13166a;
        }
    }
}

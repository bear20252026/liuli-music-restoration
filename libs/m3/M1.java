package m3;

import N.C0372q;
import p3.AbstractC1291E;
import w.C1597d;

/* loaded from: classes.dex */
public final class M1 implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12056n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ T1 f12057o;

    public /* synthetic */ M1(T1 t12, int i5) {
        this.f12056n = i5;
        this.f12057o = t12;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        switch (this.f12056n) {
            case 0:
                C0372q c0372q = (C0372q) obj2;
                int intValue = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue & 17) == 16 && c0372q.D()) {
                    c0372q.S();
                } else {
                    e3.d.h(((String) this.f12057o.f12179h.getValue()) + "\n点下一页或换个平台试试", null, c0372q, 0);
                }
                return o3.z.f13166a;
            default:
                C0372q c0372q2 = (C0372q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    AbstractC1291E.c(this.f12057o, c0372q2, 0);
                }
                return o3.z.f13166a;
        }
    }
}

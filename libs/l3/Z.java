package l3;

import K.O1;
import N.C0372q;

/* loaded from: classes.dex */
public final class Z implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f11186n;

    public Z(boolean z4) {
        this.f11186n = z4;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        C0372q c0372q = (C0372q) obj2;
        int intValue = ((Number) obj3).intValue();
        C3.l.f((v.S) obj, "$this$TextButton");
        if ((intValue & 17) == 16 && c0372q.D()) {
            c0372q.S();
        } else {
            O1.b(this.f11186n ? "测试中…" : "一键测试", null, 0L, E3.a.V(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3072, 0, 131062);
        }
        return o3.z.f13166a;
    }
}

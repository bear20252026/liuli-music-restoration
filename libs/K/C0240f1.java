package K;

import s3.InterfaceC1488d;

/* renamed from: K.f1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0240f1 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f3934a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f3935b;

    /* renamed from: c, reason: collision with root package name */
    public final L.t f3936c;

    public C0240f1(boolean z4, T0.b bVar, EnumC0243g1 enumC0243g1, B3.c cVar, boolean z5) {
        this.f3934a = z4;
        this.f3935b = z5;
        if (z4 && enumC0243g1 == EnumC0243g1.f3944p) {
            throw new IllegalArgumentException("The initial value must not be set to PartiallyExpanded if skipPartiallyExpanded is set to true.".toString());
        }
        if (z5 && enumC0243g1 == EnumC0243g1.f3942n) {
            throw new IllegalArgumentException("The initial value must not be set to Hidden if skipHiddenState is set to true.".toString());
        }
        this.f3936c = new L.t(enumC0243g1, new B2.b0(9, bVar), new A.b(14, bVar), AbstractC0237e1.f3913b, cVar);
    }

    public static Object a(C0240f1 c0240f1, EnumC0243g1 enumC0243g1, InterfaceC1488d interfaceC1488d) {
        Object b5 = androidx.compose.material3.internal.a.b(c0240f1.f3936c, enumC0243g1, c0240f1.f3936c.f4835k.j(), interfaceC1488d);
        return b5 == t3.a.f14864n ? b5 : o3.z.f13166a;
    }

    public final Object b(InterfaceC1488d interfaceC1488d) {
        if (!(!this.f3935b)) {
            throw new IllegalStateException("Attempted to animate to hidden when skipHiddenState was enabled. Set skipHiddenState to false to use this function.".toString());
        }
        Object a5 = a(this, EnumC0243g1.f3942n, interfaceC1488d);
        return a5 == t3.a.f14864n ? a5 : o3.z.f13166a;
    }

    public final boolean c() {
        return this.f3936c.f4831g.getValue() != EnumC0243g1.f3942n;
    }

    public final Object d(InterfaceC1488d interfaceC1488d) {
        if (!(!this.f3934a)) {
            throw new IllegalStateException("Attempted to animate to partial expanded when skipPartiallyExpanded was enabled. Set skipPartiallyExpanded to false to use this function.".toString());
        }
        Object a5 = a(this, EnumC0243g1.f3944p, interfaceC1488d);
        return a5 == t3.a.f14864n ? a5 : o3.z.f13166a;
    }
}

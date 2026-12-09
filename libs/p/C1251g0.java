package p;

import f1.AbstractC0703a;
import h1.C0792h;

/* renamed from: p.g0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1251g0 implements InterfaceC1233B {

    /* renamed from: a, reason: collision with root package name */
    public final float f13393a;

    /* renamed from: b, reason: collision with root package name */
    public final float f13394b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f13395c;

    public C1251g0(float f5, float f6, Object obj) {
        this.f13393a = f5;
        this.f13394b = f6;
        this.f13395c = obj;
    }

    @Override // p.InterfaceC1233B, p.InterfaceC1260l
    public final F0 a(B0 b02) {
        B0 b03 = C0.f13182a;
        Object obj = this.f13395c;
        return new C0792h(this.f13393a, this.f13394b, obj == null ? null : new C1263n(((Number) obj).floatValue()));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1251g0)) {
            return false;
        }
        C1251g0 c1251g0 = (C1251g0) obj;
        return c1251g0.f13393a == this.f13393a && c1251g0.f13394b == this.f13394b && C3.l.a(c1251g0.f13395c, this.f13395c);
    }

    public final int hashCode() {
        Object obj = this.f13395c;
        return Float.hashCode(this.f13394b) + AbstractC0703a.a(this.f13393a, (obj != null ? obj.hashCode() : 0) * 31, 31);
    }

    public /* synthetic */ C1251g0(Object obj) {
        this(1.0f, 1500.0f, obj);
    }

    @Override // p.InterfaceC1260l
    public final D0 a(B0 b02) {
        Object obj = this.f13395c;
        return new C0792h(this.f13393a, this.f13394b, obj == null ? null : (r) b02.f13180a.invoke(obj));
    }
}

package K;

import f1.AbstractC0703a;

/* renamed from: K.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0279t {

    /* renamed from: a, reason: collision with root package name */
    public final float f4167a;

    /* renamed from: b, reason: collision with root package name */
    public final float f4168b;

    /* renamed from: c, reason: collision with root package name */
    public final float f4169c;

    /* renamed from: d, reason: collision with root package name */
    public final float f4170d;

    /* renamed from: e, reason: collision with root package name */
    public final float f4171e;

    public C0279t(float f5, float f6, float f7, float f8, float f9) {
        this.f4167a = f5;
        this.f4168b = f6;
        this.f4169c = f7;
        this.f4170d = f8;
        this.f4171e = f9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C0279t)) {
            return false;
        }
        C0279t c0279t = (C0279t) obj;
        return T0.e.a(this.f4167a, c0279t.f4167a) && T0.e.a(this.f4168b, c0279t.f4168b) && T0.e.a(this.f4169c, c0279t.f4169c) && T0.e.a(this.f4170d, c0279t.f4170d) && T0.e.a(this.f4171e, c0279t.f4171e);
    }

    public final int hashCode() {
        return Float.hashCode(this.f4171e) + AbstractC0703a.a(this.f4170d, AbstractC0703a.a(this.f4169c, AbstractC0703a.a(this.f4168b, Float.hashCode(this.f4167a) * 31, 31), 31), 31);
    }
}

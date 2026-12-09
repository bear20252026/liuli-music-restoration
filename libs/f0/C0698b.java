package f0;

import p3.AbstractC1291E;

/* renamed from: f0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0698b {

    /* renamed from: a, reason: collision with root package name */
    public float f9511a;

    /* renamed from: b, reason: collision with root package name */
    public float f9512b;

    /* renamed from: c, reason: collision with root package name */
    public float f9513c;

    /* renamed from: d, reason: collision with root package name */
    public float f9514d;

    public final void a(float f5, float f6, float f7, float f8) {
        this.f9511a = Math.max(f5, this.f9511a);
        this.f9512b = Math.max(f6, this.f9512b);
        this.f9513c = Math.min(f7, this.f9513c);
        this.f9514d = Math.min(f8, this.f9514d);
    }

    public final boolean b() {
        return this.f9511a >= this.f9513c || this.f9512b >= this.f9514d;
    }

    public final String toString() {
        return "MutableRect(" + AbstractC1291E.D(this.f9511a) + ", " + AbstractC1291E.D(this.f9512b) + ", " + AbstractC1291E.D(this.f9513c) + ", " + AbstractC1291E.D(this.f9514d) + ')';
    }
}

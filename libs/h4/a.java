package h4;

import C3.l;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f9947a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f9948b;

    /* renamed from: c, reason: collision with root package name */
    public c f9949c;

    /* renamed from: d, reason: collision with root package name */
    public long f9950d;

    public a(String str, boolean z4) {
        l.f(str, "name");
        this.f9947a = str;
        this.f9948b = z4;
        this.f9950d = -1L;
    }

    public abstract long a();

    public final String toString() {
        return this.f9947a;
    }
}

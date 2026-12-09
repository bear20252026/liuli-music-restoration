package w2;

import f1.AbstractC0703a;

/* renamed from: w2.G, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1668G {

    /* renamed from: a, reason: collision with root package name */
    public final String f16216a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16217b;

    /* renamed from: c, reason: collision with root package name */
    public final int f16218c;

    /* renamed from: d, reason: collision with root package name */
    public int f16219d;

    /* renamed from: e, reason: collision with root package name */
    public String f16220e;

    public C1668G(int i5, int i6) {
        this(Integer.MIN_VALUE, i5, i6);
    }

    public final void a() {
        int i5 = this.f16219d;
        this.f16219d = i5 == Integer.MIN_VALUE ? this.f16217b : i5 + this.f16218c;
        this.f16220e = this.f16216a + this.f16219d;
    }

    public final void b() {
        if (this.f16219d == Integer.MIN_VALUE) {
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }
    }

    public C1668G(int i5, int i6, int i7) {
        String str;
        if (i5 == Integer.MIN_VALUE) {
            str = "";
        } else {
            str = AbstractC0703a.e(i5, "/");
        }
        this.f16216a = str;
        this.f16217b = i6;
        this.f16218c = i7;
        this.f16219d = Integer.MIN_VALUE;
        this.f16220e = "";
    }
}

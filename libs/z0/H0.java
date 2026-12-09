package z0;

import java.util.List;

/* loaded from: classes.dex */
public final class H0 implements y0.f0 {

    /* renamed from: n, reason: collision with root package name */
    public final int f17368n;

    /* renamed from: o, reason: collision with root package name */
    public final List f17369o;

    /* renamed from: p, reason: collision with root package name */
    public Float f17370p = null;

    /* renamed from: q, reason: collision with root package name */
    public Float f17371q = null;

    /* renamed from: r, reason: collision with root package name */
    public F0.g f17372r = null;

    /* renamed from: s, reason: collision with root package name */
    public F0.g f17373s = null;

    public H0(int i5, List list) {
        this.f17368n = i5;
        this.f17369o = list;
    }

    @Override // y0.f0
    public final boolean D() {
        return this.f17369o.contains(this);
    }
}

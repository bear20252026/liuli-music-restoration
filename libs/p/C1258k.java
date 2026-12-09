package p;

import N.C0346d;
import N.C0357i0;

/* renamed from: p.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1258k {

    /* renamed from: a, reason: collision with root package name */
    public final B0 f13409a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f13410b;

    /* renamed from: c, reason: collision with root package name */
    public final long f13411c;

    /* renamed from: d, reason: collision with root package name */
    public final B3.a f13412d;

    /* renamed from: e, reason: collision with root package name */
    public final C0357i0 f13413e;

    /* renamed from: f, reason: collision with root package name */
    public r f13414f;

    /* renamed from: g, reason: collision with root package name */
    public long f13415g;

    /* renamed from: h, reason: collision with root package name */
    public long f13416h;

    /* renamed from: i, reason: collision with root package name */
    public final C0357i0 f13417i;

    public C1258k(Object obj, B0 b02, r rVar, long j5, Object obj2, long j6, B3.a aVar) {
        this.f13409a = b02;
        this.f13410b = obj2;
        this.f13411c = j6;
        this.f13412d = aVar;
        N.V v4 = N.V.f5595s;
        this.f13413e = C0346d.Q(obj, v4);
        this.f13414f = AbstractC1244d.k(rVar);
        this.f13415g = j5;
        this.f13416h = Long.MIN_VALUE;
        this.f13417i = C0346d.Q(Boolean.TRUE, v4);
    }

    public final void a() {
        this.f13417i.setValue(Boolean.FALSE);
        this.f13412d.a();
    }
}

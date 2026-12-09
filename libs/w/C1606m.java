package w;

import java.util.List;
import x.C1681B;

/* renamed from: w.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1606m {

    /* renamed from: a, reason: collision with root package name */
    public final C1604k f15890a;

    /* renamed from: b, reason: collision with root package name */
    public final C1681B f15891b;

    /* renamed from: c, reason: collision with root package name */
    public final long f15892c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f15893d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1681B f15894e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f15895f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f15896g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Z.e f15897h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Z.f f15898i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f15899j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f15900k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f15901l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f15902m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ x f15903n;

    public C1606m(long j5, boolean z4, C1604k c1604k, C1681B c1681b, int i5, int i6, Z.e eVar, Z.f fVar, boolean z5, int i7, int i8, long j6, x xVar) {
        this.f15893d = z4;
        this.f15894e = c1681b;
        this.f15895f = i5;
        this.f15896g = i6;
        this.f15897h = eVar;
        this.f15898i = fVar;
        this.f15899j = z5;
        this.f15900k = i7;
        this.f15901l = i8;
        this.f15902m = j6;
        this.f15903n = xVar;
        this.f15890a = c1604k;
        this.f15891b = c1681b;
        this.f15892c = J2.a.t(z4 ? T0.a.h(j5) : Integer.MAX_VALUE, z4 ? Integer.MAX_VALUE : T0.a.g(j5), 5);
    }

    public final q a(long j5, int i5) {
        C1604k c1604k = this.f15890a;
        Object b5 = c1604k.b(i5);
        Object d5 = c1604k.d(i5);
        List b6 = this.f15891b.b(j5, i5);
        int i6 = i5 == this.f15895f + (-1) ? 0 : this.f15896g;
        return new q(i5, b6, this.f15893d, this.f15897h, this.f15898i, this.f15894e.f16523o.getLayoutDirection(), this.f15899j, this.f15900k, this.f15901l, i6, this.f15902m, b5, d5, this.f15903n.f15983n, j5);
    }
}

package G;

import a.AbstractC0474a;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import d0.C0638d;
import f0.C0702f;
import g0.C0730g;
import g0.C0735l;
import g0.C0736m;

/* renamed from: G.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0179h extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f2623o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.a f2624p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f2625q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0179h(long j5, B3.a aVar, boolean z4) {
        super(1);
        this.f2623o = j5;
        this.f2624p = aVar;
        this.f2625q = z4;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        C0638d c0638d = (C0638d) obj;
        C0730g s5 = AbstractC0474a.s(c0638d, C0702f.d(c0638d.f9151n.d()) / 2.0f);
        int i5 = Build.VERSION.SDK_INT;
        long j5 = this.f2623o;
        return c0638d.b(new C0178g(this.f2624p, this.f2625q, s5, new C0735l(j5, 5, i5 >= 29 ? C0736m.f9674a.a(j5, 5) : new PorterDuffColorFilter(g0.L.G(j5), g0.L.J(5)))));
    }
}

package C;

import a.AbstractC0474a;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import d0.C0638d;
import f0.C0702f;
import g0.C0730g;
import g0.C0735l;
import g0.C0736m;

/* renamed from: C.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0066c extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f848o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ long f849p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0066c(long j5, int i5) {
        super(1);
        this.f848o = i5;
        this.f849p = j5;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f848o) {
            case 0:
                C0638d c0638d = (C0638d) obj;
                float d5 = C0702f.d(c0638d.f9151n.d()) / 2.0f;
                C0730g s5 = AbstractC0474a.s(c0638d, d5);
                int i5 = Build.VERSION.SDK_INT;
                long j5 = this.f849p;
                return c0638d.b(new C0064b(d5, s5, new C0735l(j5, 5, i5 >= 29 ? C0736m.f9674a.a(j5, 5) : new PorterDuffColorFilter(g0.L.G(j5), g0.L.J(5))), 0));
            default:
                ((F0.i) obj).e(G.C.f2514c, new G.B(V.f820n, this.f849p, 2, true));
                return o3.z.f13166a;
        }
    }
}

package l3;

import N.C0346d;
import N.C0372q;

/* renamed from: l3.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0969k implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f11278n = 0;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f11279o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ long f11280p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f11281q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f11282r;

    public /* synthetic */ C0969k(String str, long j5, boolean z4, int i5) {
        this.f11282r = str;
        this.f11280p = j5;
        this.f11279o = z4;
        this.f11281q = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f11278n) {
            case 0:
                ((Integer) obj2).getClass();
                int c02 = C0346d.c0(this.f11281q | 1);
                long j5 = this.f11280p;
                boolean z4 = this.f11279o;
                e3.d.x((String) this.f11282r, j5, z4, (C0372q) obj, c02);
                return o3.z.f13166a;
            default:
                ((Integer) obj2).getClass();
                int c03 = C0346d.c0(this.f11281q | 1);
                long j6 = this.f11280p;
                Z.o oVar = (Z.o) this.f11282r;
                e3.f.e(this.f11279o, j6, oVar, (C0372q) obj, c03);
                return o3.z.f13166a;
        }
    }

    public /* synthetic */ C0969k(boolean z4, long j5, Z.o oVar, int i5) {
        this.f11279o = z4;
        this.f11280p = j5;
        this.f11282r = oVar;
        this.f11281q = i5;
    }
}

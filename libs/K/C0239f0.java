package K;

import N.C0346d;
import N.C0372q;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import N3.InterfaceC0417w;
import f1.AbstractC0703a;
import p.C1242c;
import v.AbstractC1569o;
import w0.InterfaceC1616J;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* renamed from: K.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0239f0 extends C3.m implements B3.e {

    /* renamed from: A, reason: collision with root package name */
    public final /* synthetic */ B3.e f3919A;

    /* renamed from: B, reason: collision with root package name */
    public final /* synthetic */ B3.e f3920B;

    /* renamed from: C, reason: collision with root package name */
    public final /* synthetic */ B3.f f3921C;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f3922o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.a f3923p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C0240f1 f3924q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C1242c f3925r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0417w f3926s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ B3.c f3927t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Z.o f3928u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ float f3929v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ g0.S f3930w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ long f3931x;

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ long f3932y;

    /* renamed from: z, reason: collision with root package name */
    public final /* synthetic */ float f3933z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0239f0(long j5, B3.a aVar, C0240f1 c0240f1, C1242c c1242c, S3.c cVar, B3.c cVar2, Z.o oVar, float f5, g0.S s5, long j6, long j7, float f6, B3.e eVar, B3.e eVar2, V.a aVar2) {
        super(2);
        this.f3922o = j5;
        this.f3923p = aVar;
        this.f3924q = c0240f1;
        this.f3925r = c1242c;
        this.f3926s = cVar;
        this.f3927t = cVar2;
        this.f3928u = oVar;
        this.f3929v = f5;
        this.f3930w = s5;
        this.f3931x = j6;
        this.f3932y = j7;
        this.f3933z = f6;
        this.f3919A = eVar;
        this.f3920B = eVar2;
        this.f3921C = aVar2;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        C0372q c0372q = (C0372q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
            c0372q.S();
        } else {
            Z.o a5 = F0.j.a(Z.a.b(androidx.compose.foundation.layout.d.f8355c, new v.b0(3, 0)), false, C0282u.f4183q);
            InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7908n, false);
            int i5 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, a5);
            InterfaceC1757j.f17178l.getClass();
            C1761n c1761n = C1756i.f17171b;
            if (!(c0372q.f5680a instanceof InterfaceC0348e)) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(c1761n);
            } else {
                c0372q.k0();
            }
            C0346d.Y(C1756i.f17174e, c0372q, e5);
            C0346d.Y(C1756i.f17173d, c0372q, n5);
            C1755h c1755h = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i5))) {
                AbstractC0703a.l(i5, c0372q, i5, c1755h);
            }
            C0346d.Y(C1756i.f17172c, c0372q, d5);
            C0240f1 c0240f1 = this.f3924q;
            boolean z4 = ((EnumC0243g1) c0240f1.f3936c.f4832h.getValue()) != EnumC0243g1.f3942n;
            long j5 = this.f3922o;
            B3.a aVar = this.f3923p;
            AbstractC0286v0.c(j5, aVar, z4, c0372q, 0);
            AbstractC0286v0.b(this.f3925r, (S3.c) this.f3926s, aVar, this.f3927t, this.f3928u, c0240f1, this.f3929v, this.f3930w, this.f3931x, this.f3932y, this.f3933z, this.f3919A, this.f3920B, (V.a) this.f3921C, c0372q, 70, 0);
            c0372q.q(true);
        }
        return o3.z.f13166a;
    }
}

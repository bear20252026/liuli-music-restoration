package o;

import N.U0;
import i0.InterfaceC0811d;

/* renamed from: o.G, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1168G extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f12824o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f12825p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ long f12826q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1168G(long j5, U0 u02) {
        super(1);
        this.f12824o = 3;
        this.f12826q = j5;
        this.f12825p = u02;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        B3.c cVar;
        B3.c cVar2;
        int ordinal;
        B3.c cVar3;
        B3.c cVar4;
        switch (this.f12824o) {
            case 0:
                C1170I c1170i = (C1170I) this.f12825p;
                c1170i.getClass();
                int ordinal2 = ((EnumC1162A) obj).ordinal();
                long j5 = this.f12826q;
                if (ordinal2 == 0) {
                    C1209w c1209w = c1170i.f12833E.f12840a.f12884c;
                    if (c1209w != null && (cVar = c1209w.f12971b) != null) {
                        j5 = ((T0.j) cVar.invoke(new T0.j(j5))).f7204a;
                    }
                } else if (ordinal2 != 1) {
                    if (ordinal2 != 2) {
                        throw new RuntimeException();
                    }
                    C1209w c1209w2 = c1170i.f12834F.f12843a.f12884c;
                    if (c1209w2 != null && (cVar2 = c1209w2.f12971b) != null) {
                        j5 = ((T0.j) cVar2.invoke(new T0.j(j5))).f7204a;
                    }
                }
                return new T0.j(j5);
            case 1:
                EnumC1162A enumC1162A = (EnumC1162A) obj;
                C1170I c1170i2 = (C1170I) this.f12825p;
                long j6 = 0;
                if (c1170i2.f12836J != null && c1170i2.P0() != null && !C3.l.a(c1170i2.f12836J, c1170i2.P0()) && (ordinal = enumC1162A.ordinal()) != 0 && ordinal != 1) {
                    if (ordinal != 2) {
                        throw new RuntimeException();
                    }
                    C1209w c1209w3 = c1170i2.f12834F.f12843a.f12884c;
                    if (c1209w3 != null) {
                        long j7 = this.f12826q;
                        long j8 = ((T0.j) c1209w3.f12971b.invoke(new T0.j(j7))).f7204a;
                        Z.c P02 = c1170i2.P0();
                        C3.l.c(P02);
                        T0.k kVar = T0.k.f7205n;
                        long a5 = P02.a(j7, j8, kVar);
                        Z.c cVar5 = c1170i2.f12836J;
                        C3.l.c(cVar5);
                        j6 = T0.h.b(a5, cVar5.a(j7, j8, kVar));
                    }
                }
                return new T0.h(j6);
            case 2:
                EnumC1162A enumC1162A2 = (EnumC1162A) obj;
                C1170I c1170i3 = (C1170I) this.f12825p;
                C1185Y c1185y = c1170i3.f12833E.f12840a.f12883b;
                long j9 = this.f12826q;
                long j10 = 0;
                long j11 = (c1185y == null || (cVar4 = c1185y.f12877a) == null) ? 0L : ((T0.h) cVar4.invoke(new T0.j(j9))).f7198a;
                C1185Y c1185y2 = c1170i3.f12834F.f12843a.f12883b;
                long j12 = (c1185y2 == null || (cVar3 = c1185y2.f12877a) == null) ? 0L : ((T0.h) cVar3.invoke(new T0.j(j9))).f7198a;
                int ordinal3 = enumC1162A2.ordinal();
                if (ordinal3 == 0) {
                    j10 = j11;
                } else if (ordinal3 != 1) {
                    if (ordinal3 != 2) {
                        throw new RuntimeException();
                    }
                    j10 = j12;
                }
                return new T0.h(j10);
            default:
                InterfaceC0811d.c0((InterfaceC0811d) obj, this.f12826q, 0L, 0L, m4.d.p(((Number) ((U0) this.f12825p).getValue()).floatValue(), 0.0f, 1.0f), 118);
                return o3.z.f13166a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1168G(C1170I c1170i, long j5, int i5) {
        super(1);
        this.f12824o = i5;
        this.f12825p = c1170i;
        this.f12826q = j5;
    }
}

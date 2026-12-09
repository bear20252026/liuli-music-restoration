package C;

import G.C0188q;
import N.C0364m;
import N.C0372q;
import a.AbstractC0474a;
import s.EnumC1418c0;
import z.C1780c;

/* renamed from: C.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0104w extends C3.m implements B3.e {

    /* renamed from: A, reason: collision with root package name */
    public final /* synthetic */ G.P f1050A;

    /* renamed from: B, reason: collision with root package name */
    public final /* synthetic */ boolean f1051B;

    /* renamed from: C, reason: collision with root package name */
    public final /* synthetic */ boolean f1052C;

    /* renamed from: D, reason: collision with root package name */
    public final /* synthetic */ B3.c f1053D;

    /* renamed from: E, reason: collision with root package name */
    public final /* synthetic */ N0.s f1054E;

    /* renamed from: F, reason: collision with root package name */
    public final /* synthetic */ T0.b f1055F;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0081j0 f1056o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ H0.J f1057p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f1058q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f1059r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ N0 f1060s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ N0.y f1061t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ C0188q f1062u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ Z.o f1063v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ Z.o f1064w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ Z.o f1065x;

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ Z.o f1066y;

    /* renamed from: z, reason: collision with root package name */
    public final /* synthetic */ C1780c f1067z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0104w(C0081j0 c0081j0, H0.J j5, int i5, int i6, N0 n02, N0.y yVar, C0188q c0188q, Z.o oVar, Z.o oVar2, Z.o oVar3, Z.o oVar4, C1780c c1780c, G.P p4, boolean z4, boolean z5, B3.c cVar, N0.s sVar, T0.b bVar) {
        super(2);
        this.f1056o = c0081j0;
        this.f1057p = j5;
        this.f1058q = i5;
        this.f1059r = i6;
        this.f1060s = n02;
        this.f1061t = yVar;
        this.f1062u = c0188q;
        this.f1063v = oVar;
        this.f1064w = oVar2;
        this.f1065x = oVar3;
        this.f1066y = oVar4;
        this.f1067z = c1780c;
        this.f1050A = p4;
        this.f1051B = z4;
        this.f1052C = z5;
        this.f1053D = cVar;
        this.f1054E = sVar;
        this.f1055F = bVar;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        Z.o u02;
        C0372q c0372q = (C0372q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
            c0372q.S();
        } else {
            Z.l lVar = Z.l.f7932b;
            C0081j0 c0081j0 = this.f1056o;
            Z.o h5 = androidx.compose.foundation.layout.d.h(lVar, ((T0.e) c0081j0.f921g.getValue()).f7195n, 0.0f, 2);
            int i5 = this.f1058q;
            int i6 = this.f1059r;
            H0.J j5 = this.f1057p;
            Z.o b5 = Z.a.b(h5, new X(i5, i6, j5));
            boolean i7 = c0372q.i(c0081j0);
            Object N4 = c0372q.N();
            if (i7 || N4 == C0364m.f5651a) {
                N4 = new A.b(4, c0081j0);
                c0372q.h0(N4);
            }
            B3.a aVar = (B3.a) N4;
            N0 n02 = this.f1060s;
            EnumC1418c0 enumC1418c0 = (EnumC1418c0) n02.f778e.getValue();
            N0.y yVar = this.f1061t;
            long j6 = yVar.f5907b;
            int i8 = H0.I.f2847c;
            int i9 = (int) (j6 >> 32);
            long j7 = n02.f777d;
            if (i9 == ((int) (j7 >> 32)) && (i9 = (int) (j6 & 4294967295L)) == ((int) (4294967295L & j7))) {
                i9 = H0.I.e(j6);
            }
            n02.f777d = yVar.f5907b;
            N0.E l5 = AbstractC0073f0.l(this.f1062u, yVar.f5906a);
            int ordinal = enumC1418c0.ordinal();
            if (ordinal == 0) {
                u02 = new U0(n02, i9, l5, aVar);
            } else {
                if (ordinal != 1) {
                    throw new RuntimeException();
                }
                u02 = new Z(n02, i9, l5, aVar);
            }
            J2.a.v(androidx.compose.foundation.relocation.a.a(Z.a.b(AbstractC0474a.o(b5).i(u02).i(this.f1063v).i(this.f1064w), new Q0(1, j5)).i(this.f1065x).i(this.f1066y), this.f1067z), V.f.b(-363167407, new C0103v(this.f1050A, this.f1056o, this.f1051B, this.f1052C, this.f1053D, this.f1061t, this.f1054E, this.f1055F, this.f1059r), c0372q), c0372q, 48);
        }
        return o3.z.f13166a;
    }
}

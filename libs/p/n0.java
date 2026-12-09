package p;

import e4.AbstractC0691c;
import f0.C0699c;
import f0.C0700d;
import f0.C0702f;
import v.AbstractC1557c;

/* loaded from: classes.dex */
public final class n0 extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f13458o;

    /* renamed from: p, reason: collision with root package name */
    public static final n0 f13447p = new n0(1, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final n0 f13448q = new n0(1, 1);

    /* renamed from: r, reason: collision with root package name */
    public static final n0 f13449r = new n0(1, 2);

    /* renamed from: s, reason: collision with root package name */
    public static final n0 f13450s = new n0(1, 3);

    /* renamed from: t, reason: collision with root package name */
    public static final n0 f13451t = new n0(1, 4);

    /* renamed from: u, reason: collision with root package name */
    public static final n0 f13452u = new n0(1, 5);

    /* renamed from: v, reason: collision with root package name */
    public static final n0 f13453v = new n0(1, 6);

    /* renamed from: w, reason: collision with root package name */
    public static final n0 f13454w = new n0(1, 7);

    /* renamed from: x, reason: collision with root package name */
    public static final n0 f13455x = new n0(1, 8);

    /* renamed from: y, reason: collision with root package name */
    public static final n0 f13456y = new n0(1, 9);

    /* renamed from: z, reason: collision with root package name */
    public static final n0 f13457z = new n0(1, 10);

    /* renamed from: A, reason: collision with root package name */
    public static final n0 f13439A = new n0(1, 11);

    /* renamed from: B, reason: collision with root package name */
    public static final n0 f13440B = new n0(1, 12);

    /* renamed from: C, reason: collision with root package name */
    public static final n0 f13441C = new n0(1, 13);

    /* renamed from: D, reason: collision with root package name */
    public static final n0 f13442D = new n0(1, 14);

    /* renamed from: E, reason: collision with root package name */
    public static final n0 f13443E = new n0(1, 15);

    /* renamed from: F, reason: collision with root package name */
    public static final n0 f13444F = new n0(1, 16);

    /* renamed from: G, reason: collision with root package name */
    public static final n0 f13445G = new n0(1, 17);
    public static final n0 H = new n0(1, 18);
    public static final n0 I = new n0(1, 19);

    /* renamed from: J, reason: collision with root package name */
    public static final n0 f13446J = new n0(1, 20);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n0(int i5, int i6) {
        super(i5);
        this.f13458o = i6;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f13458o) {
            case 0:
                return o3.z.f13166a;
            case 1:
                ((B3.a) obj).a();
                return o3.z.f13166a;
            case 2:
                C1245d0 c1245d0 = (C1245d0) obj;
                long j5 = c1245d0.f13359f;
                ((X.x) z0.f13560a.getValue()).c(c1245d0, f13449r, c1245d0.f13360g);
                long j6 = c1245d0.f13359f;
                if (j5 != j6) {
                    S s5 = c1245d0.f13367n;
                    if (s5 != null) {
                        s5.f13275g = j6;
                        if (s5.f13270b == null) {
                            s5.f13276h = E3.a.h0((1.0d - s5.f13273e.a(0)) * c1245d0.f13359f);
                        }
                    } else if (j6 != 0) {
                        c1245d0.j1();
                    }
                }
                return o3.z.f13166a;
            case 3:
                long j7 = ((T0.f) obj).f7196a;
                return new C1264o(Float.intBitsToFloat((int) (j7 >> 32)), Float.intBitsToFloat((int) (j7 & 4294967295L)));
            case 4:
                C1264o c1264o = (C1264o) obj;
                return new T0.f((Float.floatToRawIntBits(c1264o.f13459a) << 32) | (Float.floatToRawIntBits(c1264o.f13460b) & 4294967295L));
            case AbstractC1557c.f15657f /* 5 */:
                return new C1263n(((T0.e) obj).f7195n);
            case AbstractC1557c.f15655d /* 6 */:
                return new T0.e(((C1263n) obj).f13438a);
            case 7:
                return new C1263n(((Number) obj).floatValue());
            case 8:
                return Float.valueOf(((C1263n) obj).f13438a);
            case AbstractC1557c.f15654c /* 9 */:
                long j8 = ((T0.h) obj).f7198a;
                return new C1264o((int) (j8 >> 32), (int) (j8 & 4294967295L));
            case AbstractC1557c.f15656e /* 10 */:
                C1264o c1264o2 = (C1264o) obj;
                return new T0.h(m4.l.a(Math.round(c1264o2.f13459a), Math.round(c1264o2.f13460b)));
            case 11:
                long j9 = ((T0.j) obj).f7204a;
                return new C1264o((int) (j9 >> 32), (int) (j9 & 4294967295L));
            case 12:
                C1264o c1264o3 = (C1264o) obj;
                int round = Math.round(c1264o3.f13459a);
                if (round < 0) {
                    round = 0;
                }
                int round2 = Math.round(c1264o3.f13460b);
                return new T0.j(q0.c.d(round, round2 >= 0 ? round2 : 0));
            case 13:
                return new C1263n(((Number) obj).intValue());
            case 14:
                return Integer.valueOf((int) ((C1263n) obj).f13438a);
            case 15:
                long j10 = ((C0699c) obj).f9515a;
                return new C1264o(C0699c.d(j10), C0699c.e(j10));
            case 16:
                C1264o c1264o4 = (C1264o) obj;
                return new C0699c(e3.d.r(c1264o4.f13459a, c1264o4.f13460b));
            case 17:
                C0700d c0700d = (C0700d) obj;
                return new C1266q(c0700d.f9517a, c0700d.f9518b, c0700d.f9519c, c0700d.f9520d);
            case 18:
                C1266q c1266q = (C1266q) obj;
                return new C0700d(c1266q.f13477a, c1266q.f13478b, c1266q.f13479c, c1266q.f13480d);
            case 19:
                long j11 = ((C0702f) obj).f9529a;
                return new C1264o(C0702f.d(j11), C0702f.b(j11));
            default:
                C1264o c1264o5 = (C1264o) obj;
                return new C0702f(AbstractC0691c.i(c1264o5.f13459a, c1264o5.f13460b));
        }
    }
}

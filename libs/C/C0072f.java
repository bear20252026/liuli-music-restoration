package C;

import java.util.List;
import s.EnumC1418c0;
import v.AbstractC1557c;

/* renamed from: C.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0072f extends C3.m implements B3.c {

    /* renamed from: p, reason: collision with root package name */
    public static final C0072f f857p = new C0072f(1, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final C0072f f858q = new C0072f(1, 1);

    /* renamed from: r, reason: collision with root package name */
    public static final C0072f f859r = new C0072f(1, 2);

    /* renamed from: s, reason: collision with root package name */
    public static final C0072f f860s = new C0072f(1, 3);

    /* renamed from: t, reason: collision with root package name */
    public static final C0072f f861t = new C0072f(1, 4);

    /* renamed from: u, reason: collision with root package name */
    public static final C0072f f862u = new C0072f(1, 5);

    /* renamed from: v, reason: collision with root package name */
    public static final C0072f f863v = new C0072f(1, 6);

    /* renamed from: w, reason: collision with root package name */
    public static final C0072f f864w = new C0072f(1, 7);

    /* renamed from: x, reason: collision with root package name */
    public static final C0072f f865x = new C0072f(1, 8);

    /* renamed from: y, reason: collision with root package name */
    public static final C0072f f866y = new C0072f(1, 9);

    /* renamed from: z, reason: collision with root package name */
    public static final C0072f f867z = new C0072f(1, 10);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f868o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0072f(int i5, int i6) {
        super(i5);
        this.f868o = i6;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        o3.z zVar = o3.z.f13166a;
        switch (this.f868o) {
            case 0:
                return zVar;
            case 1:
                return zVar;
            case 2:
                return zVar;
            case 3:
                return zVar;
            case 4:
                G.M m2 = (G.M) obj;
                long j5 = m2.f2546f;
                int i5 = H0.I.f2847c;
                return new N0.g(((int) (j5 & 4294967295L)) - AbstractC0073f0.p((int) (4294967295L & j5), m2.f2547g.f2873a), 0);
            case AbstractC1557c.f15657f /* 5 */:
                G.M m5 = (G.M) obj;
                String str = m5.f2547g.f2873a;
                long j6 = m5.f2546f;
                int i6 = H0.I.f2847c;
                int m6 = AbstractC0073f0.m((int) (j6 & 4294967295L), str);
                if (m6 != -1) {
                    return new N0.g(0, m6 - ((int) (4294967295L & m5.f2546f)));
                }
                return null;
            case AbstractC1557c.f15655d /* 6 */:
                G.M m7 = (G.M) obj;
                Integer e5 = m7.e();
                if (e5 == null) {
                    return null;
                }
                int intValue = e5.intValue();
                long j7 = m7.f2546f;
                int i7 = H0.I.f2847c;
                return new N0.g(((int) (4294967295L & j7)) - intValue, 0);
            case 7:
                G.M m8 = (G.M) obj;
                Integer d5 = m8.d();
                if (d5 == null) {
                    return null;
                }
                int intValue2 = d5.intValue();
                long j8 = m8.f2546f;
                int i8 = H0.I.f2847c;
                return new N0.g(0, intValue2 - ((int) (4294967295L & j8)));
            case 8:
                G.M m9 = (G.M) obj;
                Integer c5 = m9.c();
                if (c5 == null) {
                    return null;
                }
                int intValue3 = c5.intValue();
                long j9 = m9.f2546f;
                int i9 = H0.I.f2847c;
                return new N0.g(((int) (4294967295L & j9)) - intValue3, 0);
            case AbstractC1557c.f15654c /* 9 */:
                G.M m10 = (G.M) obj;
                Integer b5 = m10.b();
                if (b5 == null) {
                    return null;
                }
                int intValue4 = b5.intValue();
                long j10 = m10.f2546f;
                int i10 = H0.I.f2847c;
                return new N0.g(0, intValue4 - ((int) (4294967295L & j10)));
            default:
                List list = (List) obj;
                Object obj2 = list.get(1);
                C3.l.d(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                EnumC1418c0 enumC1418c0 = ((Boolean) obj2).booleanValue() ? EnumC1418c0.f14418n : EnumC1418c0.f14419o;
                Object obj3 = list.get(0);
                C3.l.d(obj3, "null cannot be cast to non-null type kotlin.Float");
                return new N0(enumC1418c0, ((Float) obj3).floatValue());
        }
    }
}

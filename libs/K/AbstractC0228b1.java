package K;

import N.AbstractC0371p0;
import N.C0372q;
import p.AbstractC1254i;
import v.AbstractC1557c;

/* renamed from: K.b1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0228b1 {

    /* renamed from: a, reason: collision with root package name */
    public static final N.V0 f3872a = new AbstractC0371p0(C0291y.f4280y);

    public static final g0.S a(int i5, C0372q c0372q) {
        C0225a1 c0225a1 = (C0225a1) c0372q.l(f3872a);
        switch (AbstractC1254i.c(i5)) {
            case 0:
                return c0225a1.f3865e;
            case 1:
                return b(c0225a1.f3865e);
            case 2:
                return c0225a1.f3861a;
            case 3:
                return b(c0225a1.f3861a);
            case 4:
                return B.e.f338a;
            case AbstractC1557c.f15657f /* 5 */:
                return c0225a1.f3864d;
            case AbstractC1557c.f15655d /* 6 */:
                B.d dVar = c0225a1.f3864d;
                float f5 = (float) 0.0d;
                return B.d.a(dVar, new B.b(f5), null, new B.b(f5), 6);
            case 7:
                return b(c0225a1.f3864d);
            case 8:
                return c0225a1.f3863c;
            case AbstractC1557c.f15654c /* 9 */:
                return g0.L.f9599a;
            case AbstractC1557c.f15656e /* 10 */:
                return c0225a1.f3862b;
            default:
                throw new RuntimeException();
        }
    }

    public static final B.d b(B.d dVar) {
        float f5 = (float) 0.0d;
        return B.d.a(dVar, null, new B.b(f5), new B.b(f5), 3);
    }
}

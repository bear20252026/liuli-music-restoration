package C;

import g0.AbstractC0739p;
import m.AbstractC1004i;
import m.C1011p;
import p.AbstractC1232A;

/* loaded from: classes.dex */
public abstract class w0 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f1068a;

    static {
        C1011p c1011p = AbstractC1004i.f11570a;
        C1011p c1011p2 = new C1011p();
        p.K k5 = new p.K(Float.valueOf(1.0f), AbstractC1232A.f13176b);
        k5.f13247c = 0;
        c1011p2.i(0, k5);
        p.K k6 = new p.K(Float.valueOf(1.0f), AbstractC1232A.f13176b);
        k6.f13247c = 0;
        c1011p2.i(499, k6);
        p.K k7 = new p.K(Float.valueOf(0.0f), AbstractC1232A.f13176b);
        k7.f13247c = 0;
        c1011p2.i(500, k7);
        p.K k8 = new p.K(Float.valueOf(0.0f), AbstractC1232A.f13176b);
        k8.f13247c = 0;
        c1011p2.i(999, k8);
        f1068a = 2;
    }

    public static final Z.o a(C0081j0 c0081j0, N0.y yVar, N0.s sVar, AbstractC0739p abstractC0739p, boolean z4) {
        Z.l lVar = Z.l.f7932b;
        return z4 ? Z.a.b(lVar, new v0(abstractC0739p, c0081j0, yVar, sVar, 0)) : lVar;
    }
}

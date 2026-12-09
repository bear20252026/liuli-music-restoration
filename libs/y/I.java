package y;

import N3.AbstractC0419y;
import s.EnumC1418c0;
import s3.C1494j;

/* loaded from: classes.dex */
public abstract class I {

    /* renamed from: a, reason: collision with root package name */
    public static final float f16829a = 56;

    /* renamed from: b, reason: collision with root package name */
    public static final x f16830b;

    /* renamed from: c, reason: collision with root package name */
    public static final F f16831c;

    /* JADX WARN: Type inference failed for: r0v4, types: [y.F, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0, types: [w0.K, java.lang.Object] */
    static {
        t.l lVar = t.l.f14787a;
        ?? obj = new Object();
        AbstractC0419y.a(C1494j.f14697n);
        f16830b = new x(0, 0, 0, 0, 0, 0, lVar, obj);
        f16831c = new Object();
    }

    public static final long a(x xVar, int i5) {
        long j5 = (i5 * (xVar.f16924c + xVar.f16923b)) + (-xVar.f16927f) + xVar.f16925d;
        EnumC1418c0 enumC1418c0 = EnumC1418c0.f14419o;
        EnumC1418c0 enumC1418c02 = xVar.f16926e;
        long a5 = xVar.a();
        int i6 = (int) (enumC1418c02 == enumC1418c0 ? a5 >> 32 : a5 & 4294967295L);
        xVar.f16936o.getClass();
        return m4.d.l(j5 - (i6 - m4.d.q(0, 0, i6)));
    }
}

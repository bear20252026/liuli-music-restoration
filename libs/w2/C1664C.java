package w2;

import Q1.AbstractC0430b;
import Q1.I;
import java.util.List;
import u1.C1529p;
import u1.C1530q;
import u1.M;

/* renamed from: w2.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1664C {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16184a;

    /* renamed from: b, reason: collision with root package name */
    public final List f16185b;

    /* renamed from: c, reason: collision with root package name */
    public final I[] f16186c;

    public C1664C(int i5, List list) {
        this.f16184a = i5;
        switch (i5) {
            case 1:
                this.f16185b = list;
                this.f16186c = new I[list.size()];
                return;
            default:
                this.f16185b = list;
                this.f16186c = new I[list.size()];
                return;
        }
    }

    public void a(long j5, x1.r rVar) {
        if (rVar.a() < 9) {
            return;
        }
        int g5 = rVar.g();
        int g6 = rVar.g();
        int u4 = rVar.u();
        if (g5 == 434 && g6 == 1195456820 && u4 == 3) {
            AbstractC0430b.e(j5, rVar, this.f16186c);
        }
    }

    public final void b(Q1.q qVar, C1668G c1668g) {
        switch (this.f16184a) {
            case 0:
                int i5 = 0;
                while (true) {
                    I[] iArr = this.f16186c;
                    if (i5 >= iArr.length) {
                        return;
                    }
                    c1668g.a();
                    c1668g.b();
                    I z4 = qVar.z(c1668g.f16219d, 3);
                    C1530q c1530q = (C1530q) this.f16185b.get(i5);
                    String str = c1530q.f15478n;
                    x1.c.c("Invalid closed caption MIME type provided: " + str, "application/cea-608".equals(str) || "application/cea-708".equals(str));
                    String str2 = c1530q.f15465a;
                    if (str2 == null) {
                        c1668g.b();
                        str2 = c1668g.f16220e;
                    }
                    C1529p c1529p = new C1529p();
                    c1529p.f15394a = str2;
                    c1529p.f15406m = M.i(str);
                    c1529p.f15398e = c1530q.f15469e;
                    c1529p.f15397d = c1530q.f15468d;
                    c1529p.f15391F = c1530q.f15461G;
                    c1529p.f15409p = c1530q.f15481q;
                    z4.d(new C1530q(c1529p));
                    iArr[i5] = z4;
                    i5++;
                }
                break;
            default:
                int i6 = 0;
                while (true) {
                    I[] iArr2 = this.f16186c;
                    if (i6 >= iArr2.length) {
                        return;
                    }
                    c1668g.a();
                    c1668g.b();
                    I z5 = qVar.z(c1668g.f16219d, 3);
                    C1530q c1530q2 = (C1530q) this.f16185b.get(i6);
                    String str3 = c1530q2.f15478n;
                    x1.c.c("Invalid closed caption MIME type provided: " + str3, "application/cea-608".equals(str3) || "application/cea-708".equals(str3));
                    C1529p c1529p2 = new C1529p();
                    c1668g.b();
                    c1529p2.f15394a = c1668g.f16220e;
                    c1529p2.f15406m = M.i(str3);
                    c1529p2.f15398e = c1530q2.f15469e;
                    c1529p2.f15397d = c1530q2.f15468d;
                    c1529p2.f15391F = c1530q2.f15461G;
                    c1529p2.f15409p = c1530q2.f15481q;
                    z5.d(new C1530q(c1529p2));
                    iArr2[i6] = z5;
                    i6++;
                }
                break;
        }
    }
}

package E1;

import K1.A;
import c3.AbstractC0582K;
import c3.f0;
import d.F;
import java.util.HashMap;
import java.util.List;
import n2.C1146a;
import n2.o;
import x1.r;
import z2.B0;
import z2.C1912s0;
import z2.InterfaceC1906p;
import z2.T;
import z2.V;
import z2.f1;
import z2.h1;
import z2.i1;
import z2.r1;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements x1.k, x1.e, T, f1, h1 {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f1919n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f1920o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f1921p;

    public /* synthetic */ e(int i5, long j5, Object obj) {
        this.f1921p = obj;
        this.f1920o = i5;
        this.f1919n = j5;
    }

    @Override // z2.f1
    public void a(r1 r1Var, C1912s0 c1912s0) {
        r1Var.D0(this.f1919n, ((i1) this.f1921p).s1(c1912s0, r1Var, this.f1920o));
    }

    @Override // x1.e
    public void b(Object obj) {
        C1146a c1146a = (C1146a) obj;
        o oVar = (o) this.f1921p;
        x1.c.j(oVar.f12758i);
        AbstractC0582K abstractC0582K = c1146a.f12718a;
        oVar.f12752c.getClass();
        byte[] s5 = F.s(c1146a.f12720c, abstractC0582K);
        r rVar = oVar.f12753d;
        rVar.getClass();
        rVar.E(s5, s5.length);
        oVar.f12750a.c(rVar, s5.length, 0);
        long j5 = c1146a.f12719b;
        long j6 = this.f1919n;
        if (j5 == -9223372036854775807L) {
            x1.c.i(oVar.f12758i.f15483s == Long.MAX_VALUE);
        } else {
            long j7 = oVar.f12758i.f15483s;
            j6 = j7 == Long.MAX_VALUE ? j6 + j5 : j5 + j7;
        }
        oVar.f12750a.b(j6, this.f1920o, s5.length, 0, null);
    }

    @Override // z2.T
    public void d(InterfaceC1906p interfaceC1906p, int i5) {
        interfaceC1906p.E0(((V) this.f1921p).f17914c, i5, this.f1920o, this.f1919n);
    }

    @Override // z2.h1
    public Object f(B0 b02, C1912s0 c1912s0, int i5) {
        int i6 = this.f1920o;
        return b02.q(c1912s0, (f0) ((List) this.f1921p), i6 == -1 ? b02.f17759s.Y() : i6, i6 == -1 ? b02.f17759s.I0() : this.f1919n);
    }

    @Override // x1.k
    public void invoke(Object obj) {
        j jVar = (j) obj;
        jVar.getClass();
        a aVar = (a) this.f1921p;
        A a5 = aVar.f1906d;
        if (a5 != null) {
            String c5 = jVar.f1948b.c(aVar.f1904b, a5);
            HashMap hashMap = jVar.f1954h;
            Long l5 = (Long) hashMap.get(c5);
            HashMap hashMap2 = jVar.f1953g;
            Long l6 = (Long) hashMap2.get(c5);
            hashMap.put(c5, Long.valueOf((l5 == null ? 0L : l5.longValue()) + this.f1919n));
            hashMap2.put(c5, Long.valueOf((l6 != null ? l6.longValue() : 0L) + this.f1920o));
        }
    }

    public /* synthetic */ e(a aVar, int i5, long j5, long j6) {
        this.f1921p = aVar;
        this.f1920o = i5;
        this.f1919n = j5;
    }

    public /* synthetic */ e(o oVar, long j5, int i5) {
        this.f1921p = oVar;
        this.f1919n = j5;
        this.f1920o = i5;
    }
}

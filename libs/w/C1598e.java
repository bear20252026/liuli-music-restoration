package w;

import N.C0351f0;
import q.n0;
import s.EnumC1418c0;
import s.InterfaceC1461y0;
import s3.InterfaceC1488d;
import w0.InterfaceC1617K;
import y.C;
import y.C1739d;
import y.D;
import y.I;

/* renamed from: w.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1598e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15855a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f15856b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1461y0 f15857c;

    public /* synthetic */ C1598e(InterfaceC1461y0 interfaceC1461y0, boolean z4, int i5) {
        this.f15855a = i5;
        this.f15857c = interfaceC1461y0;
        this.f15856b = z4;
    }

    public final F0.b a() {
        switch (this.f15855a) {
            case 0:
                return this.f15856b ? new F0.b(-1, 1) : new F0.b(1, -1);
            default:
                boolean z4 = this.f15856b;
                D d5 = (D) this.f15857c;
                return z4 ? new F0.b(d5.l(), 1) : new F0.b(1, d5.l());
        }
    }

    public final int b() {
        switch (this.f15855a) {
            case 0:
                x xVar = (x) this.f15857c;
                return (-xVar.g().f15928k) + xVar.g().f15932o;
            default:
                D d5 = (D) this.f15857c;
                return (-d5.k().f16927f) + d5.k().f16925d;
        }
    }

    public final float c() {
        switch (this.f15855a) {
            case 0:
                x xVar = (x) this.f15857c;
                int j5 = ((C0351f0) xVar.f15973d.f3253b).j();
                int j6 = ((C0351f0) xVar.f15973d.f3254c).j();
                return xVar.c() ? (j5 * 500) + j6 + 100 : (j5 * 500) + j6;
            default:
                D d5 = (D) this.f15857c;
                return (float) I.a(d5.k(), d5.l());
        }
    }

    public final float d() {
        switch (this.f15855a) {
            case 0:
                x xVar = (x) this.f15857c;
                return (((C0351f0) xVar.f15973d.f3253b).j() * 500) + ((C0351f0) xVar.f15973d.f3254c).j();
            default:
                D d5 = (D) this.f15857c;
                return (float) (E3.a.h0(d5.f16795c.a() * d5.n()) + (d5.j() * d5.n()));
        }
    }

    public final int e() {
        long d5;
        switch (this.f15855a) {
            case 0:
                x xVar = (x) this.f15857c;
                if (xVar.g().f15931n == EnumC1418c0.f14418n) {
                    InterfaceC1617K interfaceC1617K = xVar.g().f15934q;
                    d5 = q0.c.d(interfaceC1617K.l(), interfaceC1617K.d()) & 4294967295L;
                } else {
                    InterfaceC1617K interfaceC1617K2 = xVar.g().f15934q;
                    d5 = q0.c.d(interfaceC1617K2.l(), interfaceC1617K2.d()) >> 32;
                }
                return (int) d5;
            default:
                D d6 = (D) this.f15857c;
                return (int) (d6.k().f16926e == EnumC1418c0.f14418n ? d6.k().a() & 4294967295L : d6.k().a() >> 32);
        }
    }

    public final Object f(int i5, InterfaceC1488d interfaceC1488d) {
        switch (this.f15855a) {
            case 0:
                Object i6 = x.i((x) this.f15857c, i5, interfaceC1488d);
                return i6 == t3.a.f14864n ? i6 : o3.z.f13166a;
            default:
                D d5 = (D) this.f15857c;
                d5.getClass();
                Object d6 = d5.d(n0.f13843n, new C((C1739d) d5, 0.0f, i5, null), interfaceC1488d);
                t3.a aVar = t3.a.f14864n;
                o3.z zVar = o3.z.f13166a;
                if (d6 != aVar) {
                    d6 = zVar;
                }
                return d6 == aVar ? d6 : zVar;
        }
    }
}

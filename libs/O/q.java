package O;

import G.C0185n;
import N.A0;
import N.C0344c;
import N.C0374r0;
import N.C0379u;
import N.G0;
import N.InterfaceC0348e;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class q extends G {

    /* renamed from: e, reason: collision with root package name */
    public static final q f6170e;

    /* renamed from: g, reason: collision with root package name */
    public static final q f6172g;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f6173c;

    /* renamed from: d, reason: collision with root package name */
    public static final q f6169d = new q(1, 2, 0);

    /* renamed from: f, reason: collision with root package name */
    public static final q f6171f = new q(1, 2, 2);

    static {
        int i5 = 1;
        f6170e = new q(i5, i5, 1);
        int i6 = 1;
        f6172g = new q(i6, i6, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(int i5, int i6, int i7) {
        super(i5, i6);
        this.f6173c = i7;
    }

    @Override // O.G
    public final void a(C0185n c0185n, InterfaceC0348e interfaceC0348e, G0 g02, C0379u c0379u) {
        int i5;
        int i6;
        switch (this.f6173c) {
            case 0:
                Object a5 = ((B3.a) c0185n.f(0)).a();
                C0344c c0344c = (C0344c) c0185n.f(1);
                int e5 = c0185n.e(0);
                C3.l.d(interfaceC0348e, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
                c0344c.getClass();
                g02.Q(g02.c(c0344c), a5);
                interfaceC0348e.c(e5, a5);
                interfaceC0348e.b(a5);
                return;
            case 1:
                C0344c c0344c2 = (C0344c) c0185n.f(0);
                int e6 = c0185n.e(0);
                interfaceC0348e.h();
                c0344c2.getClass();
                interfaceC0348e.a(e6, g02.y(g02.c(c0344c2)));
                return;
            case 2:
                Object f5 = c0185n.f(0);
                C0344c c0344c3 = (C0344c) c0185n.f(1);
                int e7 = c0185n.e(0);
                if (f5 instanceof A0) {
                    ((ArrayList) c0379u.f5730c).add(((A0) f5).f5459a);
                }
                int c5 = g02.c(c0344c3);
                int g5 = g02.g(g02.I(c5, e7));
                Object[] objArr = g02.f5509c;
                Object obj = objArr[g5];
                objArr[g5] = f5;
                if (!(obj instanceof A0)) {
                    if (obj instanceof C0374r0) {
                        ((C0374r0) obj).d();
                        return;
                    }
                    return;
                }
                int o5 = g02.o() - g02.I(c5, e7);
                A0 a02 = (A0) obj;
                C0344c c0344c4 = a02.f5460b;
                if (c0344c4 == null || !c0344c4.a()) {
                    i5 = -1;
                    i6 = -1;
                } else {
                    i5 = g02.c(c0344c4);
                    i6 = g02.o() - g02.f(g02.f5508b, g02.p(g02.q(i5) + i5));
                }
                c0379u.h(a02.f5459a, o5, i5, i6);
                return;
            default:
                Object f6 = c0185n.f(0);
                int e8 = c0185n.e(0);
                if (f6 instanceof A0) {
                    ((ArrayList) c0379u.f5730c).add(((A0) f6).f5459a);
                }
                int g6 = g02.g(g02.I(g02.f5526t, e8));
                Object[] objArr2 = g02.f5509c;
                Object obj2 = objArr2[g6];
                objArr2[g6] = f6;
                if (obj2 instanceof A0) {
                    c0379u.h(((A0) obj2).f5459a, g02.o() - g02.I(g02.f5526t, e8), -1, -1);
                    return;
                } else {
                    if (obj2 instanceof C0374r0) {
                        ((C0374r0) obj2).d();
                        return;
                    }
                    return;
                }
        }
    }

    @Override // O.G
    public final String b(int i5) {
        switch (this.f6173c) {
            case 0:
                return q0.c.p(i5, 0) ? "insertIndex" : super.b(i5);
            case 1:
                return q0.c.p(i5, 0) ? "insertIndex" : super.b(i5);
            case 2:
                return q0.c.p(i5, 0) ? "groupSlotIndex" : super.b(i5);
            default:
                return q0.c.p(i5, 0) ? "groupSlotIndex" : super.b(i5);
        }
    }

    @Override // O.G
    public final String c(int i5) {
        switch (this.f6173c) {
            case 0:
                return E3.a.N(i5, 0) ? "factory" : E3.a.N(i5, 1) ? "groupAnchor" : super.c(i5);
            case 1:
                return E3.a.N(i5, 0) ? "groupAnchor" : super.c(i5);
            case 2:
                return E3.a.N(i5, 0) ? "value" : E3.a.N(i5, 1) ? "anchor" : super.c(i5);
            default:
                return E3.a.N(i5, 0) ? "value" : super.c(i5);
        }
    }
}

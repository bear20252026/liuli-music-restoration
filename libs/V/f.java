package V;

import C3.l;
import N.C0364m;
import N.C0372q;
import N.C0374r0;
import N.C0381v;
import java.util.ArrayList;
import o3.InterfaceC1230e;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final e f7330a = new e(0, new long[0], new Object[0]);

    public static final int a(int i5, int i6) {
        return i5 << (((i6 % 10) * 3) + 1);
    }

    public static final a b(int i5, InterfaceC1230e interfaceC1230e, C0372q c0372q) {
        Object N4 = c0372q.N();
        if (N4 == C0364m.f5651a) {
            N4 = new a(i5, interfaceC1230e, true);
            c0372q.h0(N4);
        }
        a aVar = (a) N4;
        if (!l.a(aVar.f7321p, interfaceC1230e)) {
            boolean z4 = aVar.f7321p == null;
            aVar.f7321p = interfaceC1230e;
            if (!z4 && aVar.f7320o) {
                C0374r0 c0374r0 = aVar.f7322q;
                if (c0374r0 != null) {
                    C0381v c0381v = c0374r0.f5713b;
                    if (c0381v != null) {
                        c0381v.q(c0374r0, null);
                    }
                    aVar.f7322q = null;
                }
                ArrayList arrayList = aVar.f7323r;
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        C0374r0 c0374r02 = (C0374r0) arrayList.get(i6);
                        C0381v c0381v2 = c0374r02.f5713b;
                        if (c0381v2 != null) {
                            c0381v2.q(c0374r02, null);
                        }
                    }
                    arrayList.clear();
                }
            }
        }
        return aVar;
    }

    public static final boolean c(C0374r0 c0374r0, C0374r0 c0374r02) {
        return c0374r0 == null || ((c0374r0 instanceof C0374r0) && (!c0374r0.b() || c0374r0.equals(c0374r02) || l.a(c0374r0.f5714c, c0374r02.f5714c)));
    }
}

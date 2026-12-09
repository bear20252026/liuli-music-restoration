package K2;

import N.C0346d;
import N.V;
import b4.A;
import b4.D;
import b4.s;
import b4.v;
import e4.w;
import e4.x;
import i3.ServiceLocator;
import j3.C0850A;
import java.util.ArrayList;
import l3.w0;
import o3.z;
import v.AbstractC1557c;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements B3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f4635n;

    public /* synthetic */ e(int i5) {
        this.f4635n = i5;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f4635n) {
            case 0:
                return new x(new w());
            case 1:
                return null;
            case 2:
                return D.f8692b;
            case 3:
                return v.f8750b;
            case 4:
                return s.f8748b;
            case AbstractC1557c.f15657f /* 5 */:
                return A.f8690b;
            case AbstractC1557c.f15655d /* 6 */:
                return b4.h.f8706b;
            case 7:
                return new T0.e(0);
            case 8:
                ServiceLocator.h().r();
                return z.f13166a;
            case AbstractC1557c.f15654c /* 9 */:
                ServiceLocator.h().r();
                return z.f13166a;
            case AbstractC1557c.f15656e /* 10 */:
                return z.f13166a;
            case 11:
                ServiceLocator.h().l();
                return z.f13166a;
            case 12:
                ServiceLocator.h().r();
                return z.f13166a;
            case 13:
                ServiceLocator.h().i();
                return z.f13166a;
            case 14:
                throw new IllegalStateException("UiState not provided".toString());
            case 15:
                ArrayList arrayList = new ArrayList(10);
                for (int i5 = 0; i5 < 10; i5++) {
                    arrayList.add(Float.valueOf(0.0f));
                }
                w0.j(true, "custom", arrayList, 0.0f);
                return z.f13166a;
            case 16:
                ServiceLocator.h().f();
                return z.f13166a;
            case 17:
                C0850A c0850a = ServiceLocator.h().f10490b;
                c0850a.f10389f.stop();
                c0850a.f10389f.E();
                return z.f13166a;
            case 18:
                ServiceLocator.h().e();
                return z.f13166a;
            case 19:
                ServiceLocator.c().clearFinished();
                return z.f13166a;
            case 20:
                ServiceLocator.h().f();
                return z.f13166a;
            case 21:
                ServiceLocator.h().l();
                return z.f13166a;
            case 22:
                ServiceLocator.h().r();
                return z.f13166a;
            case 23:
                ServiceLocator.h().i();
                return z.f13166a;
            case 24:
                return C0346d.Q(Boolean.FALSE, V.f5595s);
            case 25:
                return C0346d.Q(Boolean.FALSE, V.f5595s);
            case 26:
                return C0346d.Q(Boolean.FALSE, V.f5595s);
            case 27:
                return C0346d.Q(Boolean.FALSE, V.f5595s);
            case 28:
                return C0346d.Q(Boolean.FALSE, V.f5595s);
            default:
                return z.f13166a;
        }
    }
}

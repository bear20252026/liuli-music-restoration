package R3;

import N3.AbstractC0419y;
import N3.EnumC0418x;
import N3.InterfaceC0417w;
import Q3.InterfaceC0444e;
import java.util.ArrayList;
import p3.AbstractC1306n;
import s3.C1494j;
import s3.InterfaceC1488d;
import s3.InterfaceC1493i;

/* loaded from: classes.dex */
public abstract class g implements v {

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC1493i f6968n;

    /* renamed from: o, reason: collision with root package name */
    public final int f6969o;

    /* renamed from: p, reason: collision with root package name */
    public final P3.a f6970p;

    public g(InterfaceC1493i interfaceC1493i, int i5, P3.a aVar) {
        this.f6968n = interfaceC1493i;
        this.f6969o = i5;
        this.f6970p = aVar;
    }

    @Override // R3.v
    public final InterfaceC0444e b(InterfaceC1493i interfaceC1493i, int i5, P3.a aVar) {
        InterfaceC1493i interfaceC1493i2 = this.f6968n;
        InterfaceC1493i g5 = interfaceC1493i.g(interfaceC1493i2);
        P3.a aVar2 = P3.a.f6448n;
        P3.a aVar3 = this.f6970p;
        int i6 = this.f6969o;
        if (aVar == aVar2) {
            if (i6 != -3) {
                if (i5 != -3) {
                    if (i6 != -2) {
                        if (i5 != -2) {
                            i5 += i6;
                            if (i5 < 0) {
                                i5 = Integer.MAX_VALUE;
                            }
                        }
                    }
                }
                i5 = i6;
            }
            aVar = aVar3;
        }
        return (C3.l.a(g5, interfaceC1493i2) && i5 == i6 && aVar == aVar3) ? this : g(g5, i5, aVar);
    }

    public String c() {
        return null;
    }

    public abstract Object e(P3.t tVar, InterfaceC1488d interfaceC1488d);

    public abstract g g(InterfaceC1493i interfaceC1493i, int i5, P3.a aVar);

    public InterfaceC0444e h() {
        return null;
    }

    public P3.v i(InterfaceC0417w interfaceC0417w) {
        int i5 = this.f6969o;
        if (i5 == -3) {
            i5 = -2;
        }
        EnumC0418x enumC0418x = EnumC0418x.f6108p;
        B3.e fVar = new f(this, null);
        P3.s sVar = new P3.s(AbstractC0419y.t(interfaceC0417w, this.f6968n), q0.c.a(i5, 4, this.f6970p));
        sVar.k0(enumC0418x, sVar, fVar);
        return sVar;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String c5 = c();
        if (c5 != null) {
            arrayList.add(c5);
        }
        C1494j c1494j = C1494j.f14697n;
        InterfaceC1493i interfaceC1493i = this.f6968n;
        if (interfaceC1493i != c1494j) {
            arrayList.add("context=" + interfaceC1493i);
        }
        int i5 = this.f6969o;
        if (i5 != -3) {
            arrayList.add("capacity=" + i5);
        }
        P3.a aVar = P3.a.f6448n;
        P3.a aVar2 = this.f6970p;
        if (aVar2 != aVar) {
            arrayList.add("onBufferOverflow=" + aVar2);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('[');
        return B1.s.k(sb, AbstractC1306n.s0(arrayList, ", ", null, null, null, 62), ']');
    }
}

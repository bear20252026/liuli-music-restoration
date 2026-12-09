package k3;

import N.C0349e0;
import N.V0;
import N3.C0414t;
import N3.InterfaceC0406k;
import s3.InterfaceC1491g;
import s3.InterfaceC1492h;

/* renamed from: k3.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0932v implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f10941n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f10942o;

    public /* synthetic */ C0932v(int i5, Object obj) {
        this.f10941n = i5;
        this.f10942o = obj;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        int i5;
        o3.z zVar = o3.z.f13166a;
        Object obj3 = this.f10942o;
        switch (this.f10941n) {
            case 0:
                float floatValue = ((Float) obj2).floatValue();
                V0 v0 = MainScreen.f10702a;
                C0349e0 c0349e0 = (C0349e0) obj3;
                c0349e0.k(m4.d.p(c0349e0.j() + floatValue, -260.0f, 260.0f));
                return zVar;
            case 1:
                C0349e0 c0349e02 = (C0349e0) obj3;
                c0349e02.k(m4.d.k(c0349e02.j() + ((Float) obj2).floatValue(), 0.0f));
                return zVar;
            default:
                int intValue = ((Integer) obj).intValue();
                InterfaceC1491g interfaceC1491g = (InterfaceC1491g) obj2;
                InterfaceC1492h key = interfaceC1491g.getKey();
                InterfaceC1491g i6 = ((R3.y) obj3).f7014o.i(key);
                if (key != C0414t.f6098o) {
                    i5 = interfaceC1491g != i6 ? Integer.MIN_VALUE : intValue + 1;
                } else {
                    N3.Y y2 = (N3.Y) i6;
                    N3.Y y4 = (N3.Y) interfaceC1491g;
                    while (true) {
                        N3.Y y5 = null;
                        if (y4 == null) {
                            y4 = null;
                        } else if (y4 != y2 && (y4 instanceof S3.q)) {
                            InterfaceC0406k interfaceC0406k = (InterfaceC0406k) N3.f0.f6065o.get((S3.q) y4);
                            if (interfaceC0406k != null) {
                                y5 = interfaceC0406k.getParent();
                            }
                            y4 = y5;
                        }
                    }
                    if (y4 != y2) {
                        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + y4 + ", expected child of " + y2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                    }
                    if (y2 != null) {
                        intValue++;
                    }
                    i5 = intValue;
                }
                return Integer.valueOf(i5);
        }
    }
}

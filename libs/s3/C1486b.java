package s3;

import C3.l;
import C3.m;

/* renamed from: s3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1486b extends m implements B3.e {

    /* renamed from: p, reason: collision with root package name */
    public static final C1486b f14690p = new C1486b(2, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final C1486b f14691q = new C1486b(2, 1);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f14692o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1486b(int i5, int i6) {
        super(i5);
        this.f14692o = i6;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        C1487c c1487c;
        switch (this.f14692o) {
            case 0:
                String str = (String) obj;
                InterfaceC1491g interfaceC1491g = (InterfaceC1491g) obj2;
                l.f(str, "acc");
                l.f(interfaceC1491g, "element");
                if (str.length() == 0) {
                    return interfaceC1491g.toString();
                }
                return str + ", " + interfaceC1491g;
            default:
                InterfaceC1493i interfaceC1493i = (InterfaceC1493i) obj;
                InterfaceC1491g interfaceC1491g2 = (InterfaceC1491g) obj2;
                l.f(interfaceC1493i, "acc");
                l.f(interfaceC1491g2, "element");
                InterfaceC1493i q5 = interfaceC1493i.q(interfaceC1491g2.getKey());
                C1494j c1494j = C1494j.f14697n;
                if (q5 == c1494j) {
                    return interfaceC1491g2;
                }
                C1489e c1489e = C1489e.f14695n;
                InterfaceC1490f interfaceC1490f = (InterfaceC1490f) q5.i(c1489e);
                if (interfaceC1490f == null) {
                    c1487c = new C1487c(interfaceC1491g2, q5);
                } else {
                    InterfaceC1493i q6 = q5.q(c1489e);
                    if (q6 == c1494j) {
                        return new C1487c(interfaceC1490f, interfaceC1491g2);
                    }
                    c1487c = new C1487c(interfaceC1490f, new C1487c(interfaceC1491g2, q6));
                }
                return c1487c;
        }
    }
}

package x;

import C.C0090o;
import java.util.LinkedHashMap;

/* renamed from: x.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1723x {

    /* renamed from: a, reason: collision with root package name */
    public final W.c f16644a;

    /* renamed from: b, reason: collision with root package name */
    public final B3.a f16645b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f16646c = new LinkedHashMap();

    public C1723x(W.c cVar, C0090o c0090o) {
        this.f16644a = cVar;
        this.f16645b = c0090o;
    }

    public final B3.e a(Object obj, int i5, Object obj2) {
        V.a aVar;
        LinkedHashMap linkedHashMap = this.f16646c;
        C1722w c1722w = (C1722w) linkedHashMap.get(obj);
        if (c1722w != null && c1722w.f16641c == i5 && C3.l.a(c1722w.f16640b, obj2)) {
            B3.e eVar = c1722w.f16642d;
            if (eVar != null) {
                return eVar;
            }
            aVar = new V.a(1403994769, new C2.l(c1722w.f16643e, 12, c1722w), true);
            c1722w.f16642d = aVar;
        } else {
            C1722w c1722w2 = new C1722w(this, i5, obj, obj2);
            linkedHashMap.put(obj, c1722w2);
            B3.e eVar2 = c1722w2.f16642d;
            if (eVar2 != null) {
                return eVar2;
            }
            aVar = new V.a(1403994769, new C2.l(this, 12, c1722w2), true);
            c1722w2.f16642d = aVar;
        }
        return aVar;
    }

    public final Object b(Object obj) {
        if (obj == null) {
            return null;
        }
        C1722w c1722w = (C1722w) this.f16646c.get(obj);
        if (c1722w != null) {
            return c1722w.f16640b;
        }
        InterfaceC1725z interfaceC1725z = (InterfaceC1725z) this.f16645b.a();
        int c5 = interfaceC1725z.c(obj);
        if (c5 != -1) {
            return interfaceC1725z.d(c5);
        }
        return null;
    }
}

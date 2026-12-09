package a4;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p3.AbstractC1288B;

/* loaded from: classes.dex */
public final class H extends AbstractC0481a {

    /* renamed from: a, reason: collision with root package name */
    public final W3.a f8070a = f0.f8120a;

    /* renamed from: b, reason: collision with root package name */
    public final W3.a f8071b;

    /* renamed from: c, reason: collision with root package name */
    public final G f8072c;

    public H(W3.a aVar) {
        this.f8071b = aVar;
        this.f8072c = new G(f0.f8121b, aVar.getDescriptor());
    }

    @Override // a4.AbstractC0481a
    public final Object a() {
        return new LinkedHashMap();
    }

    @Override // a4.AbstractC0481a
    public final int b(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
        C3.l.f(linkedHashMap, "<this>");
        return linkedHashMap.size() * 2;
    }

    @Override // a4.AbstractC0481a
    public final Iterator c(Object obj) {
        Map map = (Map) obj;
        C3.l.f(map, "<this>");
        return map.entrySet().iterator();
    }

    @Override // a4.AbstractC0481a
    public final int d(Object obj) {
        Map map = (Map) obj;
        C3.l.f(map, "<this>");
        return map.size();
    }

    @Override // a4.AbstractC0481a
    public final Object g(Object obj) {
        C3.l.f(null, "<this>");
        return new LinkedHashMap((Map) null);
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return this.f8072c;
    }

    @Override // a4.AbstractC0481a
    public final Object h(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
        C3.l.f(linkedHashMap, "<this>");
        return linkedHashMap;
    }

    @Override // a4.AbstractC0481a
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public final void f(Z3.a aVar, int i5, Map map, boolean z4) {
        int i6;
        C3.l.f(map, "builder");
        G g5 = this.f8072c;
        Object r5 = aVar.r(g5, i5, this.f8070a, null);
        if (z4) {
            i6 = aVar.t(g5);
            if (i6 != i5 + 1) {
                throw new IllegalArgumentException(B1.s.e(i5, i6, "Value must follow key in a map, index for key: ", ", returned index for value: ").toString());
            }
        } else {
            i6 = i5 + 1;
        }
        boolean containsKey = map.containsKey(r5);
        W3.a aVar2 = this.f8071b;
        map.put(r5, (!containsKey || (aVar2.getDescriptor().c() instanceof Y3.f)) ? aVar.r(g5, i6, aVar2, null) : aVar.r(g5, i6, aVar2, AbstractC1288B.E(r5, map)));
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, Object obj) {
        C3.l.f(dVar, "encoder");
        d(obj);
        G g5 = this.f8072c;
        C3.l.f(g5, "descriptor");
        Z3.b c5 = ((J2.a) dVar).c(g5);
        Iterator c6 = c(obj);
        int i5 = 0;
        while (c6.hasNext()) {
            Map.Entry entry = (Map.Entry) c6.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i6 = i5 + 1;
            J2.a aVar = (J2.a) c5;
            aVar.Y(g5, i5, this.f8070a, key);
            i5 += 2;
            aVar.Y(g5, i6, this.f8071b, value);
        }
        c5.a(g5);
    }
}

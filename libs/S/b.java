package S;

import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class b extends a implements D3.d {

    /* renamed from: p, reason: collision with root package name */
    public final h f7021p;

    /* renamed from: q, reason: collision with root package name */
    public Object f7022q;

    public b(h hVar, Object obj, Object obj2) {
        super(obj, obj2);
        this.f7021p = hVar;
        this.f7022q = obj2;
    }

    @Override // S.a, java.util.Map.Entry
    public final Object getValue() {
        return this.f7022q;
    }

    @Override // S.a, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.f7022q;
        this.f7022q = obj;
        f fVar = (f) this.f7021p.f7042o;
        e eVar = fVar.f7035q;
        Object obj3 = this.f7019n;
        if (eVar.containsKey(obj3)) {
            boolean z4 = fVar.f7028p;
            if (!z4) {
                eVar.put(obj3, obj);
            } else {
                if (!z4) {
                    throw new NoSuchElementException();
                }
                o oVar = fVar.f7026n[fVar.f7027o];
                Object obj4 = oVar.f7053n[oVar.f7055p];
                eVar.put(obj3, obj);
                fVar.d(obj4 != null ? obj4.hashCode() : 0, eVar.f7031p, obj4, 0);
            }
            fVar.f7038t = eVar.f7033r;
        }
        return obj2;
    }
}

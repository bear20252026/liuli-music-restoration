package V;

import N.AbstractC0371p0;
import N.X0;
import S.n;

/* loaded from: classes.dex */
public final class c extends S.e {

    /* renamed from: t, reason: collision with root package name */
    public d f7325t;

    @Override // S.e, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof AbstractC0371p0) {
            return super.containsKey((AbstractC0371p0) obj);
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof X0) {
            return super.containsValue((X0) obj);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [U.b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [S.c] */
    @Override // S.e, Q.d
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final d c() {
        n nVar = this.f7031p;
        d dVar = this.f7325t;
        n nVar2 = dVar.f7024n;
        d dVar2 = dVar;
        if (nVar != nVar2) {
            this.f7030o = new Object();
            dVar2 = new S.c(this.f7031p, this.f7034s);
        }
        this.f7325t = dVar2;
        return dVar2;
    }

    @Override // S.e, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof AbstractC0371p0) {
            return (X0) super.get((AbstractC0371p0) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof AbstractC0371p0) ? obj2 : (X0) super.getOrDefault((AbstractC0371p0) obj, (X0) obj2);
    }

    @Override // S.e, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof AbstractC0371p0) {
            return (X0) super.remove((AbstractC0371p0) obj);
        }
        return null;
    }
}

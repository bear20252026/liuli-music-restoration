package V;

import N.AbstractC0371p0;
import N.InterfaceC0365m0;
import N.X0;
import S.n;

/* loaded from: classes.dex */
public final class d extends S.c implements InterfaceC0365m0 {

    /* renamed from: q, reason: collision with root package name */
    public static final d f7326q = new S.c(n.f7048e, 0);

    /* JADX WARN: Type inference failed for: r0v0, types: [V.c, S.e] */
    @Override // S.c
    /* renamed from: a */
    public final S.e f() {
        ?? eVar = new S.e(this);
        eVar.f7325t = this;
        return eVar;
    }

    @Override // S.c, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof AbstractC0371p0) {
            return super.containsKey((AbstractC0371p0) obj);
        }
        return false;
    }

    @Override // p3.AbstractC1298f, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof X0) {
            return super.containsValue((X0) obj);
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Q.d, V.c, S.e] */
    @Override // S.c, Q.e
    public final Q.d f() {
        ?? eVar = new S.e(this);
        eVar.f7325t = this;
        return eVar;
    }

    @Override // S.c, java.util.Map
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
}

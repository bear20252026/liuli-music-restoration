package S;

import I1.A;
import p3.AbstractC1298f;

/* loaded from: classes.dex */
public class c extends AbstractC1298f implements Q.e {

    /* renamed from: p, reason: collision with root package name */
    public static final c f7023p = new c(n.f7048e, 0);

    /* renamed from: n, reason: collision with root package name */
    public final n f7024n;

    /* renamed from: o, reason: collision with root package name */
    public final int f7025o;

    public c(n nVar, int i5) {
        this.f7024n = nVar;
        this.f7025o = i5;
    }

    @Override // Q.e
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public e f() {
        return new e(this);
    }

    public final c b(Object obj, T.a aVar) {
        A u4 = this.f7024n.u(obj, obj != null ? obj.hashCode() : 0, aVar, 0);
        return u4 == null ? this : new c((n) u4.f3101p, this.f7025o + u4.f3100o);
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f7024n.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.f7024n.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }
}

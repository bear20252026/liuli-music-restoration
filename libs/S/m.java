package S;

import java.util.Iterator;
import p3.AbstractC1293a;

/* loaded from: classes.dex */
public final class m extends AbstractC1293a {

    /* renamed from: n, reason: collision with root package name */
    public final c f7047n;

    public m(c cVar) {
        this.f7047n = cVar;
    }

    @Override // p3.AbstractC1293a
    public final int a() {
        c cVar = this.f7047n;
        cVar.getClass();
        return cVar.f7025o;
    }

    @Override // p3.AbstractC1293a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f7047n.containsValue(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        n nVar = this.f7047n.f7024n;
        o[] oVarArr = new o[8];
        for (int i5 = 0; i5 < 8; i5++) {
            oVarArr[i5] = new p(2);
        }
        return new d(nVar, oVarArr);
    }
}

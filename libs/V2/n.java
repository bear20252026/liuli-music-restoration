package V2;

import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import p3.AbstractC1288B;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f7483a;

    public n(int i5) {
        switch (i5) {
            case 2:
                this.f7483a = new LinkedHashMap();
                return;
            default:
                this.f7483a = new LinkedHashMap(0, 0.75f, true);
                return;
        }
    }

    public void a(C3.f fVar, B3.c cVar) {
        C3.l.f(cVar, "initializer");
        LinkedHashMap linkedHashMap = this.f7483a;
        if (!linkedHashMap.containsKey(fVar)) {
            linkedHashMap.put(fVar, new r1.e(fVar, cVar));
            return;
        }
        throw new IllegalArgumentException(("A `initializer` with the same `clazz` has already been added: " + e3.g.D(fVar) + '.').toString());
    }

    public r1.c b() {
        Collection values = this.f7483a.values();
        C3.l.f(values, "initializers");
        r1.e[] eVarArr = (r1.e[]) values.toArray(new r1.e[0]);
        return new r1.c((r1.e[]) Arrays.copyOf(eVarArr, eVarArr.length));
    }

    public n(o oVar) {
        this.f7483a = AbstractC1288B.M(oVar.f7485n);
    }
}

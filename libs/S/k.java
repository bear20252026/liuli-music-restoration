package S;

import java.util.Iterator;
import java.util.Map;
import p3.AbstractC1301i;

/* loaded from: classes.dex */
public final class k extends AbstractC1301i implements Q.c {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f7045n;

    /* renamed from: o, reason: collision with root package name */
    public final c f7046o;

    public /* synthetic */ k(c cVar, int i5) {
        this.f7045n = i5;
        this.f7046o = cVar;
    }

    @Override // p3.AbstractC1293a
    public final int a() {
        switch (this.f7045n) {
            case 0:
                c cVar = this.f7046o;
                cVar.getClass();
                return cVar.f7025o;
            default:
                c cVar2 = this.f7046o;
                cVar2.getClass();
                return cVar2.f7025o;
        }
    }

    @Override // p3.AbstractC1293a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        switch (this.f7045n) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (!(entry instanceof Map.Entry)) {
                    return false;
                }
                Object key = entry.getKey();
                c cVar = this.f7046o;
                Object obj2 = cVar.get(key);
                return obj2 != null ? obj2.equals(entry.getValue()) : entry.getValue() == null && cVar.containsKey(entry.getKey());
            default:
                return this.f7046o.containsKey(obj);
        }
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f7045n) {
            case 0:
                n nVar = this.f7046o.f7024n;
                o[] oVarArr = new o[8];
                for (int i5 = 0; i5 < 8; i5++) {
                    oVarArr[i5] = new p(0);
                }
                return new d(nVar, oVarArr);
            default:
                n nVar2 = this.f7046o.f7024n;
                o[] oVarArr2 = new o[8];
                for (int i6 = 0; i6 < 8; i6++) {
                    oVarArr2[i6] = new p(1);
                }
                return new d(nVar2, oVarArr2);
        }
    }
}

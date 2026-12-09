package S;

import java.util.Iterator;
import java.util.Map;
import p3.AbstractC1300h;

/* loaded from: classes.dex */
public final class g extends AbstractC1300h {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f7039n;

    /* renamed from: o, reason: collision with root package name */
    public final e f7040o;

    public /* synthetic */ g(int i5, e eVar) {
        this.f7039n = i5;
        this.f7040o = eVar;
    }

    @Override // p3.AbstractC1300h
    public final int a() {
        switch (this.f7039n) {
            case 0:
                e eVar = this.f7040o;
                eVar.getClass();
                return eVar.f7034s;
            default:
                e eVar2 = this.f7040o;
                eVar2.getClass();
                return eVar2.f7034s;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f7039n) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f7039n) {
            case 0:
                this.f7040o.clear();
                return;
            default:
                this.f7040o.clear();
                return;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f7039n) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (!((entry instanceof Object ? entry : null) instanceof Map.Entry)) {
                    return false;
                }
                Object key = entry.getKey();
                e eVar = this.f7040o;
                Object obj2 = eVar.get(key);
                return obj2 != null ? obj2.equals(entry.getValue()) : entry.getValue() == null && eVar.containsKey(entry.getKey());
            default:
                return this.f7040o.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f7039n) {
            case 0:
                return new h(this.f7040o);
            default:
                o[] oVarArr = new o[8];
                for (int i5 = 0; i5 < 8; i5++) {
                    oVarArr[i5] = new p(1);
                }
                return new f(this.f7040o, oVarArr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f7039n) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if ((entry instanceof Object ? entry : null) instanceof Map.Entry) {
                    return this.f7040o.remove(entry.getKey(), entry.getValue());
                }
                return false;
            default:
                e eVar = this.f7040o;
                if (!eVar.containsKey(obj)) {
                    return false;
                }
                eVar.remove(obj);
                return true;
        }
    }
}

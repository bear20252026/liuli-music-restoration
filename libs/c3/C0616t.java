package c3;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import m.C0998c;
import m.C1000e;

/* renamed from: c3.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0616t extends AbstractSet {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f8911n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Map f8912o;

    public /* synthetic */ C0616t(Map map, int i5) {
        this.f8911n = i5;
        this.f8912o = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        switch (this.f8911n) {
            case 0:
                ((C0619w) this.f8912o).clear();
                return;
            case 1:
                ((C0619w) this.f8912o).clear();
                return;
            default:
                super.clear();
                return;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        switch (this.f8911n) {
            case 0:
                C0619w c0619w = (C0619w) this.f8912o;
                Map b5 = c0619w.b();
                if (b5 != null) {
                    return b5.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int e5 = c0619w.e(entry.getKey());
                    if (e5 != -1 && m4.d.y(c0619w.l()[e5], entry.getValue())) {
                        return true;
                    }
                }
                return false;
            case 1:
                return ((C0619w) this.f8912o).containsKey(obj);
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f8911n) {
            case 0:
                C0619w c0619w = (C0619w) this.f8912o;
                Map b5 = c0619w.b();
                return b5 != null ? b5.entrySet().iterator() : new C0615s(c0619w, 1);
            case 1:
                C0619w c0619w2 = (C0619w) this.f8912o;
                Map b6 = c0619w2.b();
                return b6 != null ? b6.keySet().iterator() : new C0615s(c0619w2, 0);
            default:
                return new C0998c((C1000e) this.f8912o);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        switch (this.f8911n) {
            case 0:
                C0619w c0619w = (C0619w) this.f8912o;
                Map b5 = c0619w.b();
                if (b5 != null) {
                    return b5.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!c0619w.h()) {
                        int d5 = c0619w.d();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = c0619w.f8922n;
                        Objects.requireNonNull(obj2);
                        int r5 = AbstractC0614r.r(key, value, d5, obj2, c0619w.j(), c0619w.k(), c0619w.l());
                        if (r5 != -1) {
                            c0619w.g(r5, d5);
                            c0619w.f8927s--;
                            c0619w.f8926r += 32;
                            return true;
                        }
                    }
                }
                return false;
            case 1:
                C0619w c0619w2 = (C0619w) this.f8912o;
                Map b6 = c0619w2.b();
                return b6 != null ? b6.keySet().remove(obj) : c0619w2.i(obj) != C0619w.f8921w;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f8911n) {
            case 0:
                return ((C0619w) this.f8912o).size();
            case 1:
                return ((C0619w) this.f8912o).size();
            default:
                return ((C1000e) this.f8912o).f11544p;
        }
    }
}

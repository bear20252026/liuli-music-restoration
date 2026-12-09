package q3;

import C3.l;
import java.util.Map;

/* renamed from: q3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1364d implements Map.Entry, D3.d {

    /* renamed from: n, reason: collision with root package name */
    public final C1365e f13979n;

    /* renamed from: o, reason: collision with root package name */
    public final int f13980o;

    public C1364d(C1365e c1365e, int i5) {
        l.f(c1365e, "map");
        this.f13979n = c1365e;
        this.f13980o = i5;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (l.a(entry.getKey(), getKey()) && l.a(entry.getValue(), getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f13979n.f13982n[this.f13980o];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        Object[] objArr = this.f13979n.f13983o;
        l.c(objArr);
        return objArr[this.f13980o];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        int hashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return hashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        C1365e c1365e = this.f13979n;
        c1365e.b();
        Object[] objArr = c1365e.f13983o;
        if (objArr == null) {
            int length = c1365e.f13982n.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.".toString());
            }
            objArr = new Object[length];
            c1365e.f13983o = objArr;
        }
        int i5 = this.f13980o;
        Object obj2 = objArr[i5];
        objArr[i5] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}

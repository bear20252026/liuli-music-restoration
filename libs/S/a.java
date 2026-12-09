package S;

import java.util.Map;

/* loaded from: classes.dex */
public class a implements Map.Entry, D3.a {

    /* renamed from: n, reason: collision with root package name */
    public final Object f7019n;

    /* renamed from: o, reason: collision with root package name */
    public final Object f7020o;

    public a(Object obj, Object obj2) {
        this.f7019n = obj;
        this.f7020o = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        Map.Entry entry = obj instanceof Map.Entry ? (Map.Entry) obj : null;
        return entry != null && C3.l.a(entry.getKey(), this.f7019n) && C3.l.a(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f7019n;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.f7020o;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f7019n;
        int hashCode = obj != null ? obj.hashCode() : 0;
        Object value = getValue();
        return (value != null ? value.hashCode() : 0) ^ hashCode;
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f7019n);
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}

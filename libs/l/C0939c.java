package l;

import java.util.Map;

/* renamed from: l.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0939c implements Map.Entry {

    /* renamed from: n, reason: collision with root package name */
    public final Object f11003n;

    /* renamed from: o, reason: collision with root package name */
    public final Object f11004o;

    /* renamed from: p, reason: collision with root package name */
    public C0939c f11005p;

    /* renamed from: q, reason: collision with root package name */
    public C0939c f11006q;

    public C0939c(Object obj, Object obj2) {
        this.f11003n = obj;
        this.f11004o = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0939c)) {
            return false;
        }
        C0939c c0939c = (C0939c) obj;
        return this.f11003n.equals(c0939c.f11003n) && this.f11004o.equals(c0939c.f11004o);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f11003n;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f11004o;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f11003n.hashCode() ^ this.f11004o.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f11003n + "=" + this.f11004o;
    }
}

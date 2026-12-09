package c3;

import java.io.Serializable;

/* renamed from: c3.G, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0578G extends AbstractC0610n implements Serializable {

    /* renamed from: n, reason: collision with root package name */
    public final Object f8798n;

    /* renamed from: o, reason: collision with root package name */
    public final Object f8799o;

    public C0578G(Object obj, Object obj2) {
        this.f8798n = obj;
        this.f8799o = obj2;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f8798n;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f8799o;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}

package c3;

import java.io.Serializable;
import java.util.Comparator;

/* renamed from: c3.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0620x extends d0 implements Serializable {

    /* renamed from: n, reason: collision with root package name */
    public final Comparator f8931n;

    public C0620x(I0.o oVar) {
        this.f8931n = oVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f8931n.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0620x) {
            return this.f8931n.equals(((C0620x) obj).f8931n);
        }
        return false;
    }

    public final int hashCode() {
        return this.f8931n.hashCode();
    }

    public final String toString() {
        return this.f8931n.toString();
    }
}

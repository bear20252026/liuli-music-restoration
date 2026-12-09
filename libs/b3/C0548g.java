package b3;

import java.io.Serializable;
import java.util.List;

/* renamed from: b3.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0548g implements InterfaceC0547f, Serializable {

    /* renamed from: n, reason: collision with root package name */
    public final List f8674n;

    public C0548g(List list) {
        this.f8674n = list;
    }

    @Override // b3.InterfaceC0547f
    public final boolean apply(Object obj) {
        int i5 = 0;
        while (true) {
            List list = this.f8674n;
            if (i5 >= list.size()) {
                return true;
            }
            if (!((InterfaceC0547f) list.get(i5)).apply(obj)) {
                return false;
            }
            i5++;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0548g) {
            return this.f8674n.equals(((C0548g) obj).f8674n);
        }
        return false;
    }

    public final int hashCode() {
        return this.f8674n.hashCode() + 306654252;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Predicates.and(");
        boolean z4 = true;
        for (Object obj : this.f8674n) {
            if (!z4) {
                sb.append(',');
            }
            sb.append(obj);
            z4 = false;
        }
        sb.append(')');
        return sb.toString();
    }
}

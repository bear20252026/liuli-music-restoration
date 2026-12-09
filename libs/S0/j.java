package S0;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: b, reason: collision with root package name */
    public static final j f7075b = new j(0);

    /* renamed from: c, reason: collision with root package name */
    public static final j f7076c = new j(1);

    /* renamed from: d, reason: collision with root package name */
    public static final j f7077d = new j(2);

    /* renamed from: a, reason: collision with root package name */
    public final int f7078a;

    public j(int i5) {
        this.f7078a = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j) {
            return this.f7078a == ((j) obj).f7078a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f7078a;
    }

    public final String toString() {
        int i5 = this.f7078a;
        if (i5 == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList = new ArrayList();
        if ((i5 & 1) != 0) {
            arrayList.add("Underline");
        }
        if ((i5 & 2) != 0) {
            arrayList.add("LineThrough");
        }
        if (arrayList.size() == 1) {
            return "TextDecoration." + ((String) arrayList.get(0));
        }
        return "TextDecoration[" + q0.c.r(", ", arrayList) + ']';
    }
}

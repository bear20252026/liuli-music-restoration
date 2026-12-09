package F0;

import o3.InterfaceC1230e;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f2111a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1230e f2112b;

    public a(String str, InterfaceC1230e interfaceC1230e) {
        this.f2111a = str;
        this.f2112b = interfaceC1230e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return C3.l.a(this.f2111a, aVar.f2111a) && C3.l.a(this.f2112b, aVar.f2112b);
    }

    public final int hashCode() {
        String str = this.f2111a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        InterfaceC1230e interfaceC1230e = this.f2112b;
        return hashCode + (interfaceC1230e != null ? interfaceC1230e.hashCode() : 0);
    }

    public final String toString() {
        return "AccessibilityAction(label=" + this.f2111a + ", action=" + this.f2112b + ')';
    }
}

package C;

import p.AbstractC1254i;

/* renamed from: C.i0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0079i0 {

    /* renamed from: g, reason: collision with root package name */
    public static final C0079i0 f908g = new C0079i0(0, 127);

    /* renamed from: a, reason: collision with root package name */
    public final int f909a;

    /* renamed from: b, reason: collision with root package name */
    public final Boolean f910b;

    /* renamed from: c, reason: collision with root package name */
    public final int f911c;

    /* renamed from: d, reason: collision with root package name */
    public final int f912d;

    /* renamed from: e, reason: collision with root package name */
    public final Boolean f913e;

    /* renamed from: f, reason: collision with root package name */
    public final O0.b f914f;

    public C0079i0(int i5, int i6) {
        i5 = (i6 & 8) != 0 ? -1 : i5;
        this.f909a = -1;
        this.f910b = null;
        this.f911c = 0;
        this.f912d = i5;
        this.f913e = null;
        this.f914f = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0079i0)) {
            return false;
        }
        C0079i0 c0079i0 = (C0079i0) obj;
        if (!N0.n.a(this.f909a, c0079i0.f909a) || !C3.l.a(this.f910b, c0079i0.f910b) || !N0.o.a(this.f911c, c0079i0.f911c) || !N0.l.a(this.f912d, c0079i0.f912d)) {
            return false;
        }
        c0079i0.getClass();
        return C3.l.a(null, null) && C3.l.a(this.f913e, c0079i0.f913e) && C3.l.a(this.f914f, c0079i0.f914f);
    }

    public final int hashCode() {
        int hashCode = Integer.hashCode(this.f909a) * 31;
        Boolean bool = this.f910b;
        int a5 = AbstractC1254i.a(this.f912d, AbstractC1254i.a(this.f911c, (hashCode + (bool != null ? bool.hashCode() : 0)) * 31, 31), 961);
        Boolean bool2 = this.f913e;
        int hashCode2 = (a5 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        O0.b bVar = this.f914f;
        return hashCode2 + (bVar != null ? bVar.f6185n.hashCode() : 0);
    }

    public final String toString() {
        return "KeyboardOptions(capitalization=" + ((Object) N0.n.b(this.f909a)) + ", autoCorrectEnabled=" + this.f910b + ", keyboardType=" + ((Object) N0.o.b(this.f911c)) + ", imeAction=" + ((Object) N0.l.b(this.f912d)) + ", platformImeOptions=nullshowKeyboardOnFocus=" + this.f913e + ", hintLocales=" + this.f914f + ')';
    }
}

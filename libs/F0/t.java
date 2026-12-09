package F0;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final String f2219a;

    /* renamed from: b, reason: collision with root package name */
    public final B3.e f2220b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f2221c;

    public t(String str, B3.e eVar) {
        this.f2219a = str;
        this.f2220b = eVar;
    }

    public final void a(i iVar, Object obj) {
        iVar.e(this, obj);
    }

    public final String toString() {
        return "AccessibilityKey: " + this.f2219a;
    }

    public /* synthetic */ t(String str) {
        this(str, o.f2169A);
    }

    public t(String str, boolean z4, B3.e eVar) {
        this(str, eVar);
        this.f2221c = z4;
    }
}

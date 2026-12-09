package N0;

import f1.AbstractC0703a;
import p.AbstractC1254i;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: g, reason: collision with root package name */
    public static final m f5880g = new m(false, 0, true, 1, 1, O0.b.f6184p);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f5881a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5882b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f5883c;

    /* renamed from: d, reason: collision with root package name */
    public final int f5884d;

    /* renamed from: e, reason: collision with root package name */
    public final int f5885e;

    /* renamed from: f, reason: collision with root package name */
    public final O0.b f5886f;

    public m(boolean z4, int i5, boolean z5, int i6, int i7, O0.b bVar) {
        this.f5881a = z4;
        this.f5882b = i5;
        this.f5883c = z5;
        this.f5884d = i6;
        this.f5885e = i7;
        this.f5886f = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (this.f5881a != mVar.f5881a || !n.a(this.f5882b, mVar.f5882b) || this.f5883c != mVar.f5883c || !o.a(this.f5884d, mVar.f5884d) || !l.a(this.f5885e, mVar.f5885e)) {
            return false;
        }
        mVar.getClass();
        return C3.l.a(null, null) && C3.l.a(this.f5886f, mVar.f5886f);
    }

    public final int hashCode() {
        return this.f5886f.f6185n.hashCode() + AbstractC1254i.a(this.f5885e, AbstractC1254i.a(this.f5884d, AbstractC0703a.d(AbstractC1254i.a(this.f5882b, Boolean.hashCode(this.f5881a) * 31, 31), 31, this.f5883c), 31), 961);
    }

    public final String toString() {
        return "ImeOptions(singleLine=" + this.f5881a + ", capitalization=" + ((Object) n.b(this.f5882b)) + ", autoCorrect=" + this.f5883c + ", keyboardType=" + ((Object) o.b(this.f5884d)) + ", imeAction=" + ((Object) l.b(this.f5885e)) + ", platformImeOptions=null, hintLocales=" + this.f5886f + ')';
    }
}

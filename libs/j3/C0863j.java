package j3;

import f1.AbstractC0703a;
import java.util.List;

/* renamed from: j3.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0863j {

    /* renamed from: a, reason: collision with root package name */
    public final String f10440a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10441b;

    /* renamed from: c, reason: collision with root package name */
    public final String f10442c;

    /* renamed from: d, reason: collision with root package name */
    public final List f10443d;

    /* renamed from: e, reason: collision with root package name */
    public final float f10444e;

    /* renamed from: f, reason: collision with root package name */
    public final EnumC0862i f10445f;

    public C0863j(String str, String str2, String str3, List list, float f5, EnumC0862i enumC0862i) {
        this.f10440a = str;
        this.f10441b = str2;
        this.f10442c = str3;
        this.f10443d = list;
        this.f10444e = f5;
        this.f10445f = enumC0862i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0863j)) {
            return false;
        }
        C0863j c0863j = (C0863j) obj;
        return C3.l.a(this.f10440a, c0863j.f10440a) && C3.l.a(this.f10441b, c0863j.f10441b) && C3.l.a(this.f10442c, c0863j.f10442c) && C3.l.a(this.f10443d, c0863j.f10443d) && Float.compare(this.f10444e, c0863j.f10444e) == 0 && this.f10445f == c0863j.f10445f;
    }

    public final int hashCode() {
        return this.f10445f.hashCode() + AbstractC0703a.a(this.f10444e, AbstractC0703a.c(B1.s.a(B1.s.a(this.f10440a.hashCode() * 31, 31, this.f10441b), 31, this.f10442c), 31, this.f10443d), 31);
    }

    public final String toString() {
        return "EqPreset(id=" + this.f10440a + ", name=" + this.f10441b + ", desc=" + this.f10442c + ", gains=" + this.f10443d + ", preamp=" + this.f10444e + ", category=" + this.f10445f + ")";
    }
}

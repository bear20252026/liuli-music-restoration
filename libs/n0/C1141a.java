package n0;

import B1.s;
import C3.l;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import b1.AbstractC0534b;
import h1.C0792h;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: n0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1141a {

    /* renamed from: a, reason: collision with root package name */
    public final XmlPullParser f12707a;

    /* renamed from: b, reason: collision with root package name */
    public int f12708b = 0;

    /* renamed from: c, reason: collision with root package name */
    public final C0792h f12709c;

    public C1141a(XmlResourceParser xmlResourceParser) {
        this.f12707a = xmlResourceParser;
        C0792h c0792h = new C0792h(6);
        c0792h.f9926o = new float[64];
        this.f12709c = c0792h;
    }

    public final float a(TypedArray typedArray, String str, int i5, float f5) {
        if (AbstractC0534b.b(this.f12707a, str)) {
            f5 = typedArray.getFloat(i5, f5);
        }
        b(typedArray.getChangingConfigurations());
        return f5;
    }

    public final void b(int i5) {
        this.f12708b = i5 | this.f12708b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1141a)) {
            return false;
        }
        C1141a c1141a = (C1141a) obj;
        return l.a(this.f12707a, c1141a.f12707a) && this.f12708b == c1141a.f12708b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f12708b) + (this.f12707a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AndroidVectorParser(xmlParser=");
        sb.append(this.f12707a);
        sb.append(", config=");
        return s.j(sb, this.f12708b, ')');
    }
}

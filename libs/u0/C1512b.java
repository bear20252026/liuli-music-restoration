package u0;

import B1.s;
import f1.AbstractC0703a;

/* renamed from: u0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1512b {

    /* renamed from: a, reason: collision with root package name */
    public final float f14896a;

    /* renamed from: b, reason: collision with root package name */
    public final float f14897b;

    /* renamed from: c, reason: collision with root package name */
    public final long f14898c;

    /* renamed from: d, reason: collision with root package name */
    public final int f14899d;

    public C1512b(float f5, float f6, int i5, long j5) {
        this.f14896a = f5;
        this.f14897b = f6;
        this.f14898c = j5;
        this.f14899d = i5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1512b) {
            C1512b c1512b = (C1512b) obj;
            if (c1512b.f14896a == this.f14896a && c1512b.f14897b == this.f14897b && c1512b.f14898c == this.f14898c && c1512b.f14899d == this.f14899d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f14899d) + AbstractC0703a.b(AbstractC0703a.a(this.f14897b, Float.hashCode(this.f14896a) * 31, 31), 31, this.f14898c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RotaryScrollEvent(verticalScrollPixels=");
        sb.append(this.f14896a);
        sb.append(",horizontalScrollPixels=");
        sb.append(this.f14897b);
        sb.append(",uptimeMillis=");
        sb.append(this.f14898c);
        sb.append(",deviceId=");
        return s.j(sb, this.f14899d, ')');
    }
}

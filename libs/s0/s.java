package s0;

import f0.C0699c;
import f1.AbstractC0703a;
import java.util.ArrayList;
import java.util.List;
import p.AbstractC1254i;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final long f14654a;

    /* renamed from: b, reason: collision with root package name */
    public final long f14655b;

    /* renamed from: c, reason: collision with root package name */
    public final long f14656c;

    /* renamed from: d, reason: collision with root package name */
    public final long f14657d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f14658e;

    /* renamed from: f, reason: collision with root package name */
    public final float f14659f;

    /* renamed from: g, reason: collision with root package name */
    public final int f14660g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f14661h;

    /* renamed from: i, reason: collision with root package name */
    public final List f14662i;

    /* renamed from: j, reason: collision with root package name */
    public final long f14663j;

    /* renamed from: k, reason: collision with root package name */
    public final long f14664k;

    public s(long j5, long j6, long j7, long j8, boolean z4, float f5, int i5, boolean z5, ArrayList arrayList, long j9, long j10) {
        this.f14654a = j5;
        this.f14655b = j6;
        this.f14656c = j7;
        this.f14657d = j8;
        this.f14658e = z4;
        this.f14659f = f5;
        this.f14660g = i5;
        this.f14661h = z5;
        this.f14662i = arrayList;
        this.f14663j = j9;
        this.f14664k = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return C1481p.a(this.f14654a, sVar.f14654a) && this.f14655b == sVar.f14655b && C0699c.b(this.f14656c, sVar.f14656c) && C0699c.b(this.f14657d, sVar.f14657d) && this.f14658e == sVar.f14658e && Float.compare(this.f14659f, sVar.f14659f) == 0 && AbstractC1480o.e(this.f14660g, sVar.f14660g) && this.f14661h == sVar.f14661h && C3.l.a(this.f14662i, sVar.f14662i) && C0699c.b(this.f14663j, sVar.f14663j) && C0699c.b(this.f14664k, sVar.f14664k);
    }

    public final int hashCode() {
        return Long.hashCode(this.f14664k) + AbstractC0703a.b(AbstractC0703a.c(AbstractC0703a.d(AbstractC1254i.a(this.f14660g, AbstractC0703a.a(this.f14659f, AbstractC0703a.d(AbstractC0703a.b(AbstractC0703a.b(AbstractC0703a.b(Long.hashCode(this.f14654a) * 31, 31, this.f14655b), 31, this.f14656c), 31, this.f14657d), 31, this.f14658e), 31), 31), 31, this.f14661h), 31, this.f14662i), 31, this.f14663j);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PointerInputEventData(id=");
        sb.append((Object) C1481p.b(this.f14654a));
        sb.append(", uptime=");
        sb.append(this.f14655b);
        sb.append(", positionOnScreen=");
        sb.append((Object) C0699c.j(this.f14656c));
        sb.append(", position=");
        sb.append((Object) C0699c.j(this.f14657d));
        sb.append(", down=");
        sb.append(this.f14658e);
        sb.append(", pressure=");
        sb.append(this.f14659f);
        sb.append(", type=");
        int i5 = this.f14660g;
        sb.append((Object) (i5 != 1 ? i5 != 2 ? i5 != 3 ? i5 != 4 ? "Unknown" : "Eraser" : "Stylus" : "Mouse" : "Touch"));
        sb.append(", activeHover=");
        sb.append(this.f14661h);
        sb.append(", historical=");
        sb.append(this.f14662i);
        sb.append(", scrollDelta=");
        sb.append((Object) C0699c.j(this.f14663j));
        sb.append(", originalEventPosition=");
        sb.append((Object) C0699c.j(this.f14664k));
        sb.append(')');
        return sb.toString();
    }
}

package T0;

import B1.s;
import p.AbstractC1254i;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: e, reason: collision with root package name */
    public static final i f7199e = new i(0, 0, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final int f7200a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7201b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7202c;

    /* renamed from: d, reason: collision with root package name */
    public final int f7203d;

    public i(int i5, int i6, int i7, int i8) {
        this.f7200a = i5;
        this.f7201b = i6;
        this.f7202c = i7;
        this.f7203d = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f7200a == iVar.f7200a && this.f7201b == iVar.f7201b && this.f7202c == iVar.f7202c && this.f7203d == iVar.f7203d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f7203d) + AbstractC1254i.a(this.f7202c, AbstractC1254i.a(this.f7201b, Integer.hashCode(this.f7200a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IntRect.fromLTRB(");
        sb.append(this.f7200a);
        sb.append(", ");
        sb.append(this.f7201b);
        sb.append(", ");
        sb.append(this.f7202c);
        sb.append(", ");
        return s.j(sb, this.f7203d, ')');
    }
}

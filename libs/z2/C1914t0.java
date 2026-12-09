package z2;

import c3.AbstractC0582K;
import e1.AbstractC0672c;
import java.util.List;

/* renamed from: z2.t0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1914t0 {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0582K f18239a;

    /* renamed from: b, reason: collision with root package name */
    public final int f18240b;

    /* renamed from: c, reason: collision with root package name */
    public final long f18241c;

    public C1914t0(List list, int i5, long j5) {
        this.f18239a = AbstractC0582K.k(list);
        this.f18240b = i5;
        this.f18241c = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1914t0)) {
            return false;
        }
        C1914t0 c1914t0 = (C1914t0) obj;
        if (this.f18239a.equals(c1914t0.f18239a)) {
            Integer valueOf = Integer.valueOf(this.f18240b);
            Integer valueOf2 = Integer.valueOf(c1914t0.f18240b);
            int i5 = x1.y.f16720a;
            if (valueOf.equals(valueOf2) && Long.valueOf(this.f18241c).equals(Long.valueOf(c1914t0.f18241c))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC0672c.v(this.f18241c) + (((this.f18239a.hashCode() * 31) + this.f18240b) * 31);
    }
}

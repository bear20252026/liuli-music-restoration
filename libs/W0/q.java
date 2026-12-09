package W0;

import f1.AbstractC0703a;
import p.AbstractC1254i;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f7594a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f7595b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f7596c;

    public q(int i5) {
        boolean z4 = (i5 & 4) != 0;
        this.f7594a = true;
        this.f7595b = true;
        this.f7596c = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f7594a == qVar.f7594a && this.f7595b == qVar.f7595b && this.f7596c == qVar.f7596c;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + AbstractC0703a.d((AbstractC1254i.c(1) + AbstractC0703a.d(Boolean.hashCode(this.f7594a) * 31, 31, this.f7595b)) * 31, 31, this.f7596c);
    }
}

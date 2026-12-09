package P2;

import M2.n;

/* loaded from: classes.dex */
public final class m extends e {

    /* renamed from: a, reason: collision with root package name */
    public final n f6445a;

    /* renamed from: b, reason: collision with root package name */
    public final String f6446b;

    /* renamed from: c, reason: collision with root package name */
    public final M2.f f6447c;

    public m(n nVar, String str, M2.f fVar) {
        this.f6445a = nVar;
        this.f6446b = str;
        this.f6447c = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (C3.l.a(this.f6445a, mVar.f6445a) && C3.l.a(this.f6446b, mVar.f6446b) && this.f6447c == mVar.f6447c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f6445a.hashCode() * 31;
        String str = this.f6446b;
        return this.f6447c.hashCode() + ((hashCode + (str != null ? str.hashCode() : 0)) * 31);
    }
}

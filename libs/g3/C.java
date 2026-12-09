package g3;

/* loaded from: classes.dex */
public final class C extends i {
    public final boolean n(w wVar) {
        C0755c c0755c;
        wVar.getClass();
        Object obj = this.f9772n;
        if (obj == null) {
            if (wVar.isDone()) {
                if (!n.f9770s.r(this, null, n.h(wVar))) {
                    return false;
                }
                n.e(this, false);
            } else {
                f fVar = new f(this, wVar);
                if (n.f9770s.r(this, null, fVar)) {
                    try {
                        wVar.a(fVar, p.f9775n);
                    } catch (Throwable th) {
                        try {
                            c0755c = new C0755c(th);
                        } catch (Error | Exception unused) {
                            c0755c = C0755c.f9746b;
                        }
                        n.f9770s.r(this, fVar, c0755c);
                    }
                } else {
                    obj = this.f9772n;
                }
            }
            return true;
        }
        if (!(obj instanceof C0753a)) {
            return false;
        }
        wVar.cancel(((C0753a) obj).f9744a);
        return false;
    }
}

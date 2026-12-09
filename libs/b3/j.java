package b3;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class j implements i, Serializable {

    /* renamed from: n, reason: collision with root package name */
    public final i f8683n;

    /* renamed from: o, reason: collision with root package name */
    public volatile transient boolean f8684o;

    /* renamed from: p, reason: collision with root package name */
    public transient Object f8685p;

    public j(i iVar) {
        this.f8683n = iVar;
    }

    @Override // b3.i
    public final Object get() {
        if (!this.f8684o) {
            synchronized (this) {
                try {
                    if (!this.f8684o) {
                        Object obj = this.f8683n.get();
                        this.f8685p = obj;
                        this.f8684o = true;
                        return obj;
                    }
                } finally {
                }
            }
        }
        return this.f8685p;
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (this.f8684o) {
            obj = "<supplier that returned " + this.f8685p + ">";
        } else {
            obj = this.f8683n;
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}

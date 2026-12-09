package b3;

import A1.C0008i;

/* loaded from: classes.dex */
public final class k implements i {

    /* renamed from: p, reason: collision with root package name */
    public static final C0008i f8686p = new C0008i(4);

    /* renamed from: n, reason: collision with root package name */
    public volatile i f8687n;

    /* renamed from: o, reason: collision with root package name */
    public Object f8688o;

    @Override // b3.i
    public final Object get() {
        i iVar = this.f8687n;
        C0008i c0008i = f8686p;
        if (iVar != c0008i) {
            synchronized (this) {
                try {
                    if (this.f8687n != c0008i) {
                        Object obj = this.f8687n.get();
                        this.f8688o = obj;
                        this.f8687n = c0008i;
                        return obj;
                    }
                } finally {
                }
            }
        }
        return this.f8688o;
    }

    public final String toString() {
        Object obj = this.f8687n;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (obj == f8686p) {
            obj = "<supplier that returned " + this.f8688o + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}

package o3;

import java.io.Serializable;

/* renamed from: o3.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1225A implements g, Serializable {

    /* renamed from: n, reason: collision with root package name */
    public B3.a f13132n;

    /* renamed from: o, reason: collision with root package name */
    public Object f13133o;

    @Override // o3.g
    public final Object getValue() {
        if (this.f13133o == w.f13163a) {
            B3.a aVar = this.f13132n;
            C3.l.c(aVar);
            this.f13133o = aVar.a();
            this.f13132n = null;
        }
        return this.f13133o;
    }

    public final String toString() {
        return this.f13133o != w.f13163a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}

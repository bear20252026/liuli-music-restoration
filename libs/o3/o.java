package o3;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class o implements g, Serializable {

    /* renamed from: n, reason: collision with root package name */
    public B3.a f13151n;

    /* renamed from: o, reason: collision with root package name */
    public volatile Object f13152o;

    /* renamed from: p, reason: collision with root package name */
    public final Object f13153p;

    public o(B3.a aVar) {
        C3.l.f(aVar, "initializer");
        this.f13151n = aVar;
        this.f13152o = w.f13163a;
        this.f13153p = this;
    }

    @Override // o3.g
    public final Object getValue() {
        Object obj;
        Object obj2 = this.f13152o;
        w wVar = w.f13163a;
        if (obj2 != wVar) {
            return obj2;
        }
        synchronized (this.f13153p) {
            obj = this.f13152o;
            if (obj == wVar) {
                B3.a aVar = this.f13151n;
                C3.l.c(aVar);
                obj = aVar.a();
                this.f13152o = obj;
                this.f13151n = null;
            }
        }
        return obj;
    }

    public final String toString() {
        return this.f13152o != w.f13163a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}

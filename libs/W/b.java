package W;

import B2.C;
import N.V;
import N.z0;
import X.p;
import a.AbstractC0474a;

/* loaded from: classes.dex */
public final class b implements z0 {

    /* renamed from: n, reason: collision with root package name */
    public l f7522n;

    /* renamed from: o, reason: collision with root package name */
    public i f7523o;

    /* renamed from: p, reason: collision with root package name */
    public String f7524p;

    /* renamed from: q, reason: collision with root package name */
    public Object f7525q;

    /* renamed from: r, reason: collision with root package name */
    public Object[] f7526r;

    /* renamed from: s, reason: collision with root package name */
    public C f7527s;

    /* renamed from: t, reason: collision with root package name */
    public final A.b f7528t = new A.b(22, this);

    public b(l lVar, i iVar, String str, Object obj, Object[] objArr) {
        this.f7522n = lVar;
        this.f7523o = iVar;
        this.f7524p = str;
        this.f7525q = obj;
        this.f7526r = objArr;
    }

    @Override // N.z0
    public final void a() {
        c();
    }

    @Override // N.z0
    public final void b() {
        C c5 = this.f7527s;
        if (c5 != null) {
            c5.c0();
        }
    }

    public final void c() {
        String t4;
        i iVar = this.f7523o;
        if (this.f7527s != null) {
            throw new IllegalArgumentException(("entry(" + this.f7527s + ") is not null").toString());
        }
        if (iVar != null) {
            A.b bVar = this.f7528t;
            Object a5 = bVar.a();
            if (a5 == null || iVar.b(a5)) {
                this.f7527s = iVar.f(this.f7524p, bVar);
                return;
            }
            if (a5 instanceof p) {
                p pVar = (p) a5;
                if (pVar.g() == V.f5592p || pVar.g() == V.f5595s || pVar.g() == V.f5593q) {
                    t4 = "MutableState containing " + pVar.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    t4 = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                t4 = AbstractC0474a.t(a5);
            }
            throw new IllegalArgumentException(t4);
        }
    }

    @Override // N.z0
    public final void d() {
        C c5 = this.f7527s;
        if (c5 != null) {
            c5.c0();
        }
    }
}

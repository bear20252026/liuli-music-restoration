package l;

import java.util.Iterator;

/* renamed from: l.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0940d extends AbstractC0941e implements Iterator {

    /* renamed from: n, reason: collision with root package name */
    public C0939c f11007n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f11008o = true;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C0942f f11009p;

    public C0940d(C0942f c0942f) {
        this.f11009p = c0942f;
    }

    @Override // l.AbstractC0941e
    public final void a(C0939c c0939c) {
        C0939c c0939c2 = this.f11007n;
        if (c0939c == c0939c2) {
            C0939c c0939c3 = c0939c2.f11006q;
            this.f11007n = c0939c3;
            this.f11008o = c0939c3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f11008o) {
            return this.f11009p.f11010n != null;
        }
        C0939c c0939c = this.f11007n;
        return (c0939c == null || c0939c.f11005p == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f11008o) {
            this.f11008o = false;
            this.f11007n = this.f11009p.f11010n;
        } else {
            C0939c c0939c = this.f11007n;
            this.f11007n = c0939c != null ? c0939c.f11005p : null;
        }
        return this.f11007n;
    }
}

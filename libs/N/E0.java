package N;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import m.C1011p;

/* loaded from: classes.dex */
public final class E0 implements Iterable, D3.a {

    /* renamed from: o, reason: collision with root package name */
    public int f5490o;

    /* renamed from: q, reason: collision with root package name */
    public int f5492q;

    /* renamed from: r, reason: collision with root package name */
    public int f5493r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f5494s;

    /* renamed from: t, reason: collision with root package name */
    public int f5495t;

    /* renamed from: v, reason: collision with root package name */
    public HashMap f5497v;

    /* renamed from: w, reason: collision with root package name */
    public C1011p f5498w;

    /* renamed from: n, reason: collision with root package name */
    public int[] f5489n = new int[0];

    /* renamed from: p, reason: collision with root package name */
    public Object[] f5491p = new Object[0];

    /* renamed from: u, reason: collision with root package name */
    public ArrayList f5496u = new ArrayList();

    public final int a(C0344c c0344c) {
        if (!(!this.f5494s)) {
            C0346d.y("Use active SlotWriter to determine anchor location instead");
            throw null;
        }
        if (c0344c.a()) {
            return c0344c.f5608a;
        }
        C0346d.a0("Anchor refers to a group that was removed");
        throw null;
    }

    public final void d() {
        this.f5497v = new HashMap();
    }

    public final D0 e() {
        if (this.f5494s) {
            throw new IllegalStateException("Cannot read while a writer is pending".toString());
        }
        this.f5493r++;
        return new D0(this);
    }

    public final G0 g() {
        if (!(!this.f5494s)) {
            C0346d.y("Cannot start a writer when another writer is pending");
            throw null;
        }
        if (!(this.f5493r <= 0)) {
            C0346d.y("Cannot start a writer when a reader is pending");
            throw null;
        }
        this.f5494s = true;
        this.f5495t++;
        return new G0(this);
    }

    public final boolean h(C0344c c0344c) {
        int X3;
        return c0344c.a() && (X3 = C0346d.X(this.f5496u, c0344c.f5608a, this.f5490o)) >= 0 && C3.l.a(this.f5496u.get(X3), c0344c);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new L(this, 0, this.f5490o);
    }
}

package N;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import s3.InterfaceC1493i;

/* renamed from: N.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0368o extends AbstractC0375s {

    /* renamed from: a, reason: collision with root package name */
    public final int f5654a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f5655b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f5656c;

    /* renamed from: d, reason: collision with root package name */
    public HashSet f5657d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f5658e = new LinkedHashSet();

    /* renamed from: f, reason: collision with root package name */
    public final C0357i0 f5659f = C0346d.Q(V.d.f7326q, V.f5593q);

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0372q f5660g;

    public C0368o(C0372q c0372q, int i5, boolean z4, boolean z5, B2.e0 e0Var) {
        this.f5660g = c0372q;
        this.f5654a = i5;
        this.f5655b = z4;
        this.f5656c = z5;
    }

    @Override // N.AbstractC0375s
    public final void a(C0381v c0381v, V.a aVar) {
        this.f5660g.f5681b.a(c0381v, aVar);
    }

    @Override // N.AbstractC0375s
    public final void b() {
        C0372q c0372q = this.f5660g;
        c0372q.f5705z--;
    }

    @Override // N.AbstractC0375s
    public final boolean c() {
        return this.f5660g.f5681b.c();
    }

    @Override // N.AbstractC0375s
    public final boolean d() {
        return this.f5655b;
    }

    @Override // N.AbstractC0375s
    public final boolean e() {
        return this.f5656c;
    }

    @Override // N.AbstractC0375s
    public final InterfaceC0365m0 f() {
        return (InterfaceC0365m0) this.f5659f.getValue();
    }

    @Override // N.AbstractC0375s
    public final int g() {
        return this.f5654a;
    }

    @Override // N.AbstractC0375s
    public final InterfaceC1493i h() {
        return this.f5660g.f5681b.h();
    }

    @Override // N.AbstractC0375s
    public final void i(C0381v c0381v) {
        C0372q c0372q = this.f5660g;
        c0372q.f5681b.i(c0372q.f5686g);
        c0372q.f5681b.i(c0381v);
    }

    @Override // N.AbstractC0375s
    public final X j(Y y2) {
        return this.f5660g.f5681b.j(y2);
    }

    @Override // N.AbstractC0375s
    public final void k(Set set) {
        HashSet hashSet = this.f5657d;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.f5657d = hashSet;
        }
        hashSet.add(set);
    }

    @Override // N.AbstractC0375s
    public final void l(C0372q c0372q) {
        this.f5658e.add(c0372q);
    }

    @Override // N.AbstractC0375s
    public final void m(C0381v c0381v) {
        this.f5660g.f5681b.m(c0381v);
    }

    @Override // N.AbstractC0375s
    public final void n() {
        this.f5660g.f5705z++;
    }

    @Override // N.AbstractC0375s
    public final void o(C0372q c0372q) {
        HashSet hashSet = this.f5657d;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                Set set = (Set) it.next();
                C3.l.d(c0372q, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
                set.remove(c0372q.f5682c);
            }
        }
        C3.z.a(this.f5658e).remove(c0372q);
    }

    @Override // N.AbstractC0375s
    public final void p(C0381v c0381v) {
        this.f5660g.f5681b.p(c0381v);
    }

    public final void q() {
        LinkedHashSet<C0372q> linkedHashSet = this.f5658e;
        if (!linkedHashSet.isEmpty()) {
            HashSet hashSet = this.f5657d;
            if (hashSet != null) {
                for (C0372q c0372q : linkedHashSet) {
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        ((Set) it.next()).remove(c0372q.f5682c);
                    }
                }
            }
            linkedHashSet.clear();
        }
    }
}

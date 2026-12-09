package N;

import A2.C0032v;
import B2.C0055t;
import C.C0074g;
import N3.C0414t;
import N3.InterfaceC0401f;
import Q3.AbstractC0448i;
import X.AbstractC0472g;
import X.C0468c;
import X.C0473h;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import m.C0987A;
import p3.C1314v;
import s3.InterfaceC1493i;

/* renamed from: N.y0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0388y0 extends AbstractC0375s {

    /* renamed from: v, reason: collision with root package name */
    public static final Q3.T f5791v = AbstractC0448i.b(T.b.f7185q);

    /* renamed from: w, reason: collision with root package name */
    public static final AtomicReference f5792w = new AtomicReference(Boolean.FALSE);

    /* renamed from: a, reason: collision with root package name */
    public final C0354h f5793a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f5794b;

    /* renamed from: c, reason: collision with root package name */
    public N3.Y f5795c;

    /* renamed from: d, reason: collision with root package name */
    public Throwable f5796d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f5797e;

    /* renamed from: f, reason: collision with root package name */
    public List f5798f;

    /* renamed from: g, reason: collision with root package name */
    public C0987A f5799g;

    /* renamed from: h, reason: collision with root package name */
    public final P.d f5800h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f5801i;

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f5802j;

    /* renamed from: k, reason: collision with root package name */
    public final LinkedHashMap f5803k;

    /* renamed from: l, reason: collision with root package name */
    public final LinkedHashMap f5804l;

    /* renamed from: m, reason: collision with root package name */
    public ArrayList f5805m;

    /* renamed from: n, reason: collision with root package name */
    public Set f5806n;

    /* renamed from: o, reason: collision with root package name */
    public InterfaceC0401f f5807o;

    /* renamed from: p, reason: collision with root package name */
    public C0032v f5808p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f5809q;

    /* renamed from: r, reason: collision with root package name */
    public final Q3.T f5810r;

    /* renamed from: s, reason: collision with root package name */
    public final N3.a0 f5811s;

    /* renamed from: t, reason: collision with root package name */
    public final InterfaceC1493i f5812t;

    /* renamed from: u, reason: collision with root package name */
    public final V f5813u;

    public C0388y0(InterfaceC1493i interfaceC1493i) {
        C0354h c0354h = new C0354h(new A.b(18, this));
        this.f5793a = c0354h;
        this.f5794b = new Object();
        this.f5797e = new ArrayList();
        this.f5799g = new C0987A();
        this.f5800h = new P.d(new C0381v[16]);
        this.f5801i = new ArrayList();
        this.f5802j = new ArrayList();
        this.f5803k = new LinkedHashMap();
        this.f5804l = new LinkedHashMap();
        this.f5810r = AbstractC0448i.b(EnumC0376s0.f5721p);
        N3.a0 a0Var = new N3.a0((N3.Y) interfaceC1493i.i(C0414t.f6098o));
        a0Var.B(new B2.b0(13, this));
        this.f5811s = a0Var;
        this.f5812t = interfaceC1493i.g(c0354h).g(a0Var);
        this.f5813u = new V(7);
    }

    public static /* synthetic */ void C(C0388y0 c0388y0, Exception exc, boolean z4, int i5) {
        if ((i5 & 4) != 0) {
            z4 = false;
        }
        c0388y0.B(exc, null, z4);
    }

    public static final C0381v q(C0388y0 c0388y0, C0381v c0381v, C0987A c0987a) {
        C0468c B4;
        c0388y0.getClass();
        if (c0381v.f5746F.f5670E || c0381v.f5747G) {
            return null;
        }
        Set set = c0388y0.f5806n;
        if (set != null && set.contains(c0381v)) {
            return null;
        }
        B2.b0 b0Var = new B2.b0(14, c0381v);
        C0055t c0055t = new C0055t(c0381v, 17, c0987a);
        AbstractC0472g k5 = X.n.k();
        C0468c c0468c = k5 instanceof C0468c ? (C0468c) k5 : null;
        if (c0468c == null || (B4 = c0468c.B(b0Var, c0055t)) == null) {
            throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot".toString());
        }
        try {
            AbstractC0472g j5 = B4.j();
            if (c0987a != null) {
                try {
                    if (c0987a.h()) {
                        C0074g c0074g = new C0074g(c0987a, 5, c0381v);
                        C0372q c0372q = c0381v.f5746F;
                        if (!(!c0372q.f5670E)) {
                            C0346d.y("Preparing a composition while composing is not supported");
                            throw null;
                        }
                        c0372q.f5670E = true;
                        try {
                            c0074g.a();
                            c0372q.f5670E = false;
                        } catch (Throwable th) {
                            c0372q.f5670E = false;
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    AbstractC0472g.p(j5);
                    throw th2;
                }
            }
            boolean w4 = c0381v.w();
            AbstractC0472g.p(j5);
            if (!w4) {
                c0381v = null;
            }
            return c0381v;
        } finally {
            s(B4);
        }
    }

    public static final boolean r(C0388y0 c0388y0) {
        boolean z4;
        List x4;
        synchronized (c0388y0.f5794b) {
            z4 = true;
            if (!c0388y0.f5799g.g()) {
                P.f fVar = new P.f(c0388y0.f5799g);
                c0388y0.f5799g = new C0987A();
                synchronized (c0388y0.f5794b) {
                    x4 = c0388y0.x();
                }
                try {
                    int size = x4.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        ((C0381v) x4.get(i5)).y(fVar);
                        if (((EnumC0376s0) c0388y0.f5810r.getValue()).compareTo(EnumC0376s0.f5720o) <= 0) {
                            break;
                        }
                    }
                    synchronized (c0388y0.f5794b) {
                        c0388y0.f5799g = new C0987A();
                    }
                    synchronized (c0388y0.f5794b) {
                        if (c0388y0.u() != null) {
                            throw new IllegalStateException("called outside of runRecomposeAndApplyChanges".toString());
                        }
                        if (!c0388y0.f5800h.l() && !c0388y0.v()) {
                            z4 = false;
                        }
                    }
                } catch (Throwable th) {
                    synchronized (c0388y0.f5794b) {
                        C0987A c0987a = c0388y0.f5799g;
                        c0987a.getClass();
                        Iterator it = fVar.iterator();
                        while (true) {
                            J3.l lVar = (J3.l) it;
                            if (!lVar.hasNext()) {
                                break;
                            }
                            Object next = lVar.next();
                            c0987a.f11533b[c0987a.d(next)] = next;
                        }
                        throw th;
                    }
                }
            } else if (!c0388y0.f5800h.l() && !c0388y0.v()) {
                z4 = false;
            }
        }
        return z4;
    }

    public static void s(C0468c c0468c) {
        try {
            if (c0468c.v() instanceof C0473h) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.".toString());
            }
        } finally {
            c0468c.c();
        }
    }

    public static final void z(ArrayList arrayList, C0388y0 c0388y0, C0381v c0381v) {
        arrayList.clear();
        synchronized (c0388y0.f5794b) {
            Iterator it = c0388y0.f5802j.iterator();
            while (it.hasNext()) {
                Y y2 = (Y) it.next();
                y2.getClass();
                if (C3.l.a(null, c0381v)) {
                    arrayList.add(y2);
                    it.remove();
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00e1, code lost:
    
        r3 = r10.size();
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e6, code lost:
    
        if (r4 >= r3) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f0, code lost:
    
        if (((o3.j) r10.get(r4)).f13146o == null) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00f2, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00f5, code lost:
    
        r3 = new java.util.ArrayList(r10.size());
        r4 = r10.size();
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0103, code lost:
    
        if (r8 >= r4) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0105, code lost:
    
        r11 = (o3.j) r10.get(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x010d, code lost:
    
        if (r11.f13146o != null) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x010f, code lost:
    
        r11 = (N.Y) r11.f13145n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0116, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0119, code lost:
    
        r4 = r18.f5794b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x011b, code lost:
    
        monitor-enter(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x011c, code lost:
    
        p3.AbstractC1312t.e0(r18.f5802j, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0121, code lost:
    
        monitor-exit(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0122, code lost:
    
        r3 = new java.util.ArrayList(r10.size());
        r4 = r10.size();
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0130, code lost:
    
        if (r8 >= r4) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0132, code lost:
    
        r11 = r10.get(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x013b, code lost:
    
        if (((o3.j) r11).f13146o == null) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x013d, code lost:
    
        r3.add(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0140, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0143, code lost:
    
        r10 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List A(java.util.List r19, m.C0987A r20) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: N.C0388y0.A(java.util.List, m.A):java.util.List");
    }

    public final void B(Exception exc, C0381v c0381v, boolean z4) {
        if (!((Boolean) f5792w.get()).booleanValue() || (exc instanceof C0362l)) {
            synchronized (this.f5794b) {
                C0032v c0032v = this.f5808p;
                if (c0032v != null) {
                    throw ((Exception) c0032v.f311n);
                }
                this.f5808p = new C0032v(exc);
            }
            throw exc;
        }
        synchronized (this.f5794b) {
            try {
                int i5 = AbstractC0342b.f5604b;
                Log.e("ComposeInternal", "Error was captured in composition while live edit was enabled.", exc);
                this.f5801i.clear();
                this.f5800h.g();
                this.f5799g = new C0987A();
                this.f5802j.clear();
                this.f5803k.clear();
                this.f5804l.clear();
                this.f5808p = new C0032v(exc);
                if (c0381v != null) {
                    D(c0381v);
                }
                u();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void D(C0381v c0381v) {
        ArrayList arrayList = this.f5805m;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f5805m = arrayList;
        }
        if (!arrayList.contains(c0381v)) {
            arrayList.add(c0381v);
        }
        this.f5797e.remove(c0381v);
        this.f5798f = null;
    }

    @Override // N.AbstractC0375s
    public final void a(C0381v c0381v, V.a aVar) {
        C0468c B4;
        boolean z4 = c0381v.f5746F.f5670E;
        try {
            B2.b0 b0Var = new B2.b0(14, c0381v);
            C0055t c0055t = new C0055t(c0381v, 17, null);
            AbstractC0472g k5 = X.n.k();
            C0468c c0468c = k5 instanceof C0468c ? (C0468c) k5 : null;
            if (c0468c == null || (B4 = c0468c.B(b0Var, c0055t)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot".toString());
            }
            try {
                AbstractC0472g j5 = B4.j();
                try {
                    c0381v.k(aVar);
                    if (!z4) {
                        X.n.k().m();
                    }
                    synchronized (this.f5794b) {
                        if (((EnumC0376s0) this.f5810r.getValue()).compareTo(EnumC0376s0.f5720o) > 0 && !x().contains(c0381v)) {
                            this.f5797e.add(c0381v);
                            this.f5798f = null;
                        }
                    }
                    try {
                        y(c0381v);
                        try {
                            c0381v.f();
                            c0381v.h();
                            if (z4) {
                                return;
                            }
                            X.n.k().m();
                        } catch (Exception e5) {
                            C(this, e5, false, 6);
                        }
                    } catch (Exception e6) {
                        B(e6, c0381v, true);
                    }
                } finally {
                    AbstractC0472g.p(j5);
                }
            } finally {
                s(B4);
            }
        } catch (Exception e7) {
            B(e7, c0381v, true);
        }
    }

    @Override // N.AbstractC0375s
    public final boolean c() {
        return ((Boolean) f5792w.get()).booleanValue();
    }

    @Override // N.AbstractC0375s
    public final boolean d() {
        return false;
    }

    @Override // N.AbstractC0375s
    public final boolean e() {
        return false;
    }

    @Override // N.AbstractC0375s
    public final int g() {
        return 1000;
    }

    @Override // N.AbstractC0375s
    public final InterfaceC1493i h() {
        return this.f5812t;
    }

    @Override // N.AbstractC0375s
    public final void i(C0381v c0381v) {
        InterfaceC0401f interfaceC0401f;
        synchronized (this.f5794b) {
            if (this.f5800h.h(c0381v)) {
                interfaceC0401f = null;
            } else {
                this.f5800h.b(c0381v);
                interfaceC0401f = u();
            }
        }
        if (interfaceC0401f != null) {
            interfaceC0401f.resumeWith(o3.z.f13166a);
        }
    }

    @Override // N.AbstractC0375s
    public final X j(Y y2) {
        X x4;
        synchronized (this.f5794b) {
            x4 = (X) this.f5804l.remove(y2);
        }
        return x4;
    }

    @Override // N.AbstractC0375s
    public final void k(Set set) {
    }

    @Override // N.AbstractC0375s
    public final void m(C0381v c0381v) {
        synchronized (this.f5794b) {
            try {
                Set set = this.f5806n;
                if (set == null) {
                    set = new LinkedHashSet();
                    this.f5806n = set;
                }
                set.add(c0381v);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // N.AbstractC0375s
    public final void p(C0381v c0381v) {
        synchronized (this.f5794b) {
            this.f5797e.remove(c0381v);
            this.f5798f = null;
            this.f5800h.m(c0381v);
            this.f5801i.remove(c0381v);
        }
    }

    public final void t() {
        synchronized (this.f5794b) {
            if (((EnumC0376s0) this.f5810r.getValue()).compareTo(EnumC0376s0.f5723r) >= 0) {
                Q3.T t4 = this.f5810r;
                EnumC0376s0 enumC0376s0 = EnumC0376s0.f5720o;
                t4.getClass();
                t4.m(null, enumC0376s0);
            }
        }
        this.f5811s.c(null);
    }

    public final InterfaceC0401f u() {
        Q3.T t4 = this.f5810r;
        int compareTo = ((EnumC0376s0) t4.getValue()).compareTo(EnumC0376s0.f5720o);
        ArrayList arrayList = this.f5802j;
        ArrayList arrayList2 = this.f5801i;
        P.d dVar = this.f5800h;
        if (compareTo <= 0) {
            this.f5797e.clear();
            this.f5798f = C1314v.f13647n;
            this.f5799g = new C0987A();
            dVar.g();
            arrayList2.clear();
            arrayList.clear();
            this.f5805m = null;
            InterfaceC0401f interfaceC0401f = this.f5807o;
            if (interfaceC0401f != null) {
                interfaceC0401f.m(null);
            }
            this.f5807o = null;
            this.f5808p = null;
            return null;
        }
        C0032v c0032v = this.f5808p;
        EnumC0376s0 enumC0376s0 = EnumC0376s0.f5724s;
        EnumC0376s0 enumC0376s02 = EnumC0376s0.f5721p;
        if (c0032v == null) {
            if (this.f5795c == null) {
                this.f5799g = new C0987A();
                dVar.g();
                if (v()) {
                    enumC0376s02 = EnumC0376s0.f5722q;
                }
            } else {
                enumC0376s02 = (dVar.l() || this.f5799g.h() || (arrayList2.isEmpty() ^ true) || (arrayList.isEmpty() ^ true) || v()) ? enumC0376s0 : EnumC0376s0.f5723r;
            }
        }
        t4.getClass();
        t4.m(null, enumC0376s02);
        if (enumC0376s02 != enumC0376s0) {
            return null;
        }
        InterfaceC0401f interfaceC0401f2 = this.f5807o;
        this.f5807o = null;
        return interfaceC0401f2;
    }

    public final boolean v() {
        return (this.f5809q || this.f5793a.f5629s.get() == 0) ? false : true;
    }

    public final boolean w() {
        boolean z4;
        synchronized (this.f5794b) {
            if (!this.f5799g.h() && !this.f5800h.l()) {
                z4 = v();
            }
        }
        return z4;
    }

    public final List x() {
        List list = this.f5798f;
        if (list == null) {
            ArrayList arrayList = this.f5797e;
            list = arrayList.isEmpty() ? C1314v.f13647n : new ArrayList(arrayList);
            this.f5798f = list;
        }
        return list;
    }

    public final void y(C0381v c0381v) {
        synchronized (this.f5794b) {
            ArrayList arrayList = this.f5802j;
            int size = arrayList.size();
            for (int i5 = 0; i5 < size; i5++) {
                ((Y) arrayList.get(i5)).getClass();
                if (C3.l.a(null, c0381v)) {
                    ArrayList arrayList2 = new ArrayList();
                    z(arrayList2, this, c0381v);
                    while (!arrayList2.isEmpty()) {
                        A(arrayList2, null);
                        z(arrayList2, this, c0381v);
                    }
                    return;
                }
            }
        }
    }
}

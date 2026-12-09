package K1;

import A1.InterfaceC0006g;
import B2.C0045i;
import android.net.Uri;
import c3.AbstractC0582K;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import u1.C1513A;
import u1.C1529p;
import u1.C1530q;
import u1.C1533u;
import u1.C1534v;
import u1.C1535w;
import u1.C1536x;
import u1.C1537y;
import u1.C1538z;

/* renamed from: K1.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0309o implements InterfaceC0319z {

    /* renamed from: a, reason: collision with root package name */
    public final C0307m f4584a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0006g f4585b;

    /* renamed from: c, reason: collision with root package name */
    public n2.k f4586c;

    /* renamed from: d, reason: collision with root package name */
    public final long f4587d;

    /* renamed from: e, reason: collision with root package name */
    public final long f4588e;

    /* renamed from: f, reason: collision with root package name */
    public final long f4589f;

    /* renamed from: g, reason: collision with root package name */
    public final float f4590g;

    /* renamed from: h, reason: collision with root package name */
    public final float f4591h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f4592i;

    public C0309o(InterfaceC0006g interfaceC0006g, Q1.l lVar) {
        this.f4585b = interfaceC0006g;
        d.F f5 = new d.F(17);
        this.f4586c = f5;
        C0307m c0307m = new C0307m(lVar, f5);
        this.f4584a = c0307m;
        if (interfaceC0006g != ((InterfaceC0006g) c0307m.f4580e)) {
            c0307m.f4580e = interfaceC0006g;
            ((HashMap) c0307m.f4578c).clear();
            ((HashMap) c0307m.f4579d).clear();
        }
        this.f4587d = -9223372036854775807L;
        this.f4588e = -9223372036854775807L;
        this.f4589f = -9223372036854775807L;
        this.f4590g = -3.4028235E38f;
        this.f4591h = -3.4028235E38f;
        this.f4592i = true;
    }

    public static InterfaceC0319z a(Class cls, InterfaceC0006g interfaceC0006g) {
        try {
            return (InterfaceC0319z) cls.getConstructor(InterfaceC0006g.class).newInstance(interfaceC0006g);
        } catch (Exception e5) {
            throw new IllegalStateException(e5);
        }
    }

    @Override // K1.InterfaceC0319z
    public final void c(d.F f5) {
        f5.getClass();
        this.f4586c = f5;
        C0307m c0307m = this.f4584a;
        c0307m.f4581f = f5;
        ((Q1.r) c0307m.f4577b).c(f5);
        Iterator it = ((HashMap) c0307m.f4579d).values().iterator();
        while (it.hasNext()) {
            ((InterfaceC0319z) it.next()).c(f5);
        }
    }

    @Override // K1.InterfaceC0319z
    public final void d(boolean z4) {
        this.f4592i = z4;
        C0307m c0307m = this.f4584a;
        c0307m.f4576a = z4;
        ((Q1.r) c0307m.f4577b).i(z4);
        Iterator it = ((HashMap) c0307m.f4579d).values().iterator();
        while (it.hasNext()) {
            ((InterfaceC0319z) it.next()).d(z4);
        }
    }

    @Override // K1.InterfaceC0319z
    public final InterfaceC0319z e() {
        x1.c.g(null, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        throw null;
    }

    @Override // K1.InterfaceC0319z
    public final InterfaceC0319z f() {
        x1.c.g(null, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [u1.w, u1.x] */
    /* JADX WARN: Type inference failed for: r11v6, types: [c3.K] */
    /* JADX WARN: Type inference failed for: r12v5, types: [u1.v, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v23, types: [F1.L, java.lang.Object] */
    @Override // K1.InterfaceC0319z
    public final AbstractC0295a g(u1.G g5) {
        int i5;
        C1538z c1538z;
        u1.B b5;
        long j5;
        List list;
        c3.f0 f0Var;
        Uri uri;
        String str;
        C1533u c1533u;
        String str2;
        Object obj;
        u1.B b6;
        Object obj2;
        F1.L l5;
        u1.G g6 = g5;
        g6.f14964b.getClass();
        String scheme = g6.f14964b.f14919a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        if (Objects.equals(g6.f14964b.f14920b, "application/x-image-uri")) {
            long j6 = g6.f14964b.f14927i;
            int i6 = x1.y.f16720a;
            throw null;
        }
        u1.B b7 = g6.f14964b;
        int A4 = x1.y.A(b7.f14919a, b7.f14920b);
        if (g6.f14964b.f14927i != -9223372036854775807L) {
            Q1.r rVar = (Q1.r) this.f4584a.f4577b;
            if (rVar instanceof Q1.l) {
                Q1.l lVar = (Q1.l) rVar;
                synchronized (lVar) {
                    lVar.f6632q = 1;
                }
            }
        }
        try {
            InterfaceC0319z b8 = this.f4584a.b(A4);
            C1538z a5 = g6.f14965c.a();
            C1513A c1513a = g6.f14965c;
            if (c1513a.f14906a == -9223372036854775807L) {
                a5.f15549a = this.f4587d;
            }
            if (c1513a.f14909d == -3.4028235E38f) {
                a5.f15552d = this.f4590g;
            }
            if (c1513a.f14910e == -3.4028235E38f) {
                a5.f15553e = this.f4591h;
            }
            if (c1513a.f14907b == -9223372036854775807L) {
                a5.f15550b = this.f4588e;
            }
            if (c1513a.f14908c == -9223372036854775807L) {
                a5.f15551c = this.f4589f;
            }
            C1513A c1513a2 = new C1513A(a5);
            if (!c1513a2.equals(g6.f14965c)) {
                F1.L l6 = new F1.L();
                List emptyList = Collections.emptyList();
                c3.f0 f0Var2 = c3.f0.f8859r;
                u1.C c5 = u1.C.f14928d;
                ?? obj3 = new Object();
                C1536x c1536x = g6.f14967e;
                obj3.f15512a = c1536x.f15526b;
                obj3.f15513b = c1536x.f15528d;
                obj3.f15514c = c1536x.f15529e;
                obj3.f15515d = c1536x.f15530f;
                obj3.f15516e = c1536x.f15531g;
                String str3 = g6.f14963a;
                u1.J j7 = g6.f14966d;
                g6.f14965c.a();
                u1.C c6 = g6.f14968f;
                u1.B b9 = g6.f14964b;
                if (b9 != null) {
                    String str4 = b9.f14924f;
                    String str5 = b9.f14920b;
                    Uri uri2 = b9.f14919a;
                    List list2 = b9.f14923e;
                    ?? r11 = b9.f14925g;
                    Object obj4 = b9.f14926h;
                    C1537y c1537y = b9.f14921c;
                    if (c1537y != null) {
                        ?? obj5 = new Object();
                        obj2 = obj4;
                        obj5.f2282d = c1537y.f15541a;
                        obj5.f2283e = c1537y.f15542b;
                        obj5.f2284f = c1537y.f15543c;
                        obj5.f2279a = c1537y.f15544d;
                        obj5.f2280b = c1537y.f15545e;
                        obj5.f2281c = c1537y.f15546f;
                        obj5.f2285g = c1537y.f15547g;
                        obj5.f2286h = c1537y.f15548h;
                        l5 = obj5;
                    } else {
                        obj2 = obj4;
                        l5 = new F1.L();
                    }
                    C1533u c1533u2 = b9.f14922d;
                    j5 = b9.f14927i;
                    str = str5;
                    uri = uri2;
                    str2 = str4;
                    list = list2;
                    f0Var = r11;
                    obj = obj2;
                    c1533u = c1533u2;
                    l6 = l5;
                } else {
                    j5 = -9223372036854775807L;
                    list = emptyList;
                    f0Var = f0Var2;
                    uri = null;
                    str = null;
                    c1533u = null;
                    str2 = null;
                    obj = null;
                }
                C1538z a6 = c1513a2.a();
                x1.c.i(((Uri) l6.f2283e) == null || ((UUID) l6.f2282d) != null);
                if (uri != null) {
                    b6 = new u1.B(uri, str, ((UUID) l6.f2282d) != null ? l6.a() : null, c1533u, list, str2, f0Var, obj, j5);
                } else {
                    b6 = null;
                }
                if (str3 == null) {
                    str3 = "";
                }
                String str6 = str3;
                C1536x a7 = obj3.a();
                C1513A a8 = a6.a();
                if (j7 == null) {
                    j7 = u1.J.f15004J;
                }
                g6 = new u1.G(str6, a7, b6, a8, j7, c6);
            }
            AbstractC0295a g7 = b8.g(g6);
            AbstractC0582K abstractC0582K = g6.f14964b.f14925g;
            if (!abstractC0582K.isEmpty()) {
                AbstractC0295a[] abstractC0295aArr = new AbstractC0295a[abstractC0582K.size() + 1];
                boolean z4 = false;
                abstractC0295aArr[0] = g7;
                int i7 = 0;
                while (i7 < abstractC0582K.size()) {
                    if (this.f4592i) {
                        C1529p c1529p = new C1529p();
                        c1529p.f15406m = u1.M.i(((u1.F) abstractC0582K.get(i7)).f14950b);
                        c1529p.f15397d = ((u1.F) abstractC0582K.get(i7)).f14951c;
                        c1529p.f15398e = ((u1.F) abstractC0582K.get(i7)).f14952d;
                        c1529p.f15399f = ((u1.F) abstractC0582K.get(i7)).f14953e;
                        c1529p.f15395b = ((u1.F) abstractC0582K.get(i7)).f14954f;
                        c1529p.f15394a = ((u1.F) abstractC0582K.get(i7)).f14955g;
                        P p4 = new P(this.f4585b, new E1.b(this, 2, new C1530q(c1529p)));
                        int i8 = i7 + 1;
                        String uri3 = ((u1.F) abstractC0582K.get(i7)).f14949a.toString();
                        C1534v c1534v = new C1534v();
                        F1.L l7 = new F1.L();
                        List emptyList2 = Collections.emptyList();
                        c3.f0 f0Var3 = c3.f0.f8859r;
                        C1538z c1538z2 = new C1538z();
                        u1.C c7 = u1.C.f14928d;
                        Uri parse = uri3 == null ? null : Uri.parse(uri3);
                        x1.c.i((((Uri) l7.f2283e) == null || ((UUID) l7.f2282d) != null) ? true : z4);
                        if (parse != null) {
                            c1538z = c1538z2;
                            b5 = new u1.B(parse, null, ((UUID) l7.f2282d) != null ? new C1537y(l7) : null, null, emptyList2, null, f0Var3, null, -9223372036854775807L);
                        } else {
                            c1538z = c1538z2;
                            b5 = null;
                        }
                        abstractC0295aArr[i8] = p4.g(new u1.G("", new C1535w(c1534v), b5, new C1513A(c1538z), u1.J.f15004J, c7));
                        i5 = 1;
                    } else {
                        InterfaceC0006g interfaceC0006g = this.f4585b;
                        interfaceC0006g.getClass();
                        i5 = 1;
                        abstractC0295aArr[i7 + 1] = new e0((u1.F) abstractC0582K.get(i7), interfaceC0006g, new C0045i(15));
                    }
                    i7 += i5;
                    z4 = false;
                }
                g7 = new H(abstractC0295aArr);
            }
            AbstractC0295a abstractC0295a = g7;
            C1536x c1536x2 = g6.f14967e;
            long j8 = c1536x2.f15526b;
            if (j8 != 0 || c1536x2.f15528d != Long.MIN_VALUE || c1536x2.f15530f) {
                abstractC0295a = new C0300f(abstractC0295a, j8, c1536x2.f15528d, !c1536x2.f15531g, c1536x2.f15529e, c1536x2.f15530f);
            }
            g6.f14964b.getClass();
            if (g6.f14964b.f14922d != null) {
                x1.c.x("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            }
            return abstractC0295a;
        } catch (ClassNotFoundException e5) {
            throw new IllegalStateException(e5);
        }
    }
}

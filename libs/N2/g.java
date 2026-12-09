package N2;

import C3.l;
import K3.m;
import K3.o;
import K3.v;
import N3.AbstractC0413s;
import N3.AbstractC0419y;
import e1.AbstractC0672c;
import java.io.Closeable;
import java.io.EOFException;
import java.io.Flushable;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import r4.A;
import r4.B;
import r4.InterfaceC1393i;
import r4.n;
import r4.y;

/* loaded from: classes.dex */
public final class g implements Closeable, Flushable {

    /* renamed from: D, reason: collision with root package name */
    public static final m f5995D = new m("[a-z0-9_-]{1,120}");

    /* renamed from: A, reason: collision with root package name */
    public boolean f5996A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f5997B;

    /* renamed from: C, reason: collision with root package name */
    public final e f5998C;

    /* renamed from: n, reason: collision with root package name */
    public final y f5999n;

    /* renamed from: o, reason: collision with root package name */
    public final long f6000o;

    /* renamed from: p, reason: collision with root package name */
    public final y f6001p;

    /* renamed from: q, reason: collision with root package name */
    public final y f6002q;

    /* renamed from: r, reason: collision with root package name */
    public final y f6003r;

    /* renamed from: s, reason: collision with root package name */
    public final LinkedHashMap f6004s;

    /* renamed from: t, reason: collision with root package name */
    public final S3.c f6005t;

    /* renamed from: u, reason: collision with root package name */
    public long f6006u;

    /* renamed from: v, reason: collision with root package name */
    public int f6007v;

    /* renamed from: w, reason: collision with root package name */
    public InterfaceC1393i f6008w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f6009x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f6010y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f6011z;

    public g(long j5, AbstractC0413s abstractC0413s, n nVar, y yVar) {
        this.f5999n = yVar;
        this.f6000o = j5;
        if (j5 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0".toString());
        }
        this.f6001p = yVar.d("journal");
        this.f6002q = yVar.d("journal.tmp");
        this.f6003r = yVar.d("journal.bkp");
        this.f6004s = new LinkedHashMap(0, 0.75f, true);
        this.f6005t = AbstractC0419y.a(AbstractC0672c.x(AbstractC0419y.b(), abstractC0413s.V(1, null)));
        this.f5998C = new e(nVar);
    }

    public static void C(String str) {
        m mVar = f5995D;
        mVar.getClass();
        l.f(str, "input");
        if (mVar.f4697n.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + str + '\"').toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0119, code lost:
    
        if ((r9.f6007v >= 2000) != false) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0112 A[Catch: all -> 0x0036, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0011, B:11:0x0018, B:13:0x0020, B:16:0x0030, B:26:0x003f, B:28:0x0057, B:29:0x0074, B:31:0x0082, B:33:0x0089, B:36:0x005d, B:38:0x006d, B:40:0x00a9, B:42:0x00b0, B:45:0x00b5, B:47:0x00c6, B:50:0x00cb, B:51:0x0107, B:53:0x0112, B:59:0x011b, B:60:0x00e3, B:62:0x00f8, B:64:0x0104, B:67:0x0099, B:69:0x0120, B:70:0x012b), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(N2.g r9, G1.A r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: N2.g.b(N2.g, G1.A, boolean):void");
    }

    public final void A(c cVar) {
        InterfaceC1393i interfaceC1393i;
        int i5 = cVar.f5988h;
        String str = cVar.f5981a;
        if (i5 > 0 && (interfaceC1393i = this.f6008w) != null) {
            interfaceC1393i.K("DIRTY");
            interfaceC1393i.w(32);
            interfaceC1393i.K(str);
            interfaceC1393i.w(10);
            interfaceC1393i.flush();
        }
        if (cVar.f5988h > 0 || cVar.f5987g != null) {
            cVar.f5986f = true;
            return;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            this.f5998C.e((y) cVar.f5983c.get(i6));
            long j5 = this.f6006u;
            long[] jArr = cVar.f5982b;
            this.f6006u = j5 - jArr[i6];
            jArr[i6] = 0;
        }
        this.f6007v++;
        InterfaceC1393i interfaceC1393i2 = this.f6008w;
        if (interfaceC1393i2 != null) {
            interfaceC1393i2.K("REMOVE");
            interfaceC1393i2.w(32);
            interfaceC1393i2.K(str);
            interfaceC1393i2.w(10);
        }
        this.f6004s.remove(str);
        if (this.f6007v >= 2000) {
            j();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        A(r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void B() {
        /*
            r4 = this;
        L0:
            long r0 = r4.f6006u
            long r2 = r4.f6000o
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L27
            java.util.LinkedHashMap r0 = r4.f6004s
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
        L12:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L26
            java.lang.Object r1 = r0.next()
            N2.c r1 = (N2.c) r1
            boolean r2 = r1.f5986f
            if (r2 != 0) goto L12
            r4.A(r1)
            goto L0
        L26:
            return
        L27:
            r0 = 0
            r4.f5996A = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: N2.g.B():void");
    }

    public final synchronized void F() {
        Throwable th;
        try {
            InterfaceC1393i interfaceC1393i = this.f6008w;
            if (interfaceC1393i != null) {
                interfaceC1393i.close();
            }
            A m2 = e3.f.m(this.f5998C.k(this.f6002q));
            try {
                m2.K("libcore.io.DiskLruCache");
                m2.w(10);
                m2.K("1");
                m2.w(10);
                m2.M(1);
                m2.w(10);
                m2.M(2);
                m2.w(10);
                m2.w(10);
                for (c cVar : this.f6004s.values()) {
                    if (cVar.f5987g != null) {
                        m2.K("DIRTY");
                        m2.w(32);
                        m2.K(cVar.f5981a);
                        m2.w(10);
                    } else {
                        m2.K("CLEAN");
                        m2.w(32);
                        m2.K(cVar.f5981a);
                        for (long j5 : cVar.f5982b) {
                            m2.w(32);
                            m2.M(j5);
                        }
                        m2.w(10);
                    }
                }
                try {
                    m2.close();
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                try {
                    m2.close();
                } catch (Throwable th4) {
                    AbstractC0672c.k(th3, th4);
                }
                th = th3;
            }
            if (th != null) {
                throw th;
            }
            if (this.f5998C.f(this.f6001p)) {
                this.f5998C.b(this.f6001p, this.f6003r);
                this.f5998C.b(this.f6002q, this.f6001p);
                this.f5998C.e(this.f6003r);
            } else {
                this.f5998C.b(this.f6002q, this.f6001p);
            }
            this.f6008w = o();
            this.f6007v = 0;
            this.f6009x = false;
            this.f5997B = false;
        } catch (Throwable th5) {
            throw th5;
        }
    }

    public final void c() {
        if (!(!this.f6011z)) {
            throw new IllegalStateException("cache is closed".toString());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.f6010y && !this.f6011z) {
                for (c cVar : (c[]) this.f6004s.values().toArray(new c[0])) {
                    G1.A a5 = cVar.f5987g;
                    if (a5 != null) {
                        c cVar2 = (c) a5.f2691b;
                        if (l.a(cVar2.f5987g, a5)) {
                            cVar2.f5986f = true;
                        }
                    }
                }
                B();
                AbstractC0419y.d(this.f6005t, null);
                InterfaceC1393i interfaceC1393i = this.f6008w;
                l.c(interfaceC1393i);
                interfaceC1393i.close();
                this.f6008w = null;
                this.f6011z = true;
                return;
            }
            this.f6011z = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized G1.A f(String str) {
        try {
            c();
            C(str);
            i();
            c cVar = (c) this.f6004s.get(str);
            if ((cVar != null ? cVar.f5987g : null) != null) {
                return null;
            }
            if (cVar != null && cVar.f5988h != 0) {
                return null;
            }
            if (!this.f5996A && !this.f5997B) {
                InterfaceC1393i interfaceC1393i = this.f6008w;
                l.c(interfaceC1393i);
                interfaceC1393i.K("DIRTY");
                interfaceC1393i.w(32);
                interfaceC1393i.K(str);
                interfaceC1393i.w(10);
                interfaceC1393i.flush();
                if (this.f6009x) {
                    return null;
                }
                if (cVar == null) {
                    cVar = new c(this, str);
                    this.f6004s.put(str, cVar);
                }
                G1.A a5 = new G1.A(this, cVar);
                cVar.f5987g = a5;
                return a5;
            }
            j();
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Flushable
    public final synchronized void flush() {
        if (this.f6010y) {
            c();
            B();
            InterfaceC1393i interfaceC1393i = this.f6008w;
            l.c(interfaceC1393i);
            interfaceC1393i.flush();
        }
    }

    public final synchronized d g(String str) {
        d a5;
        c();
        C(str);
        i();
        c cVar = (c) this.f6004s.get(str);
        if (cVar != null && (a5 = cVar.a()) != null) {
            boolean z4 = true;
            this.f6007v++;
            InterfaceC1393i interfaceC1393i = this.f6008w;
            l.c(interfaceC1393i);
            interfaceC1393i.K("READ");
            interfaceC1393i.w(32);
            interfaceC1393i.K(str);
            interfaceC1393i.w(10);
            if (this.f6007v < 2000) {
                z4 = false;
            }
            if (z4) {
                j();
            }
            return a5;
        }
        return null;
    }

    public final synchronized void i() {
        try {
            if (this.f6010y) {
                return;
            }
            this.f5998C.e(this.f6002q);
            if (this.f5998C.f(this.f6003r)) {
                if (this.f5998C.f(this.f6001p)) {
                    this.f5998C.e(this.f6003r);
                } else {
                    this.f5998C.b(this.f6003r, this.f6001p);
                }
            }
            if (this.f5998C.f(this.f6001p)) {
                try {
                    x();
                    q();
                    this.f6010y = true;
                    return;
                } catch (IOException unused) {
                    try {
                        close();
                        m4.d.x(this.f5998C, this.f5999n);
                        this.f6011z = false;
                    } catch (Throwable th) {
                        this.f6011z = false;
                        throw th;
                    }
                }
            }
            F();
            this.f6010y = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void j() {
        AbstractC0419y.s(this.f6005t, null, null, new f(this, null), 3);
    }

    public final A o() {
        e eVar = this.f5998C;
        eVar.getClass();
        y yVar = this.f6001p;
        l.f(yVar, "file");
        return e3.f.m(new h(eVar.a(yVar), new b(0, this)));
    }

    public final void q() {
        Iterator it = this.f6004s.values().iterator();
        long j5 = 0;
        while (it.hasNext()) {
            c cVar = (c) it.next();
            int i5 = 0;
            if (cVar.f5987g == null) {
                while (i5 < 2) {
                    j5 += cVar.f5982b[i5];
                    i5++;
                }
            } else {
                cVar.f5987g = null;
                while (i5 < 2) {
                    y yVar = (y) cVar.f5983c.get(i5);
                    e eVar = this.f5998C;
                    eVar.e(yVar);
                    eVar.e((y) cVar.f5984d.get(i5));
                    i5++;
                }
                it.remove();
            }
        }
        this.f6006u = j5;
    }

    public final void x() {
        B n5 = e3.f.n(this.f5998C.l(this.f6001p));
        try {
            String E4 = n5.E(Long.MAX_VALUE);
            String E5 = n5.E(Long.MAX_VALUE);
            String E6 = n5.E(Long.MAX_VALUE);
            String E7 = n5.E(Long.MAX_VALUE);
            String E8 = n5.E(Long.MAX_VALUE);
            if (!"libcore.io.DiskLruCache".equals(E4) || !"1".equals(E5) || !l.a(String.valueOf(1), E6) || !l.a(String.valueOf(2), E7) || E8.length() > 0) {
                throw new IOException("unexpected journal header: [" + E4 + ", " + E5 + ", " + E6 + ", " + E7 + ", " + E8 + ']');
            }
            int i5 = 0;
            while (true) {
                try {
                    z(n5.E(Long.MAX_VALUE));
                    i5++;
                } catch (EOFException unused) {
                    this.f6007v = i5 - this.f6004s.size();
                    if (n5.v()) {
                        this.f6008w = o();
                    } else {
                        F();
                    }
                    try {
                        n5.close();
                        th = null;
                    } catch (Throwable th) {
                        th = th;
                    }
                    if (th != null) {
                        throw th;
                    }
                    return;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                n5.close();
            } catch (Throwable th3) {
                AbstractC0672c.k(th, th3);
            }
        }
    }

    public final void z(String str) {
        String substring;
        int r02 = o.r0(str, ' ', 0, false, 6);
        if (r02 == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i5 = r02 + 1;
        int r03 = o.r0(str, ' ', i5, false, 4);
        LinkedHashMap linkedHashMap = this.f6004s;
        if (r03 == -1) {
            substring = str.substring(i5);
            l.e(substring, "substring(...)");
            if (r02 == 6 && v.g0(false, str, "REMOVE")) {
                linkedHashMap.remove(substring);
                return;
            }
        } else {
            substring = str.substring(i5, r03);
            l.e(substring, "substring(...)");
        }
        Object obj = linkedHashMap.get(substring);
        if (obj == null) {
            obj = new c(this, substring);
            linkedHashMap.put(substring, obj);
        }
        c cVar = (c) obj;
        if (r03 == -1 || r02 != 5 || !v.g0(false, str, "CLEAN")) {
            if (r03 == -1 && r02 == 5 && v.g0(false, str, "DIRTY")) {
                cVar.f5987g = new G1.A(this, cVar);
                return;
            } else {
                if (r03 != -1 || r02 != 4 || !v.g0(false, str, "READ")) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        String substring2 = str.substring(r03 + 1);
        l.e(substring2, "substring(...)");
        List E02 = o.E0(substring2, new char[]{' '});
        cVar.f5985e = true;
        cVar.f5987g = null;
        int size = E02.size();
        cVar.f5989i.getClass();
        if (size != 2) {
            throw new IOException("unexpected journal line: " + E02);
        }
        try {
            int size2 = E02.size();
            for (int i6 = 0; i6 < size2; i6++) {
                cVar.f5982b[i6] = Long.parseLong((String) E02.get(i6));
            }
        } catch (NumberFormatException unused) {
            throw new IOException("unexpected journal line: " + E02);
        }
    }
}

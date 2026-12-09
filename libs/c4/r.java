package c4;

import G.C0182k;
import b4.AbstractC0551c;
import d.F;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class r extends E3.a implements Z3.c, Z3.a {

    /* renamed from: j, reason: collision with root package name */
    public final AbstractC0551c f8966j;

    /* renamed from: k, reason: collision with root package name */
    public final x f8967k;

    /* renamed from: l, reason: collision with root package name */
    public final u f8968l;

    /* renamed from: m, reason: collision with root package name */
    public final F f8969m;

    /* renamed from: n, reason: collision with root package name */
    public int f8970n;

    /* renamed from: o, reason: collision with root package name */
    public final b4.k f8971o;

    /* renamed from: p, reason: collision with root package name */
    public final l f8972p;

    public r(AbstractC0551c abstractC0551c, x xVar, u uVar, Y3.g gVar, W1.d dVar) {
        C3.l.f(abstractC0551c, "json");
        C3.l.f(uVar, "lexer");
        C3.l.f(gVar, "descriptor");
        this.f8966j = abstractC0551c;
        this.f8967k = xVar;
        this.f8968l = uVar;
        this.f8969m = abstractC0551c.f8698b;
        this.f8970n = -1;
        b4.k kVar = abstractC0551c.f8697a;
        this.f8971o = kVar;
        this.f8972p = kVar.f8729f ? null : new l(gVar);
    }

    @Override // E3.a, Z3.c
    public final double B() {
        u uVar = this.f8968l;
        String l5 = uVar.l();
        try {
            double parseDouble = Double.parseDouble(l5);
            if (this.f8966j.f8697a.f8734k || !(Double.isInfinite(parseDouble) || Double.isNaN(parseDouble))) {
                return parseDouble;
            }
            m.m(uVar, Double.valueOf(parseDouble));
            throw null;
        } catch (IllegalArgumentException unused) {
            u.q(uVar, "Failed to parse type 'double' for input '" + l5 + '\'', 0, null, 6);
            throw null;
        }
    }

    @Override // E3.a, Z3.c
    public final Z3.c C(Y3.g gVar) {
        C3.l.f(gVar, "descriptor");
        return t.a(gVar) ? new i(this.f8968l, this.f8966j) : this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0012, code lost:
    
        if (r6.e() == 0) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (t(r6) != (-1)) goto L23;
     */
    @Override // E3.a, Z3.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(Y3.g r6) {
        /*
            r5 = this;
            java.lang.String r0 = "descriptor"
            C3.l.f(r6, r0)
            b4.c r0 = r5.f8966j
            b4.k r1 = r0.f8697a
            boolean r1 = r1.f8725b
            r2 = -1
            if (r1 == 0) goto L1a
            int r1 = r6.e()
            if (r1 != 0) goto L1a
        L14:
            int r1 = r5.t(r6)
            if (r1 != r2) goto L14
        L1a:
            c4.u r6 = r5.f8968l
            boolean r1 = r6.y()
            if (r1 == 0) goto L30
            b4.k r0 = r0.f8697a
            boolean r0 = r0.f8737n
            if (r0 == 0) goto L29
            goto L30
        L29:
            java.lang.String r0 = ""
            c4.m.i(r6, r0)
            r6 = 0
            throw r6
        L30:
            c4.x r0 = r5.f8967k
            char r0 = r0.f8998o
            r6.i(r0)
            java.lang.Object r6 = r6.f8985p
            G.k r6 = (G.C0182k) r6
            int r0 = r6.f2630o
            java.lang.Object r1 = r6.f2632q
            int[] r1 = (int[]) r1
            r3 = r1[r0]
            r4 = -2
            if (r3 != r4) goto L4b
            r1[r0] = r2
            int r0 = r0 + r2
            r6.f2630o = r0
        L4b:
            int r0 = r6.f2630o
            if (r0 == r2) goto L52
            int r0 = r0 + r2
            r6.f2630o = r0
        L52:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c4.r.a(Y3.g):void");
    }

    @Override // Z3.a
    public final F b() {
        return this.f8969m;
    }

    @Override // E3.a, Z3.c
    public final Z3.a c(Y3.g gVar) {
        C3.l.f(gVar, "descriptor");
        AbstractC0551c abstractC0551c = this.f8966j;
        x l5 = m.l(gVar, abstractC0551c);
        u uVar = this.f8968l;
        C0182k c0182k = (C0182k) uVar.f8985p;
        c0182k.getClass();
        int i5 = c0182k.f2630o + 1;
        c0182k.f2630o = i5;
        Object[] objArr = (Object[]) c0182k.f2631p;
        if (i5 == objArr.length) {
            int i6 = i5 * 2;
            Object[] copyOf = Arrays.copyOf(objArr, i6);
            C3.l.e(copyOf, "copyOf(...)");
            c0182k.f2631p = copyOf;
            int[] copyOf2 = Arrays.copyOf((int[]) c0182k.f2632q, i6);
            C3.l.e(copyOf2, "copyOf(...)");
            c0182k.f2632q = copyOf2;
        }
        ((Object[]) c0182k.f2631p)[i5] = gVar;
        uVar.i(l5.f8997n);
        if (uVar.u() != 4) {
            int ordinal = l5.ordinal();
            return (ordinal == 1 || ordinal == 2 || ordinal == 3) ? new r(this.f8966j, l5, this.f8968l, gVar, null) : (this.f8967k == l5 && abstractC0551c.f8697a.f8729f) ? this : new r(this.f8966j, l5, this.f8968l, gVar, null);
        }
        u.q(uVar, "Unexpected leading comma", 0, null, 6);
        throw null;
    }

    @Override // E3.a, Z3.c
    public final long f() {
        return this.f8968l.j();
    }

    @Override // E3.a, Z3.c
    public final int h(Y3.g gVar) {
        C3.l.f(gVar, "enumDescriptor");
        String x4 = x();
        String concat = " at path ".concat(((C0182k) this.f8968l.f8985p).m());
        AbstractC0551c abstractC0551c = this.f8966j;
        C3.l.f(gVar, "<this>");
        C3.l.f(abstractC0551c, "json");
        C3.l.f(x4, "name");
        C3.l.f(concat, "suffix");
        int h5 = m.h(gVar, abstractC0551c, x4);
        if (h5 != -3) {
            return h5;
        }
        throw new IllegalArgumentException(gVar.b() + " does not contain element with name '" + x4 + '\'' + concat);
    }

    @Override // E3.a, Z3.c
    public final boolean i() {
        boolean z4;
        boolean z5;
        u uVar = this.f8968l;
        int x4 = uVar.x();
        String str = (String) uVar.f8987r;
        if (x4 == str.length()) {
            u.q(uVar, "EOF", 0, null, 6);
            throw null;
        }
        if (str.charAt(x4) == '\"') {
            x4++;
            z4 = true;
        } else {
            z4 = false;
        }
        int w4 = uVar.w(x4);
        if (w4 >= str.length() || w4 == -1) {
            u.q(uVar, "EOF", 0, null, 6);
            throw null;
        }
        int i5 = w4 + 1;
        int charAt = str.charAt(w4) | ' ';
        if (charAt == 102) {
            uVar.e(i5, "alse");
            z5 = false;
        } else {
            if (charAt != 116) {
                u.q(uVar, "Expected valid boolean literal prefix, but had '" + uVar.l() + '\'', 0, null, 6);
                throw null;
            }
            uVar.e(i5, "rue");
            z5 = true;
        }
        if (z4) {
            if (uVar.f8984o == str.length()) {
                u.q(uVar, "EOF", 0, null, 6);
                throw null;
            }
            if (str.charAt(uVar.f8984o) != '\"') {
                u.q(uVar, "Expected closing quotation mark", 0, null, 6);
                throw null;
            }
            uVar.f8984o++;
        }
        return z5;
    }

    @Override // E3.a, Z3.c
    public final boolean j() {
        l lVar = this.f8972p;
        return ((lVar != null ? lVar.f8949b : false) || this.f8968l.z(true)) ? false : true;
    }

    @Override // E3.a, Z3.c
    public final char k() {
        u uVar = this.f8968l;
        String l5 = uVar.l();
        if (l5.length() == 1) {
            return l5.charAt(0);
        }
        u.q(uVar, "Expected single char, but got '" + l5 + '\'', 0, null, 6);
        throw null;
    }

    public final b4.m o0() {
        return new q(this.f8966j.f8697a, this.f8968l).c();
    }

    @Override // E3.a, Z3.a
    public final Object r(Y3.g gVar, int i5, W3.a aVar, Object obj) {
        C3.l.f(gVar, "descriptor");
        C3.l.f(aVar, "deserializer");
        boolean z4 = this.f8967k == x.f8993r && (i5 & 1) == 0;
        u uVar = this.f8968l;
        if (z4) {
            C0182k c0182k = (C0182k) uVar.f8985p;
            int[] iArr = (int[]) c0182k.f2632q;
            int i6 = c0182k.f2630o;
            if (iArr[i6] == -2) {
                ((Object[]) c0182k.f2631p)[i6] = n.f8951a;
            }
        }
        Object r5 = super.r(gVar, i5, aVar, obj);
        if (z4) {
            C0182k c0182k2 = (C0182k) uVar.f8985p;
            int[] iArr2 = (int[]) c0182k2.f2632q;
            int i7 = c0182k2.f2630o;
            if (iArr2[i7] != -2) {
                int i8 = i7 + 1;
                c0182k2.f2630o = i8;
                Object[] objArr = (Object[]) c0182k2.f2631p;
                if (i8 == objArr.length) {
                    int i9 = i8 * 2;
                    Object[] copyOf = Arrays.copyOf(objArr, i9);
                    C3.l.e(copyOf, "copyOf(...)");
                    c0182k2.f2631p = copyOf;
                    int[] copyOf2 = Arrays.copyOf((int[]) c0182k2.f2632q, i9);
                    C3.l.e(copyOf2, "copyOf(...)");
                    c0182k2.f2632q = copyOf2;
                }
            }
            Object[] objArr2 = (Object[]) c0182k2.f2631p;
            int i10 = c0182k2.f2630o;
            objArr2[i10] = r5;
            ((int[]) c0182k2.f2632q)[i10] = -2;
        }
        return r5;
    }

    @Override // E3.a, Z3.c
    public final int s() {
        u uVar = this.f8968l;
        long j5 = uVar.j();
        int i5 = (int) j5;
        if (j5 == i5) {
            return i5;
        }
        u.q(uVar, "Failed to parse int for input '" + j5 + '\'', 0, null, 6);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:133:0x0126, code lost:
    
        r1 = r12.f8948a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x012a, code lost:
    
        if (r10 >= 64) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x012c, code lost:
    
        r1.f8163c |= 1 << r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0135, code lost:
    
        r3 = (r10 >>> 6) - 1;
        r1 = r1.f8164d;
        r1[r3] = (1 << (r10 & 63)) | r1[r3];
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // Z3.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int t(Y3.g r20) {
        /*
            Method dump skipped, instructions count: 699
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c4.r.t(Y3.g):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011d  */
    @Override // E3.a, Z3.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object u(W3.a r9) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c4.r.u(W3.a):java.lang.Object");
    }

    @Override // E3.a, Z3.c
    public final byte v() {
        u uVar = this.f8968l;
        long j5 = uVar.j();
        byte b5 = (byte) j5;
        if (j5 == b5) {
            return b5;
        }
        u.q(uVar, "Failed to parse byte for input '" + j5 + '\'', 0, null, 6);
        throw null;
    }

    @Override // E3.a, Z3.c
    public final short w() {
        u uVar = this.f8968l;
        long j5 = uVar.j();
        short s5 = (short) j5;
        if (j5 == s5) {
            return s5;
        }
        u.q(uVar, "Failed to parse short for input '" + j5 + '\'', 0, null, 6);
        throw null;
    }

    @Override // E3.a, Z3.c
    public final String x() {
        boolean z4 = this.f8971o.f8726c;
        u uVar = this.f8968l;
        return z4 ? uVar.m() : uVar.k();
    }

    @Override // E3.a, Z3.c
    public final float y() {
        u uVar = this.f8968l;
        String l5 = uVar.l();
        try {
            float parseFloat = Float.parseFloat(l5);
            if (this.f8966j.f8697a.f8734k || !(Float.isInfinite(parseFloat) || Float.isNaN(parseFloat))) {
                return parseFloat;
            }
            m.m(uVar, Float.valueOf(parseFloat));
            throw null;
        } catch (IllegalArgumentException unused) {
            u.q(uVar, "Failed to parse type 'float' for input '" + l5 + '\'', 0, null, 6);
            throw null;
        }
    }
}

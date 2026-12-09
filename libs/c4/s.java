package c4;

import I1.A;
import a4.f0;
import b4.AbstractC0551c;
import d.F;

/* loaded from: classes.dex */
public final class s extends J2.a {

    /* renamed from: j, reason: collision with root package name */
    public final e f8973j;

    /* renamed from: k, reason: collision with root package name */
    public final AbstractC0551c f8974k;

    /* renamed from: l, reason: collision with root package name */
    public final x f8975l;

    /* renamed from: m, reason: collision with root package name */
    public final s[] f8976m;

    /* renamed from: n, reason: collision with root package name */
    public final F f8977n;

    /* renamed from: o, reason: collision with root package name */
    public final b4.k f8978o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f8979p;

    /* renamed from: q, reason: collision with root package name */
    public String f8980q;

    /* renamed from: r, reason: collision with root package name */
    public String f8981r;

    public s(e eVar, AbstractC0551c abstractC0551c, x xVar, s[] sVarArr) {
        C3.l.f(eVar, "composer");
        C3.l.f(abstractC0551c, "json");
        C3.l.f(xVar, "mode");
        this.f8973j = eVar;
        this.f8974k = abstractC0551c;
        this.f8975l = xVar;
        this.f8976m = sVarArr;
        this.f8977n = abstractC0551c.f8698b;
        this.f8978o = abstractC0551c.f8697a;
        int ordinal = xVar.ordinal();
        if (sVarArr != null) {
            s sVar = sVarArr[ordinal];
            if (sVar == null && sVar == this) {
                return;
            }
            sVarArr[ordinal] = this;
        }
    }

    @Override // J2.a
    public final void T(Y3.g gVar, int i5) {
        C3.l.f(gVar, "descriptor");
        int ordinal = this.f8975l.ordinal();
        boolean z4 = true;
        e eVar = this.f8973j;
        if (ordinal == 1) {
            if (!eVar.f8939a) {
                eVar.i(',');
            }
            eVar.f();
            return;
        }
        if (ordinal == 2) {
            if (eVar.f8939a) {
                this.f8979p = true;
                eVar.f();
                return;
            }
            if (i5 % 2 == 0) {
                eVar.i(',');
                eVar.f();
            } else {
                eVar.i(':');
                eVar.o();
                z4 = false;
            }
            this.f8979p = z4;
            return;
        }
        if (ordinal == 3) {
            if (i5 == 0) {
                this.f8979p = true;
            }
            if (i5 == 1) {
                eVar.i(',');
                eVar.o();
                this.f8979p = false;
                return;
            }
            return;
        }
        if (!eVar.f8939a) {
            eVar.i(',');
        }
        eVar.f();
        AbstractC0551c abstractC0551c = this.f8974k;
        C3.l.f(abstractC0551c, "json");
        m.k(gVar, abstractC0551c);
        r(gVar.f(i5));
        eVar.i(':');
        eVar.o();
    }

    @Override // J2.a, Z3.b
    public final void a(Y3.g gVar) {
        C3.l.f(gVar, "descriptor");
        x xVar = this.f8975l;
        char c5 = xVar.f8998o;
        e eVar = this.f8973j;
        eVar.p();
        eVar.g();
        eVar.i(xVar.f8998o);
    }

    @Override // Z3.d
    public final F b() {
        return this.f8977n;
    }

    @Override // J2.a, Z3.d
    public final Z3.b c(Y3.g gVar) {
        s sVar;
        C3.l.f(gVar, "descriptor");
        AbstractC0551c abstractC0551c = this.f8974k;
        x l5 = m.l(gVar, abstractC0551c);
        char c5 = l5.f8997n;
        e eVar = this.f8973j;
        eVar.i(c5);
        eVar.e();
        String str = this.f8980q;
        if (str != null) {
            String str2 = this.f8981r;
            if (str2 == null) {
                str2 = gVar.b();
            }
            eVar.f();
            r(str);
            eVar.i(':');
            eVar.o();
            r(str2);
            this.f8980q = null;
            this.f8981r = null;
        }
        if (this.f8975l == l5) {
            return this;
        }
        s[] sVarArr = this.f8976m;
        return (sVarArr == null || (sVar = sVarArr[l5.ordinal()]) == null) ? new s(eVar, abstractC0551c, l5, sVarArr) : sVar;
    }

    @Override // Z3.d
    public final void d() {
        this.f8973j.l("null");
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0049, code lost:
    
        if (C3.l.a(r1, Y3.k.f7901p) == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        if (r1.f8739p != b4.EnumC0549a.f8693n) goto L23;
     */
    @Override // J2.a, Z3.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(W3.a r6, java.lang.Object r7) {
        /*
            r5 = this;
            java.lang.String r0 = "serializer"
            C3.l.f(r6, r0)
            b4.c r0 = r5.f8974k
            b4.k r1 = r0.f8697a
            boolean r2 = r1.f8732i
            if (r2 == 0) goto L12
            r6.serialize(r5, r7)
            goto L91
        L12:
            boolean r2 = r6 instanceof W3.d
            r3 = 0
            if (r2 == 0) goto L1e
            b4.a r1 = r1.f8739p
            b4.a r4 = b4.EnumC0549a.f8693n
            if (r1 == r4) goto L54
            goto L4b
        L1e:
            b4.a r1 = r1.f8739p
            int r1 = r1.ordinal()
            if (r1 == 0) goto L54
            r4 = 1
            if (r1 == r4) goto L33
            r0 = 2
            if (r1 != r0) goto L2d
            goto L54
        L2d:
            D0.e r6 = new D0.e
            r6.<init>()
            throw r6
        L33:
            Y3.g r1 = r6.getDescriptor()
            m4.l r1 = r1.c()
            Y3.k r4 = Y3.k.f7898m
            boolean r4 = C3.l.a(r1, r4)
            if (r4 != 0) goto L4b
            Y3.k r4 = Y3.k.f7901p
            boolean r1 = C3.l.a(r1, r4)
            if (r1 == 0) goto L54
        L4b:
            Y3.g r1 = r6.getDescriptor()
            java.lang.String r0 = c4.m.f(r1, r0)
            goto L55
        L54:
            r0 = r3
        L55:
            if (r2 == 0) goto L80
            W3.d r6 = (W3.d) r6
            if (r7 != 0) goto L7c
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "Value for serializer "
            r7.<init>(r0)
            Y3.g r6 = r6.getDescriptor()
            r7.append(r6)
            java.lang.String r6 = " should always be non-null. Please report issue to the kotlinx.serialization tracker."
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
        L7c:
            q0.c.x(r6, r5, r7)
            throw r3
        L80:
            if (r0 == 0) goto L8e
            Y3.g r1 = r6.getDescriptor()
            java.lang.String r1 = r1.b()
            r5.f8980q = r0
            r5.f8981r = r1
        L8e:
            r6.serialize(r5, r7)
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c4.s.e(W3.a, java.lang.Object):void");
    }

    @Override // J2.a, Z3.b
    public final void f(Y3.g gVar, int i5, Object obj) {
        f0 f0Var = f0.f8120a;
        C3.l.f(gVar, "descriptor");
        if (obj != null || this.f8978o.f8729f) {
            super.f(gVar, i5, obj);
        }
    }

    @Override // J2.a, Z3.d
    public final void g(Y3.g gVar, int i5) {
        C3.l.f(gVar, "enumDescriptor");
        r(gVar.f(i5));
    }

    @Override // J2.a, Z3.d
    public final void h(double d5) {
        boolean z4 = this.f8979p;
        e eVar = this.f8973j;
        if (z4) {
            r(String.valueOf(d5));
        } else {
            ((A) eVar.f8940b).s(String.valueOf(d5));
        }
        if (this.f8978o.f8734k) {
            return;
        }
        if (Double.isInfinite(d5) || Double.isNaN(d5)) {
            throw m.a(Double.valueOf(d5), ((A) eVar.f8940b).toString());
        }
    }

    @Override // J2.a, Z3.d
    public final void i(short s5) {
        if (this.f8979p) {
            r(String.valueOf((int) s5));
        } else {
            this.f8973j.m(s5);
        }
    }

    @Override // J2.a, Z3.d
    public final Z3.d j(Y3.g gVar) {
        C3.l.f(gVar, "descriptor");
        boolean a5 = t.a(gVar);
        x xVar = this.f8975l;
        AbstractC0551c abstractC0551c = this.f8974k;
        e eVar = this.f8973j;
        if (a5) {
            if (!(eVar instanceof g)) {
                eVar = new g((A) eVar.f8940b, this.f8979p);
            }
            return new s(eVar, abstractC0551c, xVar, null);
        }
        if (gVar.g() && gVar.equals(b4.n.f8740a)) {
            if (!(eVar instanceof f)) {
                eVar = new f((A) eVar.f8940b, this.f8979p);
            }
            return new s(eVar, abstractC0551c, xVar, null);
        }
        if (this.f8980q != null) {
            this.f8981r = gVar.b();
        }
        return this;
    }

    @Override // J2.a, Z3.d
    public final void k(byte b5) {
        if (this.f8979p) {
            r(String.valueOf((int) b5));
        } else {
            this.f8973j.h(b5);
        }
    }

    @Override // J2.a, Z3.d
    public final void l(boolean z4) {
        if (this.f8979p) {
            r(String.valueOf(z4));
        } else {
            ((A) this.f8973j.f8940b).s(String.valueOf(z4));
        }
    }

    @Override // J2.a, Z3.d
    public final void m(int i5) {
        if (this.f8979p) {
            r(String.valueOf(i5));
        } else {
            this.f8973j.j(i5);
        }
    }

    @Override // J2.a, Z3.d
    public final void n(float f5) {
        boolean z4 = this.f8979p;
        e eVar = this.f8973j;
        if (z4) {
            r(String.valueOf(f5));
        } else {
            ((A) eVar.f8940b).s(String.valueOf(f5));
        }
        if (this.f8978o.f8734k) {
            return;
        }
        if (Float.isInfinite(f5) || Float.isNaN(f5)) {
            throw m.a(Float.valueOf(f5), ((A) eVar.f8940b).toString());
        }
    }

    @Override // J2.a, Z3.b
    public final boolean o(Y3.g gVar) {
        C3.l.f(gVar, "descriptor");
        return this.f8978o.f8724a;
    }

    @Override // J2.a, Z3.d
    public final void p(long j5) {
        if (this.f8979p) {
            r(String.valueOf(j5));
        } else {
            this.f8973j.k(j5);
        }
    }

    @Override // J2.a, Z3.d
    public final void q(char c5) {
        r(String.valueOf(c5));
    }

    @Override // J2.a, Z3.d
    public final void r(String str) {
        C3.l.f(str, "value");
        this.f8973j.n(str);
    }
}

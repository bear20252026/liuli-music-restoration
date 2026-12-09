package s0;

import f0.C0699c;
import j3.C0853D;
import java.util.ArrayList;
import java.util.List;
import m.AbstractC1008m;
import m.C1007l;
import n.AbstractC1140a;
import p3.C1314v;
import s.C1415b;
import t0.C1499b;
import w0.InterfaceC1650t;
import y0.AbstractC1753f;
import y0.AbstractC1760m;
import y0.Y;
import y0.j0;

/* renamed from: s0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1472g extends C1415b {

    /* renamed from: b, reason: collision with root package name */
    public final Z.n f14615b;

    /* renamed from: c, reason: collision with root package name */
    public final C1499b f14616c;

    /* renamed from: d, reason: collision with root package name */
    public final C1007l f14617d;

    /* renamed from: e, reason: collision with root package name */
    public Y f14618e;

    /* renamed from: f, reason: collision with root package name */
    public C1473h f14619f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f14620g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f14621h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f14622i;

    /* JADX WARN: Type inference failed for: r3v1, types: [t0.b, java.lang.Object] */
    public C1472g(Z.n nVar) {
        super(1);
        this.f14615b = nVar;
        ?? obj = new Object();
        obj.f14791b = new long[2];
        this.f14616c = obj;
        this.f14617d = new C1007l(2);
        this.f14621h = true;
        this.f14622i = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r5v1, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r5v50, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v51 */
    /* JADX WARN: Type inference failed for: r5v52 */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17, types: [P.d] */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20, types: [P.d] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    @Override // s.C1415b
    public final boolean a(C1007l c1007l, InterfaceC1650t interfaceC1650t, C0853D c0853d, boolean z4) {
        C1007l c1007l2;
        C1499b c1499b;
        Object obj;
        boolean z5;
        boolean z6;
        boolean z7;
        C1473h c1473h;
        boolean z8;
        int i5;
        int i6;
        int i7;
        long j5;
        List list;
        boolean a5 = super.a(c1007l, interfaceC1650t, c0853d, z4);
        AbstractC1760m abstractC1760m = this.f14615b;
        if (!abstractC1760m.f7945z) {
            return true;
        }
        ?? r8 = 0;
        while (abstractC1760m != 0) {
            if (abstractC1760m instanceof j0) {
                this.f14618e = AbstractC1753f.r((j0) abstractC1760m, 16);
            } else if ((abstractC1760m.f7935p & 16) != 0 && (abstractC1760m instanceof AbstractC1760m)) {
                Z.n nVar = abstractC1760m.f17180B;
                int i8 = 0;
                abstractC1760m = abstractC1760m;
                r8 = r8;
                while (nVar != null) {
                    if ((nVar.f7935p & 16) != 0) {
                        i8++;
                        r8 = r8;
                        if (i8 == 1) {
                            abstractC1760m = nVar;
                        } else {
                            if (r8 == 0) {
                                r8 = new P.d(new Z.n[16]);
                            }
                            if (abstractC1760m != 0) {
                                r8.b(abstractC1760m);
                                abstractC1760m = 0;
                            }
                            r8.b(nVar);
                        }
                    }
                    nVar = nVar.f7938s;
                    abstractC1760m = abstractC1760m;
                    r8 = r8;
                }
                if (i8 == 1) {
                }
            }
            abstractC1760m = AbstractC1753f.f(r8);
        }
        int e5 = c1007l.e();
        int i9 = 0;
        while (true) {
            c1007l2 = this.f14617d;
            c1499b = this.f14616c;
            if (i9 >= e5) {
                break;
            }
            long b5 = c1007l.b(i9);
            q qVar = (q) c1007l.f(i9);
            if (c1499b.c(b5)) {
                long j6 = qVar.f14644g;
                if (C0699c.f(j6)) {
                    long j7 = qVar.f14640c;
                    if (C0699c.f(j7)) {
                        List list2 = qVar.f14648k;
                        C1314v c1314v = C1314v.f13647n;
                        if (list2 == null) {
                            list2 = c1314v;
                        }
                        ArrayList arrayList = new ArrayList(list2.size());
                        List list3 = qVar.f14648k;
                        i5 = e5;
                        if (list3 == null) {
                            list3 = c1314v;
                        }
                        int size = list3.size();
                        z8 = a5;
                        int i10 = 0;
                        while (i10 < size) {
                            int i11 = size;
                            C1469d c1469d = (C1469d) list3.get(i10);
                            long j8 = b5;
                            long j9 = c1469d.f14606b;
                            if (C0699c.f(j9)) {
                                list = list3;
                                Y y2 = this.f14618e;
                                C3.l.c(y2);
                                long f12 = y2.f1(interfaceC1650t, j9);
                                i7 = i9;
                                j5 = j7;
                                arrayList.add(new C1469d(c1469d.f14605a, f12, c1469d.f14607c));
                            } else {
                                i7 = i9;
                                j5 = j7;
                                list = list3;
                            }
                            i10++;
                            i9 = i7;
                            list3 = list;
                            size = i11;
                            j7 = j5;
                            b5 = j8;
                        }
                        i6 = i9;
                        Y y4 = this.f14618e;
                        C3.l.c(y4);
                        long f13 = y4.f1(interfaceC1650t, j6);
                        Y y5 = this.f14618e;
                        C3.l.c(y5);
                        q qVar2 = new q(qVar.f14638a, qVar.f14639b, y5.f1(interfaceC1650t, j7), qVar.f14641d, qVar.f14642e, qVar.f14643f, f13, qVar.f14645h, qVar.f14646i, arrayList, qVar.f14647j, qVar.f14649l);
                        qVar2.f14650m = qVar.f14650m;
                        c1007l2.c(b5, qVar2);
                        i9 = i6 + 1;
                        e5 = i5;
                        a5 = z8;
                    }
                }
            }
            z8 = a5;
            i5 = e5;
            i6 = i9;
            i9 = i6 + 1;
            e5 = i5;
            a5 = z8;
        }
        boolean z9 = a5;
        if (c1007l2.e() == 0) {
            c1499b.f14790a = 0;
            this.f14401a.g();
            return true;
        }
        for (int i12 = c1499b.f14790a - 1; -1 < i12; i12--) {
            long j10 = c1499b.f14791b[i12];
            if (c1007l.f11573n) {
                int i13 = c1007l.f11576q;
                long[] jArr = c1007l.f11574o;
                Object[] objArr = c1007l.f11575p;
                int i14 = 0;
                for (int i15 = 0; i15 < i13; i15++) {
                    Object obj2 = objArr[i15];
                    if (obj2 != AbstractC1008m.f11577a) {
                        if (i15 != i14) {
                            jArr[i14] = jArr[i15];
                            objArr[i14] = obj2;
                            objArr[i15] = null;
                        }
                        i14++;
                    }
                }
                c1007l.f11573n = false;
                c1007l.f11576q = i14;
            }
            if (AbstractC1140a.b(c1007l.f11574o, c1007l.f11576q, j10) < 0) {
                c1499b.e(i12);
            }
        }
        ArrayList arrayList2 = new ArrayList(c1007l2.e());
        int e6 = c1007l2.e();
        for (int i16 = 0; i16 < e6; i16++) {
            arrayList2.add(c1007l2.f(i16));
        }
        C1473h c1473h2 = new C1473h(arrayList2, c0853d);
        int size2 = arrayList2.size();
        int i17 = 0;
        while (true) {
            if (i17 >= size2) {
                obj = null;
                break;
            }
            obj = arrayList2.get(i17);
            if (c0853d.q(((q) obj).f14638a)) {
                break;
            }
            i17++;
        }
        q qVar3 = (q) obj;
        if (qVar3 != null) {
            boolean z10 = qVar3.f14641d;
            if (z4) {
                z5 = false;
                if (!this.f14621h && (z10 || qVar3.f14645h)) {
                    Y y6 = this.f14618e;
                    C3.l.c(y6);
                    boolean f5 = AbstractC1480o.f(qVar3, y6.f16036p);
                    z6 = true;
                    this.f14621h = !f5;
                    if (this.f14621h == this.f14620g && (AbstractC1480o.d(c1473h2.f14625c, 3) || AbstractC1480o.d(c1473h2.f14625c, 4) || AbstractC1480o.d(c1473h2.f14625c, 5))) {
                        c1473h2.f14625c = this.f14621h ? 4 : 5;
                    } else if (!AbstractC1480o.d(c1473h2.f14625c, 4) && this.f14620g && !this.f14622i) {
                        c1473h2.f14625c = 3;
                    } else if (AbstractC1480o.d(c1473h2.f14625c, 5) && this.f14621h && z10) {
                        c1473h2.f14625c = 3;
                    }
                }
            } else {
                z5 = false;
                this.f14621h = false;
            }
            z6 = true;
            if (this.f14621h == this.f14620g) {
            }
            if (!AbstractC1480o.d(c1473h2.f14625c, 4)) {
            }
            if (AbstractC1480o.d(c1473h2.f14625c, 5)) {
                c1473h2.f14625c = 3;
            }
        } else {
            z5 = false;
            z6 = true;
        }
        if (!z9 && AbstractC1480o.d(c1473h2.f14625c, 3) && (c1473h = this.f14619f) != null) {
            ?? r12 = c1473h.f14623a;
            int size3 = r12.size();
            ?? r5 = c1473h2.f14623a;
            if (size3 == r5.size()) {
                int size4 = r5.size();
                for (?? r7 = z5; r7 < size4; r7++) {
                    if (C0699c.b(((q) r12.get(r7)).f14640c, ((q) r5.get(r7)).f14640c)) {
                    }
                }
                z7 = z5;
                this.f14619f = c1473h2;
                return z7;
            }
        }
        z7 = z6;
        this.f14619f = c1473h2;
        return z7;
    }

    @Override // s.C1415b
    public final void c(C0853D c0853d) {
        super.c(c0853d);
        C1473h c1473h = this.f14619f;
        if (c1473h == null) {
            return;
        }
        this.f14620g = this.f14621h;
        List list = c1473h.f14623a;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            q qVar = (q) list.get(i5);
            boolean z4 = !qVar.f14641d;
            long j5 = qVar.f14638a;
            boolean z5 = !c0853d.q(j5);
            boolean z6 = !this.f14621h;
            if ((z4 && z5) || (z4 && z6)) {
                C1499b c1499b = this.f14616c;
                int i6 = c1499b.f14790a;
                int i7 = 0;
                while (true) {
                    if (i7 >= i6) {
                        break;
                    }
                    if (j5 == c1499b.f14791b[i7]) {
                        c1499b.e(i7);
                        break;
                    }
                    i7++;
                }
            }
        }
        this.f14621h = false;
        this.f14622i = AbstractC1480o.d(c1473h.f14625c, 5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [P.d] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [P.d] */
    public final void f() {
        P.d dVar = this.f14401a;
        int i5 = dVar.f6367p;
        if (i5 > 0) {
            Object[] objArr = dVar.f6365n;
            int i6 = 0;
            do {
                ((C1472g) objArr[i6]).f();
                i6++;
            } while (i6 < i5);
        }
        AbstractC1760m abstractC1760m = this.f14615b;
        ?? r42 = 0;
        while (abstractC1760m != 0) {
            if (abstractC1760m instanceof j0) {
                ((j0) abstractC1760m).k0();
            } else if ((abstractC1760m.f7935p & 16) != 0 && (abstractC1760m instanceof AbstractC1760m)) {
                Z.n nVar = abstractC1760m.f17180B;
                int i7 = 0;
                abstractC1760m = abstractC1760m;
                r42 = r42;
                while (nVar != null) {
                    if ((nVar.f7935p & 16) != 0) {
                        i7++;
                        r42 = r42;
                        if (i7 == 1) {
                            abstractC1760m = nVar;
                        } else {
                            if (r42 == 0) {
                                r42 = new P.d(new Z.n[16]);
                            }
                            if (abstractC1760m != 0) {
                                r42.b(abstractC1760m);
                                abstractC1760m = 0;
                            }
                            r42.b(nVar);
                        }
                    }
                    nVar = nVar.f7938s;
                    abstractC1760m = abstractC1760m;
                    r42 = r42;
                }
                if (i7 == 1) {
                }
            }
            abstractC1760m = AbstractC1753f.f(r42);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0092 A[LOOP:0: B:8:0x0090->B:9:0x0092, LOOP_END] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [P.d] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [P.d] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean g(j3.C0853D r15) {
        /*
            r14 = this;
            m.l r0 = r14.f14617d
            int r1 = r0.e()
            r2 = 0
            r3 = 1
            if (r1 != 0) goto Lc
            r1 = r3
            goto Ld
        Lc:
            r1 = r2
        Ld:
            r4 = 0
            if (r1 == 0) goto L13
        L10:
            r3 = r2
            goto L88
        L13:
            Z.n r1 = r14.f14615b
            boolean r5 = r1.f7945z
            if (r5 != 0) goto L1a
            goto L10
        L1a:
            s0.h r5 = r14.f14619f
            C3.l.c(r5)
            y0.Y r6 = r14.f14618e
            C3.l.c(r6)
            long r6 = r6.f16036p
            r8 = r1
            r9 = r4
        L28:
            if (r8 == 0) goto L71
            boolean r10 = r8 instanceof y0.j0
            if (r10 == 0) goto L36
            y0.j0 r8 = (y0.j0) r8
            s0.i r10 = s0.EnumC1474i.f14628p
            r8.Z(r5, r10, r6)
            goto L6c
        L36:
            int r10 = r8.f7935p
            r11 = 16
            r10 = r10 & r11
            if (r10 == 0) goto L6c
            boolean r10 = r8 instanceof y0.AbstractC1760m
            if (r10 == 0) goto L6c
            r10 = r8
            y0.m r10 = (y0.AbstractC1760m) r10
            Z.n r10 = r10.f17180B
            r12 = r2
        L47:
            if (r10 == 0) goto L69
            int r13 = r10.f7935p
            r13 = r13 & r11
            if (r13 == 0) goto L66
            int r12 = r12 + 1
            if (r12 != r3) goto L54
            r8 = r10
            goto L66
        L54:
            if (r9 != 0) goto L5d
            P.d r9 = new P.d
            Z.n[] r13 = new Z.n[r11]
            r9.<init>(r13)
        L5d:
            if (r8 == 0) goto L63
            r9.b(r8)
            r8 = r4
        L63:
            r9.b(r10)
        L66:
            Z.n r10 = r10.f7938s
            goto L47
        L69:
            if (r12 != r3) goto L6c
            goto L28
        L6c:
            Z.n r8 = y0.AbstractC1753f.f(r9)
            goto L28
        L71:
            boolean r1 = r1.f7945z
            if (r1 == 0) goto L88
            P.d r1 = r14.f14401a
            int r5 = r1.f6367p
            if (r5 <= 0) goto L88
            java.lang.Object[] r1 = r1.f6365n
            r6 = r2
        L7e:
            r7 = r1[r6]
            s0.g r7 = (s0.C1472g) r7
            r7.g(r15)
            int r6 = r6 + r3
            if (r6 < r5) goto L7e
        L88:
            r14.c(r15)
            int r15 = r0.f11576q
            java.lang.Object[] r1 = r0.f11575p
            r5 = r2
        L90:
            if (r5 >= r15) goto L97
            r1[r5] = r4
            int r5 = r5 + 1
            goto L90
        L97:
            r0.f11576q = r2
            r0.f11573n = r2
            r14.f14618e = r4
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.C1472g.g(j3.D):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r0v5, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [P.d] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [P.d] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10, types: [P.d] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [P.d] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final boolean h(C0853D c0853d, boolean z4) {
        P.d dVar;
        int i5;
        if (this.f14617d.e() == 0) {
            return false;
        }
        AbstractC1760m abstractC1760m = this.f14615b;
        if (!abstractC1760m.f7945z) {
            return false;
        }
        C1473h c1473h = this.f14619f;
        C3.l.c(c1473h);
        Y y2 = this.f14618e;
        C3.l.c(y2);
        long j5 = y2.f16036p;
        AbstractC1760m abstractC1760m2 = abstractC1760m;
        ?? r8 = 0;
        while (abstractC1760m2 != 0) {
            if (abstractC1760m2 instanceof j0) {
                ((j0) abstractC1760m2).Z(c1473h, EnumC1474i.f14626n, j5);
            } else if ((abstractC1760m2.f7935p & 16) != 0 && (abstractC1760m2 instanceof AbstractC1760m)) {
                Z.n nVar = abstractC1760m2.f17180B;
                int i6 = 0;
                abstractC1760m2 = abstractC1760m2;
                r8 = r8;
                while (nVar != null) {
                    if ((nVar.f7935p & 16) != 0) {
                        i6++;
                        r8 = r8;
                        if (i6 == 1) {
                            abstractC1760m2 = nVar;
                        } else {
                            if (r8 == 0) {
                                r8 = new P.d(new Z.n[16]);
                            }
                            if (abstractC1760m2 != 0) {
                                r8.b(abstractC1760m2);
                                abstractC1760m2 = 0;
                            }
                            r8.b(nVar);
                        }
                    }
                    nVar = nVar.f7938s;
                    abstractC1760m2 = abstractC1760m2;
                    r8 = r8;
                }
                if (i6 == 1) {
                }
            }
            abstractC1760m2 = AbstractC1753f.f(r8);
        }
        if (abstractC1760m.f7945z && (i5 = (dVar = this.f14401a).f6367p) > 0) {
            Object[] objArr = dVar.f6365n;
            int i7 = 0;
            do {
                C1472g c1472g = (C1472g) objArr[i7];
                C3.l.c(this.f14618e);
                c1472g.h(c0853d, z4);
                i7++;
            } while (i7 < i5);
        }
        if (abstractC1760m.f7945z) {
            ?? r14 = 0;
            while (abstractC1760m != 0) {
                if (abstractC1760m instanceof j0) {
                    ((j0) abstractC1760m).Z(c1473h, EnumC1474i.f14627o, j5);
                } else if ((abstractC1760m.f7935p & 16) != 0 && (abstractC1760m instanceof AbstractC1760m)) {
                    Z.n nVar2 = abstractC1760m.f17180B;
                    int i8 = 0;
                    abstractC1760m = abstractC1760m;
                    r14 = r14;
                    while (nVar2 != null) {
                        if ((nVar2.f7935p & 16) != 0) {
                            i8++;
                            r14 = r14;
                            if (i8 == 1) {
                                abstractC1760m = nVar2;
                            } else {
                                if (r14 == 0) {
                                    r14 = new P.d(new Z.n[16]);
                                }
                                if (abstractC1760m != 0) {
                                    r14.b(abstractC1760m);
                                    abstractC1760m = 0;
                                }
                                r14.b(nVar2);
                            }
                        }
                        nVar2 = nVar2.f7938s;
                        abstractC1760m = abstractC1760m;
                        r14 = r14;
                    }
                    if (i8 == 1) {
                    }
                }
                abstractC1760m = AbstractC1753f.f(r14);
            }
        }
        return true;
    }

    public final void i(long j5, m.v vVar) {
        C1499b c1499b = this.f14616c;
        int i5 = 0;
        if (c1499b.c(j5)) {
            Object[] objArr = vVar.f11622a;
            int i6 = vVar.f11623b;
            int i7 = 0;
            while (true) {
                if (i7 >= i6) {
                    i7 = -1;
                    break;
                } else if (equals(objArr[i7])) {
                    break;
                } else {
                    i7++;
                }
            }
            if (!(i7 >= 0)) {
                int i8 = c1499b.f14790a;
                int i9 = 0;
                while (true) {
                    if (i9 >= i8) {
                        break;
                    }
                    if (j5 == c1499b.f14791b[i9]) {
                        c1499b.e(i9);
                        break;
                    }
                    i9++;
                }
                this.f14617d.d(j5);
            }
        }
        P.d dVar = this.f14401a;
        int i10 = dVar.f6367p;
        if (i10 > 0) {
            Object[] objArr2 = dVar.f6365n;
            do {
                ((C1472g) objArr2[i5]).i(j5, vVar);
                i5++;
            } while (i5 < i10);
        }
    }

    public final String toString() {
        return "Node(pointerInputFilter=" + this.f14615b + ", children=" + this.f14401a + ", pointerIds=" + this.f14616c + ')';
    }
}

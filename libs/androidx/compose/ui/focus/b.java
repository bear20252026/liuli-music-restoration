package androidx.compose.ui.focus;

import B2.C0042f;
import B3.c;
import B3.e;
import C.A0;
import C.C0076h;
import C3.l;
import L.F;
import N.C0379u;
import P.d;
import X.r;
import Z.n;
import Z.o;
import c4.k;
import d.C0624B;
import e0.AbstractC0661d;
import e0.C0659b;
import e0.C0662e;
import e0.C0663f;
import e0.C0666i;
import e0.C0668k;
import e0.C0669l;
import e0.InterfaceC0664g;
import f0.C0700d;
import m.s;
import p.AbstractC1254i;
import y0.AbstractC1753f;
import y0.AbstractC1760m;
import y0.D;
import y0.Q;
import y0.m0;

/* loaded from: classes.dex */
public final class b implements InterfaceC0664g {

    /* renamed from: a, reason: collision with root package name */
    public final e f8446a;

    /* renamed from: b, reason: collision with root package name */
    public final c f8447b;

    /* renamed from: c, reason: collision with root package name */
    public final B3.a f8448c;

    /* renamed from: d, reason: collision with root package name */
    public final B3.a f8449d;

    /* renamed from: e, reason: collision with root package name */
    public final B3.a f8450e;

    /* renamed from: g, reason: collision with root package name */
    public final C0662e f8452g;

    /* renamed from: j, reason: collision with root package name */
    public s f8455j;

    /* renamed from: f, reason: collision with root package name */
    public final e0.s f8451f = new n();

    /* renamed from: h, reason: collision with root package name */
    public final C0042f f8453h = new C0042f(6, (byte) 0);

    /* renamed from: i, reason: collision with root package name */
    public final o f8454i = new FocusPropertiesElement(new C0669l()).i(new Q() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$2
        public final boolean equals(Object obj) {
            return obj == this;
        }

        public final int hashCode() {
            return b.this.f8451f.hashCode();
        }

        @Override // y0.Q
        public final n j() {
            return b.this.f8451f;
        }

        @Override // y0.Q
        public final /* bridge */ /* synthetic */ void k(n nVar) {
        }
    });

    /* JADX WARN: Type inference failed for: r10v1, types: [Z.n, e0.s] */
    public b(A0 a02, k kVar, A0 a03, C0624B c0624b, C0624B c0624b2, F f5) {
        this.f8446a = kVar;
        this.f8447b = a03;
        this.f8448c = c0624b;
        this.f8449d = c0624b2;
        this.f8450e = f5;
        this.f8452g = new C0662e(a02, new C0624B(0, this, b.class, "invalidateOwnerFocusState", "invalidateOwnerFocusState()V", 0, 3));
    }

    public final boolean b(int i5, boolean z4, boolean z5) {
        boolean e5;
        int c5;
        C0042f c0042f = this.f8453h;
        C0663f c0663f = C0663f.f9207q;
        try {
            if (c0042f.f581o) {
                C0042f.a(c0042f);
            }
            c0042f.f581o = true;
            ((d) c0042f.f583q).b(c0663f);
            e0.s sVar = this.f8451f;
            if (!z4 && ((c5 = AbstractC1254i.c(AbstractC0661d.u(sVar, i5))) == 1 || c5 == 2 || c5 == 3)) {
                e5 = false;
                if (e5 && z5) {
                    this.f8448c.a();
                }
                return e5;
            }
            e5 = AbstractC0661d.e(sVar, z4, true);
            if (e5) {
                this.f8448c.a();
            }
            return e5;
        } finally {
            C0042f.b(c0042f);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x038c, code lost:
    
        if (r7 == null) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x00a0, code lost:
    
        if (((((~r10) << 6) & r10) & (-9187201950435737472L)) == 0) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x00a2, code lost:
    
        r2 = r6.b(r7);
        r4 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x00aa, code lost:
    
        if (r6.f11609e != 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x00bd, code lost:
    
        if (((r6.f11605a[r2 >> 3] >> ((r2 & 7) << r8)) & 255) != 254) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x00c3, code lost:
    
        r2 = r6.f11607c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x00c7, code lost:
    
        if (r2 <= 8) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x00d7, code lost:
    
        if (java.lang.Long.compareUnsigned(r6.f11608d * 32, r2 * 25) > 0) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:375:0x00d9, code lost:
    
        r2 = r6.f11605a;
        r3 = r6.f11607c;
        r9 = r6.f11606b;
        m.AbstractC0990D.a(r2, r3);
        r10 = 0;
        r11 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x00e4, code lost:
    
        if (r10 == r3) goto L447;
     */
    /* JADX WARN: Code restructure failed: missing block: B:377:0x00e6, code lost:
    
        r15 = r10 >> 3;
        r20 = (r10 & 7) << 3;
        r16 = (r2[r15] >> r20) & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x00f6, code lost:
    
        if (r16 != r4) goto L448;
     */
    /* JADX WARN: Code restructure failed: missing block: B:381:0x0104, code lost:
    
        if (r16 == 254) goto L449;
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:0x0109, code lost:
    
        r14 = java.lang.Long.hashCode(r9[r10]) * (-862048943);
        r14 = (r14 ^ (r14 << 16)) >>> 7;
        r17 = r6.b(r14);
        r14 = r14 & r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x0130, code lost:
    
        if ((((r17 - r14) & r3) / 8) != (((r10 - r14) & r3) / 8)) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x0132, code lost:
    
        r2[r15] = ((r16 & 127) << r20) | (r2[r15] & (~(255 << r20)));
        r2[r2.length - 1] = (r2[0] & 72057594037927935L) | Long.MIN_VALUE;
        r10 = r10 + 1;
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:386:0x0155, code lost:
    
        r4 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:389:0x0159, code lost:
    
        r35 = r9;
        r4 = r17 >> 3;
        r8 = r2[r4];
        r5 = (r17 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:390:0x016f, code lost:
    
        if (((r8 >> r5) & 255) != 128) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:391:0x0171, code lost:
    
        r2[r4] = ((~(255 << r5)) & r8) | ((r16 & 127) << r5);
        r2[r15] = (r2[r15] & (~(255 << r20))) | (128 << r20);
        r35[r17] = r35[r10];
        r35[r10] = 0;
        r11 = r10;
        r36 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:392:0x01bc, code lost:
    
        r2[r2.length - 1] = (r2[0] & 72057594037927935L) | Long.MIN_VALUE;
        r10 = r10 + 1;
        r9 = r35;
        r12 = r36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:393:0x0196, code lost:
    
        r36 = r12;
        r2[r4] = ((r16 & 127) << r5) | (r8 & (~(255 << r5)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:394:0x01a6, code lost:
    
        if (r11 != (-1)) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:395:0x01a8, code lost:
    
        r11 = m.AbstractC0990D.b(r2, r10 + 1, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:396:0x01ae, code lost:
    
        r35[r11] = r35[r17];
        r35[r17] = r35[r10];
        r35[r10] = r35[r11];
        r10 = r10 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:398:0x0106, code lost:
    
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:401:0x00f8, code lost:
    
        r11 = r10;
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:404:0x01d2, code lost:
    
        r36 = r12;
        r6.f11609e = m.AbstractC0990D.c(r6.f11607c) - r6.f11608d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:405:0x0253, code lost:
    
        r5 = r6.b(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:406:0x025a, code lost:
    
        r6.f11608d++;
        r0 = r6.f11609e;
        r1 = r6.f11605a;
        r2 = r5 >> 3;
        r3 = r1[r2];
        r7 = (r5 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:407:0x0275, code lost:
    
        if (((r3 >> r7) & 255) != 128) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:408:0x0277, code lost:
    
        r8 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:409:0x027a, code lost:
    
        r6.f11609e = r0 - r8;
        r0 = r6.f11607c;
        r3 = (r3 & (~(255 << r7))) | (r36 << r7);
        r1[r2] = r3;
        r1[(((r5 - 7) & r0) + (r0 & 7)) >> 3] = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:410:0x0279, code lost:
    
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:411:0x01e1, code lost:
    
        r36 = r12;
        r0 = m.AbstractC0990D.e(r6.f11607c);
        r1 = r6.f11605a;
        r2 = r6.f11606b;
        r3 = r6.f11607c;
        r6.c(r0);
        r0 = r6.f11605a;
        r4 = r6.f11606b;
        r5 = r6.f11607c;
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:412:0x01f9, code lost:
    
        if (r8 >= r3) goto L456;
     */
    /* JADX WARN: Code restructure failed: missing block: B:414:0x020b, code lost:
    
        if (((r1[r8 >> 3] >> ((r8 & 7) << 3)) & 255) >= 128) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:415:0x020d, code lost:
    
        r9 = r2[r8];
        r11 = java.lang.Long.hashCode(r9) * (-862048943);
        r11 = r11 ^ (r11 << 16);
        r12 = r6.b(r11 >>> 7);
        r14 = r11 & 127;
        r11 = r12 >> 3;
        r13 = (r12 & 7) << 3;
        r20 = r1;
        r21 = r2;
        r1 = (r0[r11] & (~(255 << r13))) | (r14 << r13);
        r0[r11] = r1;
        r0[(((r12 - 7) & r5) + (r5 & 7)) >> 3] = r1;
        r4[r12] = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:417:0x024c, code lost:
    
        r8 = r8 + 1;
        r1 = r20;
        r2 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:418:0x0248, code lost:
    
        r20 = r1;
        r21 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:421:0x00bf, code lost:
    
        r36 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:422:0x0259, code lost:
    
        r5 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:443:0x031d, code lost:
    
        if (((r8 & ((~r8) << 6)) & (-9187201950435737472L)) == 0) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:446:0x031f, code lost:
    
        r12 = -1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x063b A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0648  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x04bd  */
    /* JADX WARN: Type inference failed for: r0v106 */
    /* JADX WARN: Type inference failed for: r0v107 */
    /* JADX WARN: Type inference failed for: r0v20, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r0v21, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v46, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r0v47, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v49 */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r0v51 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r2v42, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r2v48, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v50, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v56, types: [P.d] */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r2v59, types: [P.d] */
    /* JADX WARN: Type inference failed for: r2v84 */
    /* JADX WARN: Type inference failed for: r2v85 */
    /* JADX WARN: Type inference failed for: r2v86 */
    /* JADX WARN: Type inference failed for: r2v87 */
    /* JADX WARN: Type inference failed for: r2v88 */
    /* JADX WARN: Type inference failed for: r2v89 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v39, types: [P.d] */
    /* JADX WARN: Type inference failed for: r8v92 */
    /* JADX WARN: Type inference failed for: r8v93 */
    /* JADX WARN: Type inference failed for: r8v94 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean c(android.view.KeyEvent r40, B3.a r41) {
        /*
            Method dump skipped, instructions count: 1631
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.b.c(android.view.KeyEvent, B3.a):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [P.d] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [P.d] */
    /* JADX WARN: Type inference failed for: r6v9 */
    public final Boolean d(int i5, C0700d c0700d, c cVar) {
        e0.s sVar;
        e0.s sVar2;
        C0379u c0379u;
        boolean a5;
        e0.o oVar;
        e0.o oVar2;
        e0.s sVar3 = this.f8451f;
        e0.s g5 = AbstractC0661d.g(sVar3);
        int i6 = 4;
        B3.a aVar = this.f8450e;
        if (g5 != null) {
            T0.k kVar = (T0.k) aVar.a();
            C0668k P02 = g5.P0();
            if (C0659b.a(i5, 1)) {
                oVar = P02.f9218b;
            } else if (C0659b.a(i5, 2)) {
                oVar = P02.f9219c;
            } else if (C0659b.a(i5, 5)) {
                oVar = P02.f9220d;
            } else if (C0659b.a(i5, 6)) {
                oVar = P02.f9221e;
            } else if (C0659b.a(i5, 3)) {
                int ordinal = kVar.ordinal();
                if (ordinal == 0) {
                    oVar2 = P02.f9224h;
                } else {
                    if (ordinal != 1) {
                        throw new RuntimeException();
                    }
                    oVar2 = P02.f9225i;
                }
                if (oVar2 == e0.o.f9230b) {
                    oVar2 = null;
                }
                if (oVar2 == null) {
                    oVar = P02.f9222f;
                }
                oVar = oVar2;
            } else if (C0659b.a(i5, 4)) {
                int ordinal2 = kVar.ordinal();
                if (ordinal2 == 0) {
                    oVar2 = P02.f9225i;
                } else {
                    if (ordinal2 != 1) {
                        throw new RuntimeException();
                    }
                    oVar2 = P02.f9224h;
                }
                if (oVar2 == e0.o.f9230b) {
                    oVar2 = null;
                }
                if (oVar2 == null) {
                    oVar = P02.f9223g;
                }
                oVar = oVar2;
            } else if (C0659b.a(i5, 7)) {
                P02.f9226j.getClass();
                oVar = e0.o.f9230b;
            } else {
                if (!C0659b.a(i5, 8)) {
                    throw new IllegalStateException("invalid FocusDirection".toString());
                }
                P02.f9227k.getClass();
                oVar = e0.o.f9230b;
            }
            if (l.a(oVar, e0.o.f9231c)) {
                return null;
            }
            sVar = null;
            if (!l.a(oVar, e0.o.f9230b)) {
                return Boolean.valueOf(oVar.a(cVar));
            }
        } else {
            sVar = null;
            g5 = null;
        }
        T0.k kVar2 = (T0.k) aVar.a();
        C0076h c0076h = new C0076h(g5, this, cVar);
        if (C0659b.a(i5, 1) ? true : C0659b.a(i5, 2)) {
            if (C0659b.a(i5, 1)) {
                a5 = AbstractC0661d.k(sVar3, c0076h);
            } else {
                if (!C0659b.a(i5, 2)) {
                    throw new IllegalStateException("This function should only be used for 1-D focus search".toString());
                }
                a5 = AbstractC0661d.a(sVar3, c0076h);
            }
            return Boolean.valueOf(a5);
        }
        if (C0659b.a(i5, 3) ? true : C0659b.a(i5, 4) ? true : C0659b.a(i5, 5) ? true : C0659b.a(i5, 6)) {
            return AbstractC0661d.L(i5, c0076h, sVar3, c0700d);
        }
        if (C0659b.a(i5, 7)) {
            int ordinal3 = kVar2.ordinal();
            if (ordinal3 != 0) {
                if (ordinal3 != 1) {
                    throw new RuntimeException();
                }
                i6 = 3;
            }
            e0.s g6 = AbstractC0661d.g(sVar3);
            return g6 != null ? AbstractC0661d.L(i6, c0076h, g6, c0700d) : sVar;
        }
        if (!C0659b.a(i5, 8)) {
            throw new IllegalStateException(("Focus search invoked with invalid FocusDirection " + ((Object) C0659b.b(i5))).toString());
        }
        e0.s g7 = AbstractC0661d.g(sVar3);
        boolean z4 = false;
        if (g7 != null) {
            n nVar = g7.f7933n;
            if (!nVar.f7945z) {
                throw new IllegalStateException("visitAncestors called on an unattached node".toString());
            }
            n nVar2 = nVar.f7937r;
            D t4 = AbstractC1753f.t(g7);
            loop0: while (t4 != null) {
                if ((((n) t4.I.f5733f).f7936q & 1024) != 0) {
                    while (nVar2 != null) {
                        if ((nVar2.f7935p & 1024) != 0) {
                            n nVar3 = nVar2;
                            ?? r6 = sVar;
                            while (nVar3 != null) {
                                if (nVar3 instanceof e0.s) {
                                    e0.s sVar4 = (e0.s) nVar3;
                                    if (sVar4.P0().f9217a) {
                                        sVar2 = sVar4;
                                        break loop0;
                                    }
                                } else if ((nVar3.f7935p & 1024) != 0 && (nVar3 instanceof AbstractC1760m)) {
                                    n nVar4 = ((AbstractC1760m) nVar3).f17180B;
                                    int i7 = 0;
                                    r6 = r6;
                                    while (nVar4 != null) {
                                        if ((nVar4.f7935p & 1024) != 0) {
                                            i7++;
                                            r6 = r6;
                                            if (i7 == 1) {
                                                nVar3 = nVar4;
                                            } else {
                                                if (r6 == 0) {
                                                    r6 = new d(new n[16]);
                                                }
                                                if (nVar3 != null) {
                                                    r6.b(nVar3);
                                                    nVar3 = sVar;
                                                }
                                                r6.b(nVar4);
                                            }
                                        }
                                        nVar4 = nVar4.f7938s;
                                        r6 = r6;
                                    }
                                    if (i7 == 1) {
                                    }
                                }
                                nVar3 = AbstractC1753f.f(r6);
                            }
                        }
                        nVar2 = nVar2.f7937r;
                    }
                }
                t4 = t4.s();
                nVar2 = (t4 == null || (c0379u = t4.I) == null) ? sVar : (m0) c0379u.f5732e;
            }
        }
        sVar2 = sVar;
        if (sVar2 != null && !sVar2.equals(sVar3)) {
            z4 = ((Boolean) c0076h.invoke(sVar2)).booleanValue();
        }
        return Boolean.valueOf(z4);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [C3.w, java.lang.Object] */
    public final boolean e(int i5) {
        ?? obj = new Object();
        obj.f1301n = Boolean.FALSE;
        Boolean d5 = d(i5, (C0700d) this.f8449d.a(), new r(i5, 1, obj));
        if (d5 == null || obj.f1301n == null) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        if (d5.equals(bool) && l.a(obj.f1301n, bool)) {
            return true;
        }
        if (!(C0659b.a(i5, 1) ? true : C0659b.a(i5, 2))) {
            return ((Boolean) this.f8447b.invoke(new C0659b(i5))).booleanValue();
        }
        if (!b(i5, false, false)) {
            return false;
        }
        Boolean d6 = d(i5, null, new C0666i(i5, 0));
        return d6 != null ? d6.booleanValue() : false;
    }
}

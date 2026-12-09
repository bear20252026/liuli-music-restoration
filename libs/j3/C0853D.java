package j3;

import A1.C0010k;
import A1.InterfaceC0006g;
import A1.InterfaceC0007h;
import B2.C0042f;
import N.C0357i0;
import Q1.C0435g;
import Q1.C0439k;
import Q1.InterfaceC0436h;
import android.net.Uri;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import d.F;
import i1.C0822g;
import i1.C0823h;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import m1.C1059t;
import m1.C1060u;
import m1.InterfaceC1053n;
import s0.C1481p;
import v.AbstractC1557c;
import v2.C1582a;
import w0.InterfaceC1616J;
import w0.c0;
import w0.d0;
import w2.C1663B;
import w2.C1666E;
import w2.C1668G;
import w2.InterfaceC1662A;
import x.C1723x;
import y0.AbstractC1753f;
import y0.AbstractC1760m;
import y0.InterfaceC1763p;
import y0.K;
import y0.p0;
import z0.C1791D;

/* renamed from: j3.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0853D implements InterfaceC0006g, InterfaceC1053n, n2.m, InterfaceC0436h, InterfaceC1662A, d0, x1.b {

    /* renamed from: n, reason: collision with root package name */
    public Object f10393n;

    /* renamed from: o, reason: collision with root package name */
    public Object f10394o;

    public /* synthetic */ C0853D(Object obj, Object obj2) {
        this.f10393n = obj;
        this.f10394o = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [P.d] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [P.d] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public static void v(y0.D d5) {
        K k5 = d5.f16955J;
        int i5 = 0;
        if (k5.f17039c == 5 && !k5.f17041e && !k5.f17040d && !d5.f16962Q && d5.F()) {
            Z.n nVar = (Z.n) d5.I.f5733f;
            if ((nVar.f7936q & 256) != 0) {
                while (nVar != null) {
                    if ((nVar.f7935p & 256) != 0) {
                        AbstractC1760m abstractC1760m = nVar;
                        ?? r6 = 0;
                        while (abstractC1760m != 0) {
                            if (abstractC1760m instanceof InterfaceC1763p) {
                                InterfaceC1763p interfaceC1763p = (InterfaceC1763p) abstractC1760m;
                                interfaceC1763p.J(AbstractC1753f.r(interfaceC1763p, 256));
                            } else if ((abstractC1760m.f7935p & 256) != 0 && (abstractC1760m instanceof AbstractC1760m)) {
                                Z.n nVar2 = abstractC1760m.f17180B;
                                int i6 = 0;
                                abstractC1760m = abstractC1760m;
                                r6 = r6;
                                while (nVar2 != null) {
                                    if ((nVar2.f7935p & 256) != 0) {
                                        i6++;
                                        r6 = r6;
                                        if (i6 == 1) {
                                            abstractC1760m = nVar2;
                                        } else {
                                            if (r6 == 0) {
                                                r6 = new P.d(new Z.n[16]);
                                            }
                                            if (abstractC1760m != 0) {
                                                r6.b(abstractC1760m);
                                                abstractC1760m = 0;
                                            }
                                            r6.b(nVar2);
                                        }
                                    }
                                    nVar2 = nVar2.f7938s;
                                    abstractC1760m = abstractC1760m;
                                    r6 = r6;
                                }
                                if (i6 == 1) {
                                }
                            }
                            abstractC1760m = AbstractC1753f.f(r6);
                        }
                    }
                    if ((nVar.f7936q & 256) == 0) {
                        break;
                    } else {
                        nVar = nVar.f7938s;
                    }
                }
            }
        }
        d5.f16961P = false;
        P.d v4 = d5.v();
        int i7 = v4.f6367p;
        if (i7 > 0) {
            Object[] objArr = v4.f6365n;
            do {
                v((y0.D) objArr[i5]);
                i5++;
            } while (i5 < i7);
        }
    }

    public x1.a A() {
        File file = (File) this.f10393n;
        if (file.exists()) {
            File file2 = (File) this.f10394o;
            if (file2.exists()) {
                file.delete();
            } else if (!file.renameTo(file2)) {
                x1.c.x("AtomicFile", "Couldn't rename file " + file + " to backup file " + file2);
            }
        }
        try {
            return new x1.a(file);
        } catch (FileNotFoundException e5) {
            File parentFile = file.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                throw new IOException("Couldn't create " + file, e5);
            }
            try {
                return new x1.a(file);
            } catch (FileNotFoundException e6) {
                throw new IOException("Couldn't create " + file, e6);
            }
        }
    }

    @Override // w2.InterfaceC1662A
    public void c(x1.r rVar) {
        if (rVar.u() != 0 || (rVar.u() & 128) == 0) {
            return;
        }
        rVar.H(6);
        int a5 = rVar.a() / 4;
        int i5 = 0;
        while (true) {
            C1666E c1666e = (C1666E) this.f10394o;
            if (i5 >= a5) {
                c1666e.getClass();
                c1666e.f16202g.remove(0);
                return;
            }
            Q1.K k5 = (Q1.K) this.f10393n;
            rVar.e(k5.f6545d, 0, 4);
            k5.q(0);
            int i6 = k5.i(16);
            k5.t(3);
            if (i6 == 0) {
                k5.t(13);
            } else {
                int i7 = k5.i(13);
                if (c1666e.f16202g.get(i7) == null) {
                    c1666e.f16202g.put(i7, new C1663B(new c4.u(c1666e, i7)));
                    c1666e.f16208m++;
                }
            }
            i5++;
        }
    }

    @Override // w2.InterfaceC1662A
    public void d(x1.w wVar, Q1.q qVar, C1668G c1668g) {
    }

    @Override // m1.InterfaceC1053n
    public Object e() {
        return (m1.w) this.f10393n;
    }

    @Override // Q1.InterfaceC0436h
    public C0435g f(C0439k c0439k, long j5) {
        int a5;
        C0435g c0435g;
        long j6 = c0439k.f6622q;
        int min = (int) Math.min(20000L, c0439k.f6621p - j6);
        x1.r rVar = (x1.r) this.f10394o;
        rVar.D(min);
        c0439k.i(rVar.f16706a, 0, min, false);
        int i5 = -1;
        int i6 = -1;
        long j7 = -9223372036854775807L;
        while (rVar.a() >= 4) {
            if (V1.a.a(rVar.f16706a, rVar.f16707b) != 442) {
                rVar.H(1);
            } else {
                rVar.H(4);
                long c5 = w2.x.c(rVar);
                if (c5 != -9223372036854775807L) {
                    long b5 = ((x1.w) this.f10393n).b(c5);
                    if (b5 > j5) {
                        if (j7 == -9223372036854775807L) {
                            return new C0435g(-1, b5, j6);
                        }
                        c0435g = new C0435g(0, -9223372036854775807L, j6 + i6);
                    } else if (100000 + b5 > j5) {
                        c0435g = new C0435g(0, -9223372036854775807L, j6 + rVar.f16707b);
                    } else {
                        i6 = rVar.f16707b;
                        j7 = b5;
                    }
                    return c0435g;
                }
                int i7 = rVar.f16708c;
                if (rVar.a() >= 10) {
                    rVar.H(9);
                    int u4 = rVar.u() & 7;
                    if (rVar.a() >= u4) {
                        rVar.H(u4);
                        if (rVar.a() >= 4) {
                            if (V1.a.a(rVar.f16706a, rVar.f16707b) == 443) {
                                rVar.H(4);
                                int A4 = rVar.A();
                                if (rVar.a() < A4) {
                                    rVar.G(i7);
                                } else {
                                    rVar.H(A4);
                                }
                            }
                            while (true) {
                                if (rVar.a() < 4 || (a5 = V1.a.a(rVar.f16706a, rVar.f16707b)) == 442 || a5 == 441 || (a5 >>> 8) != 1) {
                                    break;
                                }
                                rVar.H(4);
                                if (rVar.a() < 2) {
                                    rVar.G(i7);
                                    break;
                                }
                                rVar.G(Math.min(rVar.f16708c, rVar.f16707b + rVar.A()));
                            }
                        } else {
                            rVar.G(i7);
                        }
                    } else {
                        rVar.G(i7);
                    }
                } else {
                    rVar.G(i7);
                }
                i5 = rVar.f16707b;
            }
        }
        return j7 != -9223372036854775807L ? new C0435g(-2, j7, j6 + i5) : C0435g.f6602d;
    }

    @Override // x1.b
    public g3.w g(byte[] bArr) {
        byte[] bArr2;
        B2.C c5 = (B2.C) this.f10394o;
        if (c5 == null || (bArr2 = (byte[]) c5.f451p) == null || !Arrays.equals(bArr2, bArr)) {
            g3.w g5 = ((x1.b) this.f10393n).g(bArr);
            this.f10394o = new B2.C(bArr, g5);
            return g5;
        }
        g3.w wVar = (g3.w) ((B2.C) this.f10394o).f452q;
        x1.c.j(wVar);
        return wVar;
    }

    @Override // m1.InterfaceC1053n
    public boolean i(CharSequence charSequence, int i5, int i6, C1059t c1059t) {
        if ((c1059t.f11885c & 4) > 0) {
            return true;
        }
        if (((m1.w) this.f10393n) == null) {
            this.f10393n = new m1.w(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((F) this.f10394o).getClass();
        ((m1.w) this.f10393n).setSpan(new C1060u(c1059t), i5, i6, 33);
        return true;
    }

    @Override // w0.d0
    public void j(c0 c0Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f10394o;
        linkedHashMap.clear();
        Iterator it = c0Var.f16059n.iterator();
        while (it.hasNext()) {
            Object b5 = ((C1723x) this.f10393n).b(it.next());
            Integer num = (Integer) linkedHashMap.get(b5);
            int intValue = num != null ? num.intValue() : 0;
            if (intValue == 7) {
                it.remove();
            } else {
                linkedHashMap.put(b5, Integer.valueOf(intValue + 1));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:196:0x0123, code lost:
    
        r1 = r5;
        r3 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x03a5, code lost:
    
        r0.addAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x0114, code lost:
    
        if (")".equals(v2.C1582a.b(r8, r11)) == false) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v16, types: [v2.b, java.lang.Object] */
    @Override // n2.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void k(byte[] r20, int r21, int r22, n2.l r23, x1.e r24) {
        /*
            Method dump skipped, instructions count: 1068
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j3.C0853D.k(byte[], int, int, n2.l, x1.e):void");
    }

    @Override // A1.InterfaceC0006g
    public InterfaceC0007h l() {
        return new C0852C(((InterfaceC0006g) this.f10393n).l(), ((InterfaceC0006g) this.f10394o).l());
    }

    @Override // n2.m
    public int m() {
        return 1;
    }

    @Override // w0.d0
    public boolean n(Object obj, Object obj2) {
        C1723x c1723x = (C1723x) this.f10393n;
        return C3.l.a(c1723x.b(obj), c1723x.b(obj2));
    }

    @Override // Q1.InterfaceC0436h
    public void o() {
        byte[] bArr = x1.y.f16725f;
        x1.r rVar = (x1.r) this.f10394o;
        rVar.getClass();
        rVar.E(bArr, bArr.length);
    }

    @Override // x1.b
    public g3.w p(Uri uri) {
        Uri uri2;
        B2.C c5 = (B2.C) this.f10394o;
        if (c5 == null || (uri2 = (Uri) c5.f450o) == null || !uri2.equals(uri)) {
            g3.w p4 = ((x1.b) this.f10393n).p(uri);
            this.f10394o = new B2.C(uri, p4);
            return p4;
        }
        g3.w wVar = (g3.w) ((B2.C) this.f10394o).f452q;
        x1.c.j(wVar);
        return wVar;
    }

    public boolean q(long j5) {
        Object obj;
        List list = (List) ((C0853D) this.f10394o).f10393n;
        int size = list.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i5);
            if (C1481p.a(((s0.s) obj).f14654a, j5)) {
                break;
            }
            i5++;
        }
        s0.s sVar = (s0.s) obj;
        if (sVar != null) {
            return sVar.f14661h;
        }
        return false;
    }

    public void r(y0.D d5, boolean z4) {
        C0042f c0042f = (C0042f) this.f10394o;
        C0042f c0042f2 = (C0042f) this.f10393n;
        if (z4) {
            c0042f2.c(d5);
            c0042f.c(d5);
        } else {
            if (c0042f2.e(d5)) {
                return;
            }
            c0042f.c(d5);
        }
    }

    public void s(int i5, C0822g c0822g, String str, Bundle bundle) {
        ((C1791D) this.f10394o).b(i5, c0822g, str, bundle);
    }

    public boolean t(y0.D d5, boolean z4) {
        boolean e5 = ((C0042f) this.f10393n).e(d5);
        return z4 ? e5 : e5 || ((C0042f) this.f10394o).e(d5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:371:0x0761, code lost:
    
        if (C3.l.a(m4.l.x(r0.f2163d, F0.p.f2199k), java.lang.Boolean.TRUE) == false) goto L384;
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x0763, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:394:0x07a9, code lost:
    
        if (r1 == false) goto L384;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0c49  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x05b3  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x061d  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0622  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0646  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0659  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x06e5  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x06f1  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0788 A[LOOP:9: B:376:0x076b->B:385:0x0788, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:386:0x078e A[EDGE_INSN: B:386:0x078e->B:387:0x078e BREAK  A[LOOP:9: B:376:0x076b->B:385:0x0788], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:404:0x07ca  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x07d6  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x07ef  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0801  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x08a0  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x091f  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x0953  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x09e1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:482:0x0a01  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x0a16  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x0a20  */
    /* JADX WARN: Removed duplicated region for block: B:505:0x0a5c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:512:0x0a7c  */
    /* JADX WARN: Removed duplicated region for block: B:515:0x0a91  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x0a9b  */
    /* JADX WARN: Removed duplicated region for block: B:527:0x0abf  */
    /* JADX WARN: Removed duplicated region for block: B:530:0x0acc  */
    /* JADX WARN: Removed duplicated region for block: B:533:0x0adf  */
    /* JADX WARN: Removed duplicated region for block: B:561:0x0bef  */
    /* JADX WARN: Removed duplicated region for block: B:564:0x0c0c  */
    /* JADX WARN: Removed duplicated region for block: B:567:0x0c16  */
    /* JADX WARN: Removed duplicated region for block: B:570:0x0c33  */
    /* JADX WARN: Removed duplicated region for block: B:573:0x0c3d  */
    /* JADX WARN: Removed duplicated region for block: B:575:0x0c39  */
    /* JADX WARN: Removed duplicated region for block: B:576:0x0c29  */
    /* JADX WARN: Removed duplicated region for block: B:577:0x0c12  */
    /* JADX WARN: Removed duplicated region for block: B:578:0x0bf3  */
    /* JADX WARN: Removed duplicated region for block: B:590:0x0ad0  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x08ad  */
    /* JADX WARN: Type inference failed for: r3v94, types: [p3.v] */
    /* JADX WARN: Type inference failed for: r3v95, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v96, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public i1.C0822g u(int r35) {
        /*
            Method dump skipped, instructions count: 3177
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j3.C0853D.u(int):i1.g");
    }

    public C0822g w() {
        return u(((C1791D) this.f10394o).f17335n);
    }

    public InterfaceC1616J x() {
        return (InterfaceC1616J) ((C0357i0) this.f10394o).getValue();
    }

    public boolean y() {
        return !(((p0) ((C0042f) this.f10394o).f583q).isEmpty() && ((p0) ((C0042f) this.f10393n).f583q).isEmpty());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:451:0x063c, code lost:
    
        if (r0 != 16) goto L407;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:21:0x0054. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0164 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x017c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:165:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x06fa  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x074f  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x0751  */
    /* JADX WARN: Type inference failed for: r9v28, types: [z0.b, z0.d] */
    /* JADX WARN: Type inference failed for: r9v34, types: [z0.b, z0.e] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:132:0x0161 -> B:76:0x0162). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean z(int r20, int r21, android.os.Bundle r22) {
        /*
            Method dump skipped, instructions count: 2038
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j3.C0853D.z(int, int, android.os.Bundle):boolean");
    }

    public C0853D(C0010k c0010k) {
        this.f10393n = c0010k;
    }

    public C0853D(int i5) {
        switch (i5) {
            case AbstractC1557c.f15656e /* 10 */:
                this.f10393n = new C0042f(7, (byte) 0);
                this.f10394o = new C0042f(7, (byte) 0);
                return;
            case 11:
            case 12:
            default:
                this.f10393n = new x1.r();
                this.f10394o = new C1582a();
                return;
            case 13:
                this.f10393n = new P.d(new y0.D[16]);
                return;
            case 14:
                this.f10393n = new C0823h(this);
                return;
            case 15:
                this.f10393n = new P.d(new Reference[16]);
                this.f10394o = new ReferenceQueue();
                return;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0853D(C1791D c1791d) {
        this(14);
        this.f10394o = c1791d;
    }
}

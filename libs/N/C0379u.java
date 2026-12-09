package N;

import android.os.Trace;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import m.C0987A;
import m.C1010o;
import p3.AbstractC1307o;
import y0.AbstractC1753f;
import y0.C1750c;
import y0.C1766t;
import y0.C1771y;
import y0.InterfaceC1769w;

/* renamed from: N.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0379u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5728a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f5729b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f5730c;

    /* renamed from: d, reason: collision with root package name */
    public Object f5731d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f5732e;

    /* renamed from: f, reason: collision with root package name */
    public Object f5733f;

    /* renamed from: g, reason: collision with root package name */
    public Object f5734g;

    /* renamed from: h, reason: collision with root package name */
    public Object f5735h;

    /* renamed from: i, reason: collision with root package name */
    public Object f5736i;

    public C0379u(y0.D d5) {
        this.f5728a = 1;
        this.f5729b = d5;
        C1766t c1766t = new C1766t(d5);
        this.f5730c = c1766t;
        this.f5731d = c1766t;
        y0.m0 m0Var = c1766t.f17201Y;
        this.f5732e = m0Var;
        this.f5733f = m0Var;
    }

    public static final void a(C0379u c0379u, Z.n nVar, y0.Y y2) {
        c0379u.getClass();
        for (Z.n nVar2 = nVar.f7937r; nVar2 != null; nVar2 = nVar2.f7937r) {
            if (nVar2 == y0.V.f17089a) {
                y0.D s5 = ((y0.D) c0379u.f5729b).s();
                y2.f17112B = s5 != null ? (C1766t) s5.I.f5730c : null;
                c0379u.f5731d = y2;
                return;
            } else {
                if ((nVar2.f7935p & 2) != 0) {
                    return;
                }
                nVar2.O0(y2);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [Z.n, y0.c] */
    public static Z.n b(Z.m mVar, Z.n nVar) {
        Z.n nVar2;
        if (mVar instanceof y0.Q) {
            nVar2 = ((y0.Q) mVar).j();
            nVar2.f7935p = y0.Z.g(nVar2);
        } else {
            ?? nVar3 = new Z.n();
            nVar3.f7935p = y0.Z.e(mVar);
            nVar3.f17134A = mVar;
            nVar3.f17136C = new HashSet();
            nVar2 = nVar3;
        }
        if (!(!nVar2.f7945z)) {
            e3.d.Y("A ModifierNodeElement cannot return an already attached node from create() ");
            throw null;
        }
        nVar2.f7941v = true;
        Z.n nVar4 = nVar.f7938s;
        if (nVar4 != null) {
            nVar4.f7937r = nVar2;
            nVar2.f7938s = nVar4;
        }
        nVar.f7938s = nVar2;
        nVar2.f7937r = nVar;
        return nVar2;
    }

    public static Z.n c(Z.n nVar) {
        boolean z4 = nVar.f7945z;
        if (z4) {
            m.u uVar = y0.Z.f17130a;
            if (!z4) {
                e3.d.Y("autoInvalidateRemovedNode called on unattached node");
                throw null;
            }
            y0.Z.b(nVar, -1, 2);
            nVar.M0();
            nVar.G0();
        }
        Z.n nVar2 = nVar.f7938s;
        Z.n nVar3 = nVar.f7937r;
        if (nVar2 != null) {
            nVar2.f7937r = nVar3;
            nVar.f7938s = null;
        }
        if (nVar3 != null) {
            nVar3.f7938s = nVar2;
            nVar.f7937r = null;
        }
        C3.l.c(nVar3);
        return nVar3;
    }

    public static void l(Z.m mVar, Z.m mVar2, Z.n nVar) {
        if ((mVar instanceof y0.Q) && (mVar2 instanceof y0.Q)) {
            y0.U u4 = y0.V.f17089a;
            C3.l.d(nVar, "null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe");
            ((y0.Q) mVar2).k(nVar);
            if (nVar.f7945z) {
                y0.Z.d(nVar);
                return;
            } else {
                nVar.f7942w = true;
                return;
            }
        }
        if (!(nVar instanceof C1750c)) {
            throw new IllegalStateException("Unknown Modifier.Node type".toString());
        }
        C1750c c1750c = (C1750c) nVar;
        if (c1750c.f7945z) {
            c1750c.Q0();
        }
        c1750c.f17134A = mVar2;
        c1750c.f7935p = y0.Z.e(mVar2);
        if (c1750c.f7945z) {
            c1750c.P0(false);
        }
        if (nVar.f7945z) {
            y0.Z.d(nVar);
        } else {
            nVar.f7942w = true;
        }
    }

    public void d() {
        Set set = (Set) this.f5729b;
        if (!set.isEmpty()) {
            Trace.beginSection("Compose:abandons");
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    z0 z0Var = (z0) it.next();
                    it.remove();
                    z0Var.b();
                }
            } finally {
                Trace.endSection();
            }
        }
    }

    public void e() {
        g(Integer.MIN_VALUE);
        ArrayList arrayList = (ArrayList) this.f5731d;
        boolean z4 = !arrayList.isEmpty();
        Set set = (Set) this.f5729b;
        if (z4) {
            Trace.beginSection("Compose:onForgotten");
            try {
                C0987A c0987a = (C0987A) this.f5734g;
                int size = arrayList.size();
                while (true) {
                    size--;
                    if (-1 >= size) {
                        break;
                    }
                    Object obj = arrayList.get(size);
                    if (obj instanceof z0) {
                        set.remove(obj);
                        ((z0) obj).d();
                    }
                    if (obj instanceof InterfaceC0360k) {
                        if (c0987a == null || !c0987a.c(obj)) {
                            ((InterfaceC0360k) obj).c();
                        } else {
                            ((InterfaceC0360k) obj).b();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ArrayList arrayList2 = (ArrayList) this.f5730c;
        if (!arrayList2.isEmpty()) {
            Trace.beginSection("Compose:onRemembered");
            try {
                int size2 = arrayList2.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    z0 z0Var = (z0) arrayList2.get(i5);
                    set.remove(z0Var);
                    z0Var.a();
                }
            } finally {
                Trace.endSection();
            }
        }
    }

    public boolean f(int i5) {
        return (i5 & ((Z.n) this.f5733f).f7936q) != 0;
    }

    public void g(int i5) {
        ArrayList arrayList = (ArrayList) this.f5733f;
        if (!arrayList.isEmpty()) {
            int i6 = 0;
            ArrayList arrayList2 = null;
            int i7 = 0;
            C1010o c1010o = null;
            C1010o c1010o2 = null;
            while (true) {
                C1010o c1010o3 = (C1010o) this.f5736i;
                if (i7 >= c1010o3.f11587b) {
                    break;
                }
                if (i5 <= c1010o3.c(i7)) {
                    Object remove = arrayList.remove(i7);
                    int d5 = c1010o3.d(i7);
                    int d6 = ((C1010o) this.f5735h).d(i7);
                    if (arrayList2 == null) {
                        arrayList2 = AbstractC1307o.Y(remove);
                        c1010o2 = new C1010o();
                        c1010o2.a(d5);
                        c1010o = new C1010o();
                        c1010o.a(d6);
                    } else {
                        C3.l.d(c1010o, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                        C3.l.d(c1010o2, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                        arrayList2.add(remove);
                        c1010o2.a(d5);
                        c1010o.a(d6);
                    }
                } else {
                    i7++;
                }
            }
            if (arrayList2 != null) {
                C3.l.d(c1010o, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                C3.l.d(c1010o2, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                int size = arrayList2.size() - 1;
                while (i6 < size) {
                    int i8 = i6 + 1;
                    int size2 = arrayList2.size();
                    for (int i9 = i8; i9 < size2; i9++) {
                        int c5 = c1010o2.c(i6);
                        int c6 = c1010o2.c(i9);
                        if (c5 < c6 || (c6 == c5 && c1010o.c(i6) < c1010o.c(i9))) {
                            Object obj = arrayList2.get(i6);
                            arrayList2.set(i6, arrayList2.get(i9));
                            arrayList2.set(i9, obj);
                            int c7 = c1010o.c(i6);
                            c1010o.e(i6, c1010o.c(i9));
                            c1010o.e(i9, c7);
                            int c8 = c1010o2.c(i6);
                            c1010o2.e(i6, c1010o2.c(i9));
                            c1010o2.e(i9, c8);
                        }
                    }
                    i6 = i8;
                }
                ((ArrayList) this.f5731d).addAll(arrayList2);
            }
        }
    }

    public void h(Object obj, int i5, int i6, int i7) {
        g(i5);
        if (i7 < 0 || i7 >= i5) {
            ((ArrayList) this.f5731d).add(obj);
            return;
        }
        ((ArrayList) this.f5733f).add(obj);
        ((C1010o) this.f5735h).a(i6);
        ((C1010o) this.f5736i).a(i7);
    }

    public void i() {
        for (Z.n nVar = (Z.n) this.f5733f; nVar != null; nVar = nVar.f7938s) {
            nVar.L0();
            if (nVar.f7941v) {
                y0.Z.a(nVar);
            }
            if (nVar.f7942w) {
                y0.Z.d(nVar);
            }
            nVar.f7941v = false;
            nVar.f7942w = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01b8, code lost:
    
        if (r10[r16 + r5] < r7) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01ba, code lost:
    
        r12[0] = r7;
        r0 = 1;
        r12[1] = r8;
        r12[2] = r3;
        r1 = 3;
        r12[3] = r15;
        r12[4] = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0232, code lost:
    
        r2 = r2 + 2;
        r22 = r22;
        r27 = r27;
        r14 = r26;
        r5 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01a4, code lost:
    
        r25 = r5;
        r26 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0188, code lost:
    
        r15 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0174, code lost:
    
        r3 = r11[(r2 + 1) + r16];
        r7 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0244, code lost:
    
        r1 = r1 + 1;
        r4 = r18;
        r15 = r19;
        r0 = r20;
        r2 = r23;
        r7 = r27;
        r5 = r5;
        r8 = r22;
        r3 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0154, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00c6, code lost:
    
        if (r10[(r15 + 1) + r16] > r10[(r15 - 1) + r16]) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0146, code lost:
    
        r23 = r2;
        r24 = r3;
        r27 = r7;
        r22 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0150, code lost:
    
        if ((r17 % 2) != 0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0152, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0155, code lost:
    
        r2 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0156, code lost:
    
        if (r2 > r1) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0158, code lost:
    
        if (r2 == r4) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x015a, code lost:
    
        if (r2 == r1) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0168, code lost:
    
        if (r11[(r2 + 1) + r16] >= r11[(r2 - 1) + r16]) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x016b, code lost:
    
        r3 = r11[(r2 - 1) + r16];
        r7 = r3 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x017b, code lost:
    
        r8 = r14 - ((r5 - r7) - r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0180, code lost:
    
        if (r1 == 0) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0182, code lost:
    
        if (r7 == r3) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0185, code lost:
    
        r15 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0189, code lost:
    
        if (r7 <= r13) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x018b, code lost:
    
        if (r8 <= r9) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x018d, code lost:
    
        r25 = r5;
        r26 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0199, code lost:
    
        if (r6.a(r7 - 1, r8 - 1) == false) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x019b, code lost:
    
        r7 = r7 - 1;
        r8 = r8 - 1;
        r5 = r25;
        r14 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01a8, code lost:
    
        r11[r16 + r2] = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01ac, code lost:
    
        if (r0 == false) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01ae, code lost:
    
        r5 = r17 - r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01b0, code lost:
    
        if (r5 < r4) goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01b2, code lost:
    
        if (r5 > r1) goto L171;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0136  */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object, y0.T] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void j(int r30, P.d r31, P.d r32, Z.n r33, boolean r34) {
        /*
            Method dump skipped, instructions count: 942
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: N.C0379u.j(int, P.d, P.d, Z.n, boolean):void");
    }

    public void k() {
        y0.D d5;
        C1771y c1771y;
        Z.n nVar = ((y0.m0) this.f5732e).f7937r;
        y0.Y y2 = (C1766t) this.f5730c;
        Z.n nVar2 = nVar;
        while (true) {
            d5 = (y0.D) this.f5729b;
            if (nVar2 == null) {
                break;
            }
            InterfaceC1769w g5 = AbstractC1753f.g(nVar2);
            if (g5 != null) {
                y0.Y y4 = nVar2.f7940u;
                if (y4 != null) {
                    C1771y c1771y2 = (C1771y) y4;
                    InterfaceC1769w interfaceC1769w = c1771y2.f17214Y;
                    c1771y2.w1(g5);
                    c1771y = c1771y2;
                    if (interfaceC1769w != nVar2) {
                        y0.d0 d0Var = c1771y2.f17126R;
                        c1771y = c1771y2;
                        if (d0Var != null) {
                            d0Var.invalidate();
                            c1771y = c1771y2;
                        }
                    }
                } else {
                    C1771y c1771y3 = new C1771y(d5, g5);
                    nVar2.O0(c1771y3);
                    c1771y = c1771y3;
                }
                y2.f17112B = c1771y;
                c1771y.f17111A = y2;
                y2 = c1771y;
            } else {
                nVar2.O0(y2);
            }
            nVar2 = nVar2.f7937r;
        }
        y0.D s5 = d5.s();
        y2.f17112B = s5 != null ? (C1766t) s5.I.f5730c : null;
        this.f5731d = y2;
    }

    public String toString() {
        switch (this.f5728a) {
            case 1:
                StringBuilder sb = new StringBuilder("[");
                Z.n nVar = (Z.n) this.f5733f;
                y0.m0 m0Var = (y0.m0) this.f5732e;
                if (nVar == m0Var) {
                    sb.append("]");
                } else {
                    while (true) {
                        if (nVar != null && nVar != m0Var) {
                            sb.append(String.valueOf(nVar));
                            if (nVar.f7938s == m0Var) {
                                sb.append("]");
                            } else {
                                sb.append(",");
                                nVar = nVar.f7938s;
                            }
                        }
                    }
                }
                String sb2 = sb.toString();
                C3.l.e(sb2, "StringBuilder().apply(builderAction).toString()");
                return sb2;
            default:
                return super.toString();
        }
    }

    public C0379u(Set set) {
        this.f5728a = 0;
        this.f5729b = set;
        this.f5730c = new ArrayList();
        this.f5731d = new ArrayList();
        this.f5732e = new ArrayList();
        this.f5733f = new ArrayList();
        this.f5735h = new C1010o();
        this.f5736i = new C1010o();
    }
}

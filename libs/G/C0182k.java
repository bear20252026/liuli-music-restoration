package G;

import A2.C0032v;
import D1.b0;
import D1.i0;
import K1.C0316w;
import Q1.AbstractC0430b;
import Q1.C0435g;
import Q1.C0439k;
import Q1.InterfaceC0436h;
import android.os.Handler;
import android.util.SparseArray;
import b3.C0544c;
import c3.AbstractC0576E;
import c3.AbstractC0584M;
import c3.AbstractC0586O;
import c3.C0583L;
import c3.k0;
import f1.AbstractC0703a;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import x.C1706g;
import x.InterfaceC1680A;
import x.InterfaceC1718s;
import z0.O0;
import z2.B0;
import z2.C1912s0;
import z2.L0;
import z2.RunnableC1897k0;

/* renamed from: G.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0182k implements InterfaceC0436h, InterfaceC1680A, g3.q {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f2629n;

    /* renamed from: o, reason: collision with root package name */
    public int f2630o;

    /* renamed from: p, reason: collision with root package name */
    public Object f2631p;

    /* renamed from: q, reason: collision with root package name */
    public Object f2632q;

    public /* synthetic */ C0182k(int i5, byte b5) {
        this.f2629n = i5;
    }

    public void a(int i5, InterfaceC1718s interfaceC1718s) {
        if (i5 < 0) {
            throw new IllegalArgumentException(AbstractC0703a.g("size should be >=0, but was ", i5).toString());
        }
        if (i5 == 0) {
            return;
        }
        C1706g c1706g = new C1706g(this.f2630o, i5, interfaceC1718s);
        this.f2630o += i5;
        ((P.d) this.f2631p).b(c1706g);
    }

    @Override // x.InterfaceC1680A
    public Object b(int i5) {
        int i6 = i5 - this.f2630o;
        if (i6 >= 0) {
            Object[] objArr = (Object[]) this.f2632q;
            C3.l.f(objArr, "<this>");
            if (i6 <= objArr.length - 1) {
                return objArr[i6];
            }
        }
        return null;
    }

    @Override // x.InterfaceC1680A
    public int c(Object obj) {
        m.u uVar = (m.u) this.f2631p;
        int c5 = uVar.c(obj);
        if (c5 >= 0) {
            return uVar.f11618c[c5];
        }
        return -1;
    }

    public AbstractC0584M d() {
        k0 k0Var;
        C0583L c0583l = (C0583L) this.f2632q;
        if (c0583l != null) {
            throw c0583l.a();
        }
        int i5 = this.f2630o;
        Object[] objArr = (Object[]) this.f2631p;
        if (i5 == 0) {
            k0Var = k0.f8881t;
        } else if (i5 == 1) {
            Objects.requireNonNull(objArr[0]);
            Objects.requireNonNull(objArr[1]);
            k0Var = new k0(1, null, objArr);
        } else {
            m4.l.n(i5, objArr.length >> 1);
            Object h5 = k0.h(objArr, i5, AbstractC0586O.i(i5), 0);
            if (h5 instanceof Object[]) {
                Object[] objArr2 = (Object[]) h5;
                this.f2632q = (C0583L) objArr2[2];
                Object obj = objArr2[0];
                int intValue = ((Integer) objArr2[1]).intValue();
                objArr = Arrays.copyOf(objArr, intValue * 2);
                h5 = obj;
                i5 = intValue;
            }
            k0Var = new k0(i5, h5, objArr);
        }
        C0583L c0583l2 = (C0583L) this.f2632q;
        if (c0583l2 == null) {
            return k0Var;
        }
        throw c0583l2.a();
    }

    public void e(int i5) {
        if (i5 < 0 || i5 >= this.f2630o) {
            StringBuilder j5 = AbstractC0703a.j("Index ", i5, ", size ");
            j5.append(this.f2630o);
            throw new IndexOutOfBoundsException(j5.toString());
        }
    }

    @Override // Q1.InterfaceC0436h
    public C0435g f(C0439k c0439k, long j5) {
        long j6 = c0439k.f6622q;
        long j7 = j(c0439k);
        long j8 = c0439k.j();
        c0439k.k(Math.max(6, ((Q1.u) this.f2631p).f6643c), false);
        long j9 = j(c0439k);
        return (j7 > j5 || j9 <= j5) ? j9 <= j5 ? new C0435g(-2, j9, c0439k.j()) : new C0435g(-1, j7, j6) : new C0435g(0, -9223372036854775807L, j8);
    }

    @Override // g3.q
    public void g(Throwable th) {
    }

    @Override // g3.q
    public void h(Object obj) {
        List list = (List) obj;
        B0 b02 = ((L0) this.f2632q).f17852g;
        Handler handler = b02.f17752l;
        int i5 = this.f2630o;
        C1912s0 c1912s0 = (C1912s0) this.f2631p;
        x1.y.I(handler, new D1.A(b02, c1912s0, new RunnableC1897k0(i5, 1, this, list, c1912s0)));
    }

    public void i(C0316w c0316w) {
        Iterator it = ((CopyOnWriteArrayList) this.f2632q).iterator();
        while (it.hasNext()) {
            K1.D d5 = (K1.D) it.next();
            x1.y.I(d5.f4342a, new b0(this, d5.f4343b, c0316w, 5));
        }
    }

    public long j(C0439k c0439k) {
        long j5;
        Q1.s sVar;
        Q1.u uVar;
        boolean b5;
        int q5;
        while (true) {
            long j6 = c0439k.j();
            j5 = c0439k.f6621p;
            long j7 = j5 - 6;
            sVar = (Q1.s) this.f2632q;
            uVar = (Q1.u) this.f2631p;
            if (j6 >= j7) {
                break;
            }
            long j8 = c0439k.j();
            byte[] bArr = new byte[2];
            c0439k.i(bArr, 0, 2, false);
            int i5 = ((bArr[0] & 255) << 8) | (bArr[1] & 255);
            int i6 = this.f2630o;
            if (i5 != i6) {
                c0439k.f6624s = 0;
                c0439k.k((int) (j8 - c0439k.f6622q), false);
                b5 = false;
            } else {
                x1.r rVar = new x1.r(16);
                System.arraycopy(bArr, 0, rVar.f16706a, 0, 2);
                byte[] bArr2 = rVar.f16706a;
                int i7 = 0;
                for (int i8 = 2; i7 < 14 && (q5 = c0439k.q(bArr2, i8 + i7, 14 - i7)) != -1; i8 = 2) {
                    i7 += q5;
                }
                rVar.F(i7);
                c0439k.f6624s = 0;
                c0439k.k((int) (j8 - c0439k.f6622q), false);
                b5 = AbstractC0430b.b(rVar, uVar, i6, sVar);
            }
            if (b5) {
                break;
            }
            c0439k.k(1, false);
        }
        if (c0439k.j() < j5 - 6) {
            return sVar.f6637a;
        }
        c0439k.k((int) (j5 - c0439k.j()), false);
        return uVar.f6650j;
    }

    public Object k(int i5) {
        SparseArray sparseArray;
        if (this.f2630o == -1) {
            this.f2630o = 0;
        }
        while (true) {
            int i6 = this.f2630o;
            sparseArray = (SparseArray) this.f2631p;
            if (i6 <= 0 || i5 >= sparseArray.keyAt(i6)) {
                break;
            }
            this.f2630o--;
        }
        while (this.f2630o < sparseArray.size() - 1 && i5 >= sparseArray.keyAt(this.f2630o + 1)) {
            this.f2630o++;
        }
        return sparseArray.valueAt(this.f2630o);
    }

    public C1706g l(int i5) {
        e(i5);
        C1706g c1706g = (C1706g) this.f2632q;
        if (c1706g != null) {
            int i6 = c1706g.f16592b;
            int i7 = c1706g.f16591a;
            if (i5 < i6 + i7 && i7 <= i5) {
                return c1706g;
            }
        }
        P.d dVar = (P.d) this.f2631p;
        C1706g c1706g2 = (C1706g) dVar.f6365n[e3.f.j(i5, dVar)];
        this.f2632q = c1706g2;
        return c1706g2;
    }

    public String m() {
        StringBuilder sb = new StringBuilder("$");
        int i5 = this.f2630o + 1;
        for (int i6 = 0; i6 < i5; i6++) {
            Object obj = ((Object[]) this.f2631p)[i6];
            if (obj instanceof Y3.g) {
                Y3.g gVar = (Y3.g) obj;
                if (!C3.l.a(gVar.c(), Y3.k.f7899n)) {
                    int i7 = ((int[]) this.f2632q)[i6];
                    if (i7 >= 0) {
                        sb.append(".");
                        sb.append(gVar.f(i7));
                    }
                } else if (((int[]) this.f2632q)[i6] != -1) {
                    sb.append("[");
                    sb.append(((int[]) this.f2632q)[i6]);
                    sb.append("]");
                }
            } else if (obj != c4.n.f8951a) {
                sb.append("['");
                sb.append(obj);
                sb.append("']");
            }
        }
        String sb2 = sb.toString();
        C3.l.e(sb2, "toString(...)");
        return sb2;
    }

    public int n() {
        int i5 = this.f2630o;
        if (i5 != 2) {
            return i5 != 3 ? 0 : 512;
        }
        return 2048;
    }

    public void p(K1.r rVar, C0316w c0316w) {
        Iterator it = ((CopyOnWriteArrayList) this.f2632q).iterator();
        while (it.hasNext()) {
            K1.D d5 = (K1.D) it.next();
            x1.y.I(d5.f4342a, new K1.C(this, d5.f4343b, rVar, c0316w, 2));
        }
    }

    public void q(K1.r rVar, C0316w c0316w) {
        Iterator it = ((CopyOnWriteArrayList) this.f2632q).iterator();
        while (it.hasNext()) {
            K1.D d5 = (K1.D) it.next();
            x1.y.I(d5.f4342a, new K1.C(this, d5.f4343b, rVar, c0316w, 1));
        }
    }

    public void r(K1.r rVar, C0316w c0316w, IOException iOException, boolean z4) {
        Iterator it = ((CopyOnWriteArrayList) this.f2632q).iterator();
        while (it.hasNext()) {
            K1.D d5 = (K1.D) it.next();
            x1.y.I(d5.f4342a, new i0(this, d5.f4343b, rVar, c0316w, iOException, z4, 1));
        }
    }

    public void s(K1.r rVar, C0316w c0316w) {
        Iterator it = ((CopyOnWriteArrayList) this.f2632q).iterator();
        while (it.hasNext()) {
            K1.D d5 = (K1.D) it.next();
            x1.y.I(d5.f4342a, new K1.C(this, d5.f4343b, rVar, c0316w, 0));
        }
    }

    public C0182k t(Object obj, Object obj2) {
        int i5 = (this.f2630o + 1) * 2;
        Object[] objArr = (Object[]) this.f2631p;
        if (i5 > objArr.length) {
            this.f2631p = Arrays.copyOf(objArr, AbstractC0576E.f(objArr.length, i5));
        }
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=" + obj2);
        }
        if (obj2 == null) {
            throw new NullPointerException("null value in entry: " + obj + "=null");
        }
        Object[] objArr2 = (Object[]) this.f2631p;
        int i6 = this.f2630o;
        int i7 = i6 * 2;
        objArr2[i7] = obj;
        objArr2[i7 + 1] = obj2;
        this.f2630o = i6 + 1;
        return this;
    }

    public String toString() {
        switch (this.f2629n) {
            case 7:
                return m();
            case 8:
                StringBuilder sb = new StringBuilder();
                if (((e4.y) this.f2631p) == e4.y.HTTP_1_0) {
                    sb.append("HTTP/1.0");
                } else {
                    sb.append("HTTP/1.1");
                }
                sb.append(' ');
                sb.append(this.f2630o);
                sb.append(' ');
                sb.append((String) this.f2632q);
                String sb2 = sb.toString();
                C3.l.e(sb2, "StringBuilder().apply(builderAction).toString()");
                return sb2;
            default:
                return super.toString();
        }
    }

    public void u(Map.Entry entry) {
        t(entry.getKey(), entry.getValue());
    }

    public C0182k v(Iterable iterable) {
        if (iterable instanceof Collection) {
            int size = (((Collection) iterable).size() + this.f2630o) * 2;
            Object[] objArr = (Object[]) this.f2631p;
            if (size > objArr.length) {
                this.f2631p = Arrays.copyOf(objArr, AbstractC0576E.f(objArr.length, size));
            }
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            u((Map.Entry) it.next());
        }
        return this;
    }

    public List w(CharSequence charSequence) {
        charSequence.getClass();
        C0032v c0032v = (C0032v) this.f2632q;
        c0032v.getClass();
        b3.h hVar = new b3.h(c0032v, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (hVar.hasNext()) {
            arrayList.add((String) hVar.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public /* synthetic */ C0182k(Object obj, int i5, Serializable serializable, int i6) {
        this.f2629n = i6;
        this.f2631p = obj;
        this.f2630o = i5;
        this.f2632q = serializable;
    }

    public C0182k(C0188q c0188q) {
        this.f2629n = 2;
        this.f2631p = new SparseArray();
        this.f2632q = c0188q;
        this.f2630o = -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0081, code lost:
    
        if (r9 == null) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0182k(H3.d r13, e4.l r14) {
        /*
            r12 = this;
            r0 = 12
            r12.f2629n = r0
            r12.<init>()
            G.k r14 = r14.C()
            int r0 = r13.f3024n
            if (r0 < 0) goto Lc8
            int r1 = r14.f2630o
            int r1 = r1 + (-1)
            int r13 = r13.f3025o
            int r13 = java.lang.Math.min(r13, r1)
            if (r13 >= r0) goto L2d
            m.u r13 = m.AbstractC0988B.f11537a
            java.lang.String r14 = "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>"
            C3.l.d(r13, r14)
            r12.f2631p = r13
            r13 = 0
            java.lang.Object[] r14 = new java.lang.Object[r13]
            r12.f2632q = r14
            r12.f2630o = r13
            goto La2
        L2d:
            int r1 = r13 - r0
            int r1 = r1 + 1
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r12.f2632q = r2
            r12.f2630o = r0
            m.u r2 = new m.u
            r2.<init>(r1)
            r14.e(r0)
            r14.e(r13)
            if (r13 < r0) goto La3
            java.lang.Object r14 = r14.f2631p
            P.d r14 = (P.d) r14
            int r1 = e3.f.j(r0, r14)
            java.lang.Object[] r3 = r14.f6365n
            r3 = r3[r1]
            x.g r3 = (x.C1706g) r3
            int r3 = r3.f16591a
        L54:
            if (r3 > r13) goto La0
            java.lang.Object[] r4 = r14.f6365n
            r4 = r4[r1]
            x.g r4 = (x.C1706g) r4
            java.lang.Object r5 = r4.f16593c
            x.s r5 = (x.InterfaceC1718s) r5
            B3.c r5 = r5.getKey()
            int r6 = r4.f16591a
            int r7 = java.lang.Math.max(r0, r6)
            int r8 = r4.f16592b
            int r8 = r8 + r6
            int r8 = r8 + (-1)
            int r8 = java.lang.Math.min(r13, r8)
            if (r7 > r8) goto L9a
        L75:
            if (r5 == 0) goto L83
            int r9 = r7 - r6
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            java.lang.Object r9 = r5.invoke(r9)
            if (r9 != 0) goto L88
        L83:
            x.e r9 = new x.e
            r9.<init>(r7)
        L88:
            r2.f(r7, r9)
            java.lang.Object r10 = r12.f2632q
            java.lang.Object[] r10 = (java.lang.Object[]) r10
            int r11 = r12.f2630o
            int r11 = r7 - r11
            r10[r11] = r9
            if (r7 == r8) goto L9a
            int r7 = r7 + 1
            goto L75
        L9a:
            int r4 = r4.f16592b
            int r3 = r3 + r4
            int r1 = r1 + 1
            goto L54
        La0:
            r12.f2631p = r2
        La2:
            return
        La3:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r1 = "toIndex ("
            r14.<init>(r1)
            r14.append(r13)
            java.lang.String r13 = ") should be not smaller than fromIndex ("
            r14.append(r13)
            r14.append(r0)
            r13 = 41
            r14.append(r13)
            java.lang.String r13 = r14.toString()
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.String r13 = r13.toString()
            r14.<init>(r13)
            throw r14
        Lc8:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "negative nearestRange.first"
            java.lang.String r14 = r14.toString()
            r13.<init>(r14)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: G.C0182k.<init>(H3.d, e4.l):void");
    }

    public C0182k(Q1.u uVar, int i5) {
        this.f2629n = 3;
        this.f2631p = uVar;
        this.f2630o = i5;
        this.f2632q = new Object();
    }

    public C0182k() {
        this.f2629n = 11;
        this.f2631p = new P.d(new C1706g[16]);
    }

    public C0182k(C0032v c0032v) {
        this.f2629n = 5;
        this.f2632q = c0032v;
        this.f2631p = C0544c.f8666o;
        this.f2630o = Integer.MAX_VALUE;
    }

    public C0182k(int i5, String str, int i6, ArrayList arrayList, byte[] bArr) {
        List unmodifiableList;
        this.f2629n = 10;
        this.f2630o = i6;
        if (arrayList == null) {
            unmodifiableList = Collections.emptyList();
        } else {
            unmodifiableList = Collections.unmodifiableList(arrayList);
        }
        this.f2631p = unmodifiableList;
        this.f2632q = bArr;
    }

    public C0182k(CopyOnWriteArrayList copyOnWriteArrayList, int i5, K1.A a5) {
        this.f2629n = 1;
        this.f2632q = copyOnWriteArrayList;
        this.f2630o = i5;
        this.f2631p = a5;
    }

    public C0182k(O0 o02) {
        this.f2629n = 0;
        this.f2631p = o02;
    }

    public C0182k(int i5) {
        this.f2629n = 6;
        this.f2631p = new Object[i5 * 2];
        this.f2630o = 0;
    }

    public C0182k(L0 l02, C1912s0 c1912s0, int i5) {
        this.f2629n = 13;
        this.f2632q = l02;
        this.f2631p = c1912s0;
        this.f2630o = i5;
    }
}

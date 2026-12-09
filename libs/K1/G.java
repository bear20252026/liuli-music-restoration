package K1;

import B2.C0045i;
import D1.v0;
import G.C0188q;
import c3.AbstractC0582K;
import c3.AbstractC0614r;
import c3.C0580I;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import u1.C1529p;
import u1.C1530q;

/* loaded from: classes.dex */
public final class G implements InterfaceC0318y, InterfaceC0317x {

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC0318y[] f4346n;

    /* renamed from: o, reason: collision with root package name */
    public final IdentityHashMap f4347o;

    /* renamed from: p, reason: collision with root package name */
    public final C0045i f4348p;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f4349q = new ArrayList();

    /* renamed from: r, reason: collision with root package name */
    public final HashMap f4350r = new HashMap();

    /* renamed from: s, reason: collision with root package name */
    public InterfaceC0317x f4351s;

    /* renamed from: t, reason: collision with root package name */
    public h0 f4352t;

    /* renamed from: u, reason: collision with root package name */
    public InterfaceC0318y[] f4353u;

    /* renamed from: v, reason: collision with root package name */
    public C0305k f4354v;

    public G(C0045i c0045i, long[] jArr, InterfaceC0318y... interfaceC0318yArr) {
        this.f4348p = c0045i;
        this.f4346n = interfaceC0318yArr;
        c0045i.getClass();
        C0580I c0580i = AbstractC0582K.f8806o;
        c3.f0 f0Var = c3.f0.f8859r;
        this.f4354v = new C0305k(f0Var, f0Var);
        this.f4347o = new IdentityHashMap();
        this.f4353u = new InterfaceC0318y[0];
        for (int i5 = 0; i5 < interfaceC0318yArr.length; i5++) {
            long j5 = jArr[i5];
            if (j5 != 0) {
                this.f4346n[i5] = new g0(interfaceC0318yArr[i5], j5);
            }
        }
    }

    @Override // K1.InterfaceC0317x
    public final void a(InterfaceC0318y interfaceC0318y) {
        ArrayList arrayList = this.f4349q;
        arrayList.remove(interfaceC0318y);
        if (arrayList.isEmpty()) {
            InterfaceC0318y[] interfaceC0318yArr = this.f4346n;
            int i5 = 0;
            for (InterfaceC0318y interfaceC0318y2 : interfaceC0318yArr) {
                i5 += interfaceC0318y2.i().f4562a;
            }
            u1.h0[] h0VarArr = new u1.h0[i5];
            int i6 = 0;
            for (int i7 = 0; i7 < interfaceC0318yArr.length; i7++) {
                h0 i8 = interfaceC0318yArr[i7].i();
                int i9 = i8.f4562a;
                int i10 = 0;
                while (i10 < i9) {
                    u1.h0 a5 = i8.a(i10);
                    C1530q[] c1530qArr = new C1530q[a5.f15235a];
                    for (int i11 = 0; i11 < a5.f15235a; i11++) {
                        C1530q c1530q = a5.f15238d[i11];
                        C1529p a6 = c1530q.a();
                        StringBuilder sb = new StringBuilder();
                        sb.append(i7);
                        sb.append(":");
                        String str = c1530q.f15465a;
                        if (str == null) {
                            str = "";
                        }
                        sb.append(str);
                        a6.f15394a = sb.toString();
                        c1530qArr[i11] = a6.a();
                    }
                    u1.h0 h0Var = new u1.h0(i7 + ":" + a5.f15236b, c1530qArr);
                    this.f4350r.put(h0Var, a5);
                    h0VarArr[i6] = h0Var;
                    i10++;
                    i6++;
                }
            }
            this.f4352t = new h0(h0VarArr);
            InterfaceC0317x interfaceC0317x = this.f4351s;
            interfaceC0317x.getClass();
            interfaceC0317x.a(this);
        }
    }

    @Override // K1.InterfaceC0317x
    public final void b(Y y2) {
        InterfaceC0317x interfaceC0317x = this.f4351s;
        interfaceC0317x.getClass();
        interfaceC0317x.b(this);
    }

    @Override // K1.Y
    public final boolean c() {
        return this.f4354v.c();
    }

    @Override // K1.InterfaceC0318y
    public final void d(InterfaceC0317x interfaceC0317x, long j5) {
        this.f4351s = interfaceC0317x;
        ArrayList arrayList = this.f4349q;
        InterfaceC0318y[] interfaceC0318yArr = this.f4346n;
        Collections.addAll(arrayList, interfaceC0318yArr);
        for (InterfaceC0318y interfaceC0318y : interfaceC0318yArr) {
            interfaceC0318y.d(this, j5);
        }
    }

    @Override // K1.InterfaceC0318y
    public final long e(M1.r[] rVarArr, boolean[] zArr, X[] xArr, boolean[] zArr2, long j5) {
        IdentityHashMap identityHashMap;
        ArrayList arrayList;
        int[] iArr = new int[rVarArr.length];
        int[] iArr2 = new int[rVarArr.length];
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int length = rVarArr.length;
            identityHashMap = this.f4347o;
            if (i6 >= length) {
                break;
            }
            X x4 = xArr[i6];
            Integer num = x4 == null ? null : (Integer) identityHashMap.get(x4);
            iArr[i6] = num == null ? -1 : num.intValue();
            M1.r rVar = rVarArr[i6];
            if (rVar != null) {
                String str = rVar.g().f15236b;
                iArr2[i6] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr2[i6] = -1;
            }
            i6++;
        }
        identityHashMap.clear();
        int length2 = rVarArr.length;
        X[] xArr2 = new X[length2];
        X[] xArr3 = new X[rVarArr.length];
        M1.r[] rVarArr2 = new M1.r[rVarArr.length];
        InterfaceC0318y[] interfaceC0318yArr = this.f4346n;
        ArrayList arrayList2 = new ArrayList(interfaceC0318yArr.length);
        long j6 = j5;
        int i7 = 0;
        while (i7 < interfaceC0318yArr.length) {
            int i8 = i5;
            while (i8 < rVarArr.length) {
                xArr3[i8] = iArr[i8] == i7 ? xArr[i8] : null;
                if (iArr2[i8] == i7) {
                    M1.r rVar2 = rVarArr[i8];
                    rVar2.getClass();
                    arrayList = arrayList2;
                    u1.h0 h0Var = (u1.h0) this.f4350r.get(rVar2.g());
                    h0Var.getClass();
                    rVarArr2[i8] = new F(rVar2, h0Var);
                } else {
                    arrayList = arrayList2;
                    rVarArr2[i8] = null;
                }
                i8++;
                arrayList2 = arrayList;
            }
            ArrayList arrayList3 = arrayList2;
            int i9 = i7;
            InterfaceC0318y[] interfaceC0318yArr2 = interfaceC0318yArr;
            M1.r[] rVarArr3 = rVarArr2;
            long e5 = interfaceC0318yArr[i7].e(rVarArr2, zArr, xArr3, zArr2, j6);
            if (i9 == 0) {
                j6 = e5;
            } else if (e5 != j6) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z4 = false;
            for (int i10 = 0; i10 < rVarArr.length; i10++) {
                if (iArr2[i10] == i9) {
                    X x5 = xArr3[i10];
                    x5.getClass();
                    xArr2[i10] = xArr3[i10];
                    identityHashMap.put(x5, Integer.valueOf(i9));
                    z4 = true;
                } else if (iArr[i10] == i9) {
                    x1.c.i(xArr3[i10] == null);
                }
            }
            if (z4) {
                arrayList3.add(interfaceC0318yArr2[i9]);
            }
            i7 = i9 + 1;
            arrayList2 = arrayList3;
            interfaceC0318yArr = interfaceC0318yArr2;
            rVarArr2 = rVarArr3;
            i5 = 0;
        }
        int i11 = i5;
        ArrayList arrayList4 = arrayList2;
        System.arraycopy(xArr2, i11, xArr, i11, length2);
        this.f4353u = (InterfaceC0318y[]) arrayList4.toArray(new InterfaceC0318y[i11]);
        AbstractList x6 = AbstractC0614r.x(new C0188q(9), arrayList4);
        this.f4348p.getClass();
        this.f4354v = new C0305k(arrayList4, x6);
        return j6;
    }

    @Override // K1.Y
    public final long f() {
        return this.f4354v.f();
    }

    @Override // K1.InterfaceC0318y
    public final long g() {
        long j5 = -9223372036854775807L;
        for (InterfaceC0318y interfaceC0318y : this.f4353u) {
            long g5 = interfaceC0318y.g();
            if (g5 != -9223372036854775807L) {
                if (j5 == -9223372036854775807L) {
                    for (InterfaceC0318y interfaceC0318y2 : this.f4353u) {
                        if (interfaceC0318y2 == interfaceC0318y) {
                            break;
                        }
                        if (interfaceC0318y2.n(g5) != g5) {
                            throw new IllegalStateException("Unexpected child seekToUs result.");
                        }
                    }
                    j5 = g5;
                } else if (g5 != j5) {
                    throw new IllegalStateException("Conflicting discontinuities.");
                }
            } else if (j5 != -9223372036854775807L && interfaceC0318y.n(j5) != j5) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
        }
        return j5;
    }

    @Override // K1.Y
    public final boolean h(D1.X x4) {
        ArrayList arrayList = this.f4349q;
        if (arrayList.isEmpty()) {
            return this.f4354v.h(x4);
        }
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((InterfaceC0318y) arrayList.get(i5)).h(x4);
        }
        return false;
    }

    @Override // K1.InterfaceC0318y
    public final h0 i() {
        h0 h0Var = this.f4352t;
        h0Var.getClass();
        return h0Var;
    }

    @Override // K1.InterfaceC0318y
    public final long j(long j5, v0 v0Var) {
        InterfaceC0318y[] interfaceC0318yArr = this.f4353u;
        return (interfaceC0318yArr.length > 0 ? interfaceC0318yArr[0] : this.f4346n[0]).j(j5, v0Var);
    }

    @Override // K1.Y
    public final long l() {
        return this.f4354v.l();
    }

    @Override // K1.InterfaceC0318y
    public final void m() {
        for (InterfaceC0318y interfaceC0318y : this.f4346n) {
            interfaceC0318y.m();
        }
    }

    @Override // K1.InterfaceC0318y
    public final long n(long j5) {
        long n5 = this.f4353u[0].n(j5);
        int i5 = 1;
        while (true) {
            InterfaceC0318y[] interfaceC0318yArr = this.f4353u;
            if (i5 >= interfaceC0318yArr.length) {
                return n5;
            }
            if (interfaceC0318yArr[i5].n(n5) != n5) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i5++;
        }
    }

    @Override // K1.InterfaceC0318y
    public final void o(long j5) {
        for (InterfaceC0318y interfaceC0318y : this.f4353u) {
            interfaceC0318y.o(j5);
        }
    }

    @Override // K1.Y
    public final void p(long j5) {
        this.f4354v.p(j5);
    }
}

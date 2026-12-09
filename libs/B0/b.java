package B0;

import B1.m;
import B1.n;
import B1.q;
import G.C0182k;
import K1.A;
import K2.e;
import K2.l;
import M2.j;
import V2.c;
import Z2.i;
import android.R;
import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import c3.AbstractC0582K;
import c3.AbstractC0584M;
import c3.C0580I;
import c3.f0;
import c3.k0;
import d.F;
import f0.C0700d;
import f1.AbstractC0703a;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import m4.d;
import o3.C1231f;
import o3.g;
import o3.o;
import p.AbstractC1254i;
import p3.AbstractC1291E;
import p3.C1305m;
import p3.C1314v;
import u1.T;
import u1.X;
import u1.d0;
import u1.g0;
import x1.y;
import z2.n1;
import z2.t1;
import z2.w1;
import z2.x1;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Object f340a;

    /* renamed from: b, reason: collision with root package name */
    public Object f341b;

    /* renamed from: c, reason: collision with root package name */
    public Object f342c;

    /* renamed from: d, reason: collision with root package name */
    public Object f343d;

    /* renamed from: e, reason: collision with root package name */
    public Object f344e;

    /* renamed from: f, reason: collision with root package name */
    public Object f345f;

    public b(C1305m c1305m) {
        C0700d c0700d = C0700d.f9516e;
        this.f340a = c1305m;
        this.f345f = c0700d;
        this.f341b = null;
        this.f342c = null;
        this.f343d = null;
        this.f344e = null;
    }

    public static q a(DataInputStream dataInputStream) {
        int readInt = dataInputStream.readInt();
        HashMap hashMap = new HashMap();
        for (int i5 = 0; i5 < readInt; i5++) {
            String readUTF = dataInputStream.readUTF();
            int readInt2 = dataInputStream.readInt();
            if (readInt2 < 0) {
                throw new IOException(AbstractC0703a.g("Invalid value size: ", readInt2));
            }
            int min = Math.min(readInt2, 10485760);
            byte[] bArr = y.f16725f;
            int i6 = 0;
            while (i6 != readInt2) {
                int i7 = i6 + min;
                bArr = Arrays.copyOf(bArr, i7);
                dataInputStream.readFully(bArr, i6, min);
                min = Math.min(readInt2 - i7, 10485760);
                i6 = i7;
            }
            hashMap.put(readUTF, bArr);
        }
        return new q(hashMap);
    }

    public static void b(q qVar, DataOutputStream dataOutputStream) {
        Set<Map.Entry> entrySet = qVar.f415b.entrySet();
        dataOutputStream.writeInt(entrySet.size());
        for (Map.Entry entry : entrySet) {
            dataOutputStream.writeUTF((String) entry.getKey());
            byte[] bArr = (byte[]) entry.getValue();
            dataOutputStream.writeInt(bArr.length);
            dataOutputStream.write(bArr);
        }
    }

    public static void c(int i5, Menu menu) {
        int i6;
        int c5 = AbstractC1254i.c(i5);
        int c6 = AbstractC1254i.c(i5);
        if (c6 == 0) {
            i6 = R.string.copy;
        } else if (c6 == 1) {
            i6 = R.string.paste;
        } else if (c6 == 2) {
            i6 = R.string.cut;
        } else {
            if (c6 != 3) {
                throw new RuntimeException();
            }
            i6 = R.string.selectAll;
        }
        menu.add(0, c5, AbstractC1254i.c(i5), i6).setShowAsAction(1);
    }

    public static void d(Menu menu, int i5, B3.a aVar) {
        if (aVar != null && menu.findItem(AbstractC1254i.c(i5)) == null) {
            c(i5, menu);
        } else {
            if (aVar != null || menu.findItem(AbstractC1254i.c(i5)) == null) {
                return;
            }
            menu.removeItem(AbstractC1254i.c(i5));
        }
    }

    public static A g(X x4, AbstractC0582K abstractC0582K, A a5, d0 d0Var) {
        g0 p02 = x4.p0();
        int Q4 = x4.Q();
        Object m2 = p02.q() ? null : p02.m(Q4);
        int b5 = (x4.r() || p02.q()) ? -1 : p02.f(Q4, d0Var).b(y.F(x4.I0()) - d0Var.g());
        for (int i5 = 0; i5 < abstractC0582K.size(); i5++) {
            A a6 = (A) abstractC0582K.get(i5);
            if (k(a6, m2, x4.r(), x4.X(), x4.h0(), b5)) {
                return a6;
            }
        }
        if (abstractC0582K.isEmpty() && a5 != null) {
            if (k(a5, m2, x4.r(), x4.X(), x4.h0(), b5)) {
                return a5;
            }
        }
        return null;
    }

    public static boolean k(A a5, Object obj, boolean z4, int i5, int i6, int i7) {
        if (!a5.f4332a.equals(obj)) {
            return false;
        }
        int i8 = a5.f4333b;
        return (z4 && i8 == i5 && a5.f4334c == i6) || (!z4 && i8 == -1 && a5.f4336e == i7);
    }

    public void e(C0182k c0182k, A a5, g0 g0Var) {
        if (a5 == null) {
            return;
        }
        if (g0Var.b(a5.f4332a) != -1) {
            c0182k.t(a5, g0Var);
            return;
        }
        g0 g0Var2 = (g0) ((AbstractC0584M) this.f342c).get(a5);
        if (g0Var2 != null) {
            c0182k.t(a5, g0Var2);
        }
    }

    public l f() {
        c cVar = (c) this.f341b;
        o oVar = (o) this.f342c;
        if (oVar == null) {
            final int i5 = 0;
            oVar = AbstractC1291E.u(new B3.a(this) { // from class: K2.d

                /* renamed from: o, reason: collision with root package name */
                public final /* synthetic */ B0.b f4634o;

                {
                    this.f4634o = this;
                }

                @Override // B3.a
                public final Object a() {
                    N2.j jVar;
                    switch (i5) {
                        case 0:
                            return new T2.a((Context) this.f4634o.f340a).a();
                        default:
                            B0.b bVar = this.f4634o;
                            Z2.j jVar2 = Z2.j.f8026a;
                            Context context = (Context) bVar.f340a;
                            synchronized (jVar2) {
                                jVar = Z2.j.f8027b;
                                if (jVar == null) {
                                    N2.a aVar = new N2.a();
                                    File E4 = z3.h.E(Z2.e.c(context));
                                    String str = r4.y.f14190o;
                                    aVar.f5972a = F.w(E4);
                                    jVar = aVar.a();
                                    Z2.j.f8027b = jVar;
                                }
                            }
                            return jVar;
                    }
                }
            });
        }
        o oVar2 = oVar;
        o oVar3 = (o) this.f343d;
        if (oVar3 == null) {
            final int i6 = 1;
            oVar3 = AbstractC1291E.u(new B3.a(this) { // from class: K2.d

                /* renamed from: o, reason: collision with root package name */
                public final /* synthetic */ B0.b f4634o;

                {
                    this.f4634o = this;
                }

                @Override // B3.a
                public final Object a() {
                    N2.j jVar;
                    switch (i6) {
                        case 0:
                            return new T2.a((Context) this.f4634o.f340a).a();
                        default:
                            B0.b bVar = this.f4634o;
                            Z2.j jVar2 = Z2.j.f8026a;
                            Context context = (Context) bVar.f340a;
                            synchronized (jVar2) {
                                jVar = Z2.j.f8027b;
                                if (jVar == null) {
                                    N2.a aVar = new N2.a();
                                    File E4 = z3.h.E(Z2.e.c(context));
                                    String str = r4.y.f14190o;
                                    aVar.f5972a = F.w(E4);
                                    jVar = aVar.a();
                                    Z2.j.f8027b = jVar;
                                }
                            }
                            return jVar;
                    }
                }
            });
        }
        o oVar4 = oVar3;
        g gVar = (C1231f) this.f344e;
        if (gVar == null) {
            gVar = AbstractC1291E.u(new e(0));
        }
        g gVar2 = gVar;
        C1314v c1314v = C1314v.f13647n;
        return new l((Context) this.f340a, cVar, oVar2, oVar4, gVar2, new K2.b(c1314v, c1314v, c1314v, c1314v, c1314v), (i) this.f345f);
    }

    public B1.l h(String str) {
        return (B1.l) ((HashMap) this.f340a).get(str);
    }

    public B1.l i(String str) {
        HashMap hashMap = (HashMap) this.f340a;
        B1.l lVar = (B1.l) hashMap.get(str);
        if (lVar != null) {
            return lVar;
        }
        SparseArray sparseArray = (SparseArray) this.f341b;
        int size = sparseArray.size();
        int i5 = 0;
        int keyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (keyAt < 0) {
            while (i5 < size && i5 == sparseArray.keyAt(i5)) {
                i5++;
            }
            keyAt = i5;
        }
        B1.l lVar2 = new B1.l(keyAt, str, q.f413c);
        hashMap.put(str, lVar2);
        sparseArray.put(keyAt, str);
        ((SparseBooleanArray) this.f343d).put(keyAt, true);
        ((B1.o) this.f344e).a(lVar2);
        return lVar2;
    }

    public void j(long j5) {
        B1.o oVar;
        B1.o oVar2 = (B1.o) this.f344e;
        oVar2.e(j5);
        B1.o oVar3 = (B1.o) this.f345f;
        if (oVar3 != null) {
            oVar3.e(j5);
        }
        boolean b5 = oVar2.b();
        SparseArray sparseArray = (SparseArray) this.f341b;
        HashMap hashMap = (HashMap) this.f340a;
        if (b5 || (oVar = (B1.o) this.f345f) == null || !oVar.b()) {
            oVar2.g(hashMap, sparseArray);
        } else {
            ((B1.o) this.f345f).g(hashMap, sparseArray);
            oVar2.d(hashMap);
        }
        B1.o oVar4 = (B1.o) this.f345f;
        if (oVar4 != null) {
            oVar4.h();
            this.f345f = null;
        }
    }

    public void l(String str) {
        HashMap hashMap = (HashMap) this.f340a;
        B1.l lVar = (B1.l) hashMap.get(str);
        if (lVar != null && lVar.f398c.isEmpty() && lVar.f399d.isEmpty()) {
            hashMap.remove(str);
            SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.f343d;
            int i5 = lVar.f396a;
            boolean z4 = sparseBooleanArray.get(i5);
            ((B1.o) this.f344e).f(lVar, z4);
            SparseArray sparseArray = (SparseArray) this.f341b;
            if (z4) {
                sparseArray.remove(i5);
                sparseBooleanArray.delete(i5);
            } else {
                sparseArray.put(i5, null);
                ((SparseBooleanArray) this.f342c).put(i5, true);
            }
        }
    }

    public boolean m(ActionMode actionMode, MenuItem menuItem) {
        C3.l.c(menuItem);
        int itemId = menuItem.getItemId();
        if (itemId == 0) {
            B3.a aVar = (B3.a) this.f341b;
            if (aVar != null) {
                aVar.a();
            }
        } else if (itemId == 1) {
            B3.a aVar2 = (B3.a) this.f342c;
            if (aVar2 != null) {
                aVar2.a();
            }
        } else if (itemId == 2) {
            B3.a aVar3 = (B3.a) this.f343d;
            if (aVar3 != null) {
                aVar3.a();
            }
        } else {
            if (itemId != 3) {
                return false;
            }
            B3.a aVar4 = (B3.a) this.f344e;
            if (aVar4 != null) {
                aVar4.a();
            }
        }
        if (actionMode != null) {
            actionMode.finish();
        }
        return true;
    }

    public void n(ActionMode actionMode, Menu menu) {
        if (menu == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null menu".toString());
        }
        if (actionMode == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null mode".toString());
        }
        if (((B3.a) this.f341b) != null) {
            c(1, menu);
        }
        if (((B3.a) this.f342c) != null) {
            c(2, menu);
        }
        if (((B3.a) this.f343d) != null) {
            c(3, menu);
        }
        if (((B3.a) this.f344e) != null) {
            c(4, menu);
        }
    }

    public void o() {
        ((B1.o) this.f344e).c((HashMap) this.f340a);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.f342c;
        int size = sparseBooleanArray.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((SparseArray) this.f341b).remove(sparseBooleanArray.keyAt(i5));
        }
        sparseBooleanArray.clear();
        ((SparseBooleanArray) this.f343d).clear();
    }

    public void p(g0 g0Var) {
        C0182k c0182k = new C0182k(4);
        if (((AbstractC0582K) this.f341b).isEmpty()) {
            e(c0182k, (A) this.f344e, g0Var);
            if (!d.y((A) this.f345f, (A) this.f344e)) {
                e(c0182k, (A) this.f345f, g0Var);
            }
            if (!d.y((A) this.f343d, (A) this.f344e) && !d.y((A) this.f343d, (A) this.f345f)) {
                e(c0182k, (A) this.f343d, g0Var);
            }
        } else {
            for (int i5 = 0; i5 < ((AbstractC0582K) this.f341b).size(); i5++) {
                e(c0182k, (A) ((AbstractC0582K) this.f341b).get(i5), g0Var);
            }
            if (!((AbstractC0582K) this.f341b).contains((A) this.f343d)) {
                e(c0182k, (A) this.f343d, g0Var);
            }
        }
        this.f342c = c0182k.d();
    }

    public b(Context context) {
        this.f340a = context.getApplicationContext();
        this.f341b = Z2.d.f8009a;
        this.f342c = null;
        this.f343d = null;
        this.f344e = null;
        this.f345f = new i(true, true, true, 4, j.f5441n);
    }

    public b(z1.b bVar, File file) {
        this.f340a = new HashMap();
        this.f341b = new SparseArray();
        this.f342c = new SparseBooleanArray();
        this.f343d = new SparseBooleanArray();
        m mVar = new m(bVar);
        n nVar = new n(new File(file, "cached_content_index.exi"));
        this.f344e = mVar;
        this.f345f = nVar;
    }

    public b(d0 d0Var) {
        this.f340a = d0Var;
        C0580I c0580i = AbstractC0582K.f8806o;
        this.f341b = f0.f8859r;
        this.f342c = k0.f8881t;
    }

    public b() {
        this.f340a = n1.f18137F.l(t1.f18242g);
        this.f341b = w1.f18280b;
        this.f342c = T.f15097b;
        this.f343d = f0.f8859r;
        this.f344e = Bundle.EMPTY;
        this.f345f = null;
    }

    public b(n1 n1Var, w1 w1Var, T t4, AbstractC0582K abstractC0582K, Bundle bundle, x1 x1Var) {
        this.f340a = n1Var;
        this.f341b = w1Var;
        this.f342c = t4;
        this.f343d = abstractC0582K;
        this.f344e = bundle == null ? Bundle.EMPTY : bundle;
        this.f345f = x1Var;
    }
}

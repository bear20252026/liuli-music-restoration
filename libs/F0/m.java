package F0;

import B2.b0;
import f0.C0700d;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p3.AbstractC1306n;
import p3.C1314v;
import w0.AbstractC1629X;
import y0.AbstractC1753f;
import y0.D;
import y0.InterfaceC1759l;
import y0.Y;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a */
    public final Z.n f2160a;

    /* renamed from: b */
    public final boolean f2161b;

    /* renamed from: c */
    public final D f2162c;

    /* renamed from: d */
    public final i f2163d;

    /* renamed from: e */
    public boolean f2164e;

    /* renamed from: f */
    public m f2165f;

    /* renamed from: g */
    public final int f2166g;

    public m(Z.n nVar, boolean z4, D d5, i iVar) {
        this.f2160a = nVar;
        this.f2161b = z4;
        this.f2162c = d5;
        this.f2163d = iVar;
        this.f2166g = d5.f16966o;
    }

    public static /* synthetic */ List h(m mVar, boolean z4, int i5) {
        boolean z5 = (i5 & 1) != 0 ? !mVar.f2161b : false;
        if ((i5 & 2) != 0) {
            z4 = false;
        }
        return mVar.g(z5, z4, false);
    }

    public final m a(f fVar, B3.c cVar) {
        i iVar = new i();
        iVar.f2154o = false;
        iVar.f2155p = false;
        cVar.invoke(iVar);
        m mVar = new m(new l(cVar), false, new D(this.f2166g + (fVar != null ? 1000000000 : 2000000000), true), iVar);
        mVar.f2164e = true;
        mVar.f2165f = this;
        return mVar;
    }

    public final void b(D d5, ArrayList arrayList, boolean z4) {
        P.d u4 = d5.u();
        int i5 = u4.f6367p;
        if (i5 > 0) {
            Object[] objArr = u4.f6365n;
            int i6 = 0;
            do {
                D d6 = (D) objArr[i6];
                if (d6.E() && (z4 || !d6.f16962Q)) {
                    if (d6.I.f(8)) {
                        arrayList.add(q0.c.g(d6, this.f2161b));
                    } else {
                        b(d6, arrayList, z4);
                    }
                }
                i6++;
            } while (i6 < i5);
        }
    }

    public final Y c() {
        if (this.f2164e) {
            m j5 = j();
            if (j5 != null) {
                return j5.c();
            }
            return null;
        }
        InterfaceC1759l E4 = q0.c.E(this.f2162c);
        if (E4 == null) {
            E4 = this.f2160a;
        }
        return AbstractC1753f.r(E4, 8);
    }

    public final void d(List list) {
        List p4 = p(false, false);
        int size = p4.size();
        for (int i5 = 0; i5 < size; i5++) {
            m mVar = (m) p4.get(i5);
            if (mVar.m()) {
                list.add(mVar);
            } else if (!mVar.f2163d.f2155p) {
                mVar.d(list);
            }
        }
    }

    public final C0700d e() {
        Y c5 = c();
        if (c5 != null) {
            if (!c5.X0().f7945z) {
                c5 = null;
            }
            if (c5 != null) {
                return AbstractC1629X.g(c5).N(c5, true);
            }
        }
        return C0700d.f9516e;
    }

    public final C0700d f() {
        Y c5 = c();
        if (c5 != null) {
            if (!c5.X0().f7945z) {
                c5 = null;
            }
            if (c5 != null) {
                return AbstractC1629X.e(c5);
            }
        }
        return C0700d.f9516e;
    }

    public final List g(boolean z4, boolean z5, boolean z6) {
        if (!z4 && this.f2163d.f2155p) {
            return C1314v.f13647n;
        }
        if (!m()) {
            return p(z5, z6);
        }
        ArrayList arrayList = new ArrayList();
        d(arrayList);
        return arrayList;
    }

    public final i i() {
        boolean m2 = m();
        i iVar = this.f2163d;
        if (!m2) {
            return iVar;
        }
        iVar.getClass();
        i iVar2 = new i();
        iVar2.f2154o = iVar.f2154o;
        iVar2.f2155p = iVar.f2155p;
        iVar2.f2153n.putAll(iVar.f2153n);
        o(iVar2);
        return iVar2;
    }

    public final m j() {
        D d5;
        m mVar = this.f2165f;
        if (mVar != null) {
            return mVar;
        }
        D d6 = this.f2162c;
        boolean z4 = this.f2161b;
        if (z4) {
            d5 = d6.s();
            while (d5 != null) {
                i o5 = d5.o();
                boolean z5 = false;
                if (o5 != null && o5.f2154o) {
                    z5 = true;
                }
                if (z5) {
                    break;
                }
                d5 = d5.s();
            }
        }
        d5 = null;
        if (d5 == null) {
            D s5 = d6.s();
            while (true) {
                if (s5 == null) {
                    d5 = null;
                    break;
                }
                if (s5.I.f(8)) {
                    d5 = s5;
                    break;
                }
                s5 = s5.s();
            }
        }
        if (d5 == null) {
            return null;
        }
        return q0.c.g(d5, z4);
    }

    public final List k() {
        return h(this, true, 4);
    }

    public final i l() {
        return this.f2163d;
    }

    public final boolean m() {
        return this.f2161b && this.f2163d.f2154o;
    }

    public final boolean n() {
        if (this.f2164e || !k().isEmpty()) {
            return false;
        }
        D s5 = this.f2162c.s();
        while (true) {
            if (s5 == null) {
                s5 = null;
                break;
            }
            i o5 = s5.o();
            if (Boolean.valueOf(o5 != null && o5.f2154o).booleanValue()) {
                break;
            }
            s5 = s5.s();
        }
        return s5 == null;
    }

    public final void o(i iVar) {
        if (this.f2163d.f2155p) {
            return;
        }
        List p4 = p(false, false);
        int size = p4.size();
        for (int i5 = 0; i5 < size; i5++) {
            m mVar = (m) p4.get(i5);
            if (!mVar.m()) {
                for (Map.Entry entry : mVar.f2163d.f2153n.entrySet()) {
                    t tVar = (t) entry.getKey();
                    Object value = entry.getValue();
                    LinkedHashMap linkedHashMap = iVar.f2153n;
                    Object obj = linkedHashMap.get(tVar);
                    C3.l.d(tVar, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>");
                    Object invoke = tVar.f2220b.invoke(obj, value);
                    if (invoke != null) {
                        linkedHashMap.put(tVar, invoke);
                    }
                }
                mVar.o(iVar);
            }
        }
    }

    public final List p(boolean z4, boolean z5) {
        if (this.f2164e) {
            return C1314v.f13647n;
        }
        ArrayList arrayList = new ArrayList();
        b(this.f2162c, arrayList, z5);
        if (z4) {
            t tVar = p.f2207s;
            i iVar = this.f2163d;
            f fVar = (f) m4.l.x(iVar, tVar);
            if (fVar != null && iVar.f2154o && (!arrayList.isEmpty())) {
                arrayList.add(a(fVar, new b0(7, fVar)));
            }
            t tVar2 = p.f2189a;
            LinkedHashMap linkedHashMap = iVar.f2153n;
            if (linkedHashMap.containsKey(tVar2) && (!arrayList.isEmpty()) && iVar.f2154o) {
                Object obj = linkedHashMap.get(tVar2);
                if (obj == null) {
                    obj = null;
                }
                List list = (List) obj;
                String str = list != null ? (String) AbstractC1306n.n0(list) : null;
                if (str != null) {
                    arrayList.add(0, a(null, new k(str, 0)));
                }
            }
        }
        return arrayList;
    }
}

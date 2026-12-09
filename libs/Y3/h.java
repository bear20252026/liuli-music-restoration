package Y3;

import B1.s;
import J3.p;
import a4.InterfaceC0490j;
import a4.S;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import o3.o;
import p3.AbstractC1288B;
import p3.AbstractC1291E;
import p3.AbstractC1306n;
import p3.AbstractC1308p;
import p3.C1305m;
import p3.z;

/* loaded from: classes.dex */
public final class h implements g, InterfaceC0490j {

    /* renamed from: a, reason: collision with root package name */
    public final String f7881a;

    /* renamed from: b, reason: collision with root package name */
    public final m4.l f7882b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7883c;

    /* renamed from: d, reason: collision with root package name */
    public final List f7884d;

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f7885e;

    /* renamed from: f, reason: collision with root package name */
    public final String[] f7886f;

    /* renamed from: g, reason: collision with root package name */
    public final g[] f7887g;

    /* renamed from: h, reason: collision with root package name */
    public final List[] f7888h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f7889i;

    /* renamed from: j, reason: collision with root package name */
    public final Map f7890j;

    /* renamed from: k, reason: collision with root package name */
    public final g[] f7891k;

    /* renamed from: l, reason: collision with root package name */
    public final o f7892l;

    public h(String str, m4.l lVar, int i5, List list, a aVar) {
        C3.l.f(str, "serialName");
        this.f7881a = str;
        this.f7882b = lVar;
        this.f7883c = i5;
        this.f7884d = aVar.f7861b;
        ArrayList arrayList = aVar.f7862c;
        this.f7885e = AbstractC1306n.D0(arrayList);
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.f7886f = strArr;
        this.f7887g = S.c(aVar.f7864e);
        this.f7888h = (List[]) aVar.f7865f.toArray(new List[0]);
        ArrayList arrayList2 = aVar.f7866g;
        C3.l.f(arrayList2, "<this>");
        boolean[] zArr = new boolean[arrayList2.size()];
        Iterator it = arrayList2.iterator();
        int i6 = 0;
        while (it.hasNext()) {
            zArr[i6] = ((Boolean) it.next()).booleanValue();
            i6++;
        }
        this.f7889i = zArr;
        C3.l.f(strArr, "<this>");
        p pVar = new p(2, new C1305m(0, strArr));
        ArrayList arrayList3 = new ArrayList(AbstractC1308p.c0(pVar, 10));
        Iterator it2 = pVar.iterator();
        while (true) {
            J3.c cVar = (J3.c) it2;
            if (!cVar.f3391o.hasNext()) {
                this.f7890j = AbstractC1288B.K(arrayList3);
                this.f7891k = S.c(list);
                this.f7892l = AbstractC1291E.u(new L2.j(3, this));
                return;
            }
            z zVar = (z) cVar.next();
            arrayList3.add(new o3.j(zVar.f13651b, Integer.valueOf(zVar.f13650a)));
        }
    }

    @Override // Y3.g
    public final int a(String str) {
        C3.l.f(str, "name");
        Integer num = (Integer) this.f7890j.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // Y3.g
    public final String b() {
        return this.f7881a;
    }

    @Override // Y3.g
    public final m4.l c() {
        return this.f7882b;
    }

    @Override // Y3.g
    public final List d() {
        return this.f7884d;
    }

    @Override // Y3.g
    public final int e() {
        return this.f7883c;
    }

    public final boolean equals(Object obj) {
        int i5;
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            g gVar = (g) obj;
            if (C3.l.a(b(), gVar.b()) && Arrays.equals(this.f7891k, ((h) obj).f7891k) && e() == gVar.e()) {
                int e5 = e();
                for (0; i5 < e5; i5 + 1) {
                    i5 = (C3.l.a(k(i5).b(), gVar.k(i5).b()) && C3.l.a(k(i5).c(), gVar.k(i5).c())) ? i5 + 1 : 0;
                }
                return true;
            }
        }
        return false;
    }

    @Override // Y3.g
    public final String f(int i5) {
        return this.f7886f[i5];
    }

    @Override // Y3.g
    public final boolean g() {
        return false;
    }

    @Override // a4.InterfaceC0490j
    public final Set h() {
        return this.f7885e;
    }

    public final int hashCode() {
        return ((Number) this.f7892l.getValue()).intValue();
    }

    @Override // Y3.g
    public final boolean i() {
        return false;
    }

    @Override // Y3.g
    public final List j(int i5) {
        return this.f7888h[i5];
    }

    @Override // Y3.g
    public final g k(int i5) {
        return this.f7887g[i5];
    }

    @Override // Y3.g
    public final boolean l(int i5) {
        return this.f7889i[i5];
    }

    public final String toString() {
        return AbstractC1306n.s0(m4.d.S(0, this.f7883c), ", ", s.k(new StringBuilder(), this.f7881a, '('), ")", new N2.b(2, this), 24);
    }
}

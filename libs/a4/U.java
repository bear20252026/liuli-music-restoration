package a4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p3.AbstractC1291E;
import p3.AbstractC1306n;
import p3.C1314v;
import p3.C1315w;

/* loaded from: classes.dex */
public class U implements Y3.g, InterfaceC0490j {

    /* renamed from: a, reason: collision with root package name */
    public final String f8090a;

    /* renamed from: b, reason: collision with root package name */
    public final A f8091b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8092c;

    /* renamed from: d, reason: collision with root package name */
    public int f8093d = -1;

    /* renamed from: e, reason: collision with root package name */
    public final String[] f8094e;

    /* renamed from: f, reason: collision with root package name */
    public final List[] f8095f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f8096g;

    /* renamed from: h, reason: collision with root package name */
    public Map f8097h;

    /* renamed from: i, reason: collision with root package name */
    public final o3.g f8098i;

    /* renamed from: j, reason: collision with root package name */
    public final o3.g f8099j;

    /* renamed from: k, reason: collision with root package name */
    public final o3.g f8100k;

    public U(String str, A a5, int i5) {
        this.f8090a = str;
        this.f8091b = a5;
        this.f8092c = i5;
        String[] strArr = new String[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            strArr[i6] = "[UNINITIALIZED]";
        }
        this.f8094e = strArr;
        int i7 = this.f8092c;
        this.f8095f = new List[i7];
        this.f8096g = new boolean[i7];
        this.f8097h = C1315w.f13648n;
        o3.h hVar = o3.h.f13142n;
        final int i8 = 0;
        this.f8098i = AbstractC1291E.t(hVar, new B3.a(this) { // from class: a4.T

            /* renamed from: o, reason: collision with root package name */
            public final /* synthetic */ U f8089o;

            {
                this.f8089o = this;
            }

            @Override // B3.a
            public final Object a() {
                W3.a[] childSerializers;
                ArrayList arrayList;
                W3.a[] typeParametersSerializers;
                switch (i8) {
                    case 0:
                        A a6 = this.f8089o.f8091b;
                        return (a6 == null || (childSerializers = a6.childSerializers()) == null) ? S.f8087b : childSerializers;
                    case 1:
                        A a7 = this.f8089o.f8091b;
                        if (a7 == null || (typeParametersSerializers = a7.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(typeParametersSerializers.length);
                            for (W3.a aVar : typeParametersSerializers) {
                                arrayList.add(aVar.getDescriptor());
                            }
                        }
                        return S.c(arrayList);
                    default:
                        U u4 = this.f8089o;
                        return Integer.valueOf(S.e(u4, (Y3.g[]) u4.f8099j.getValue()));
                }
            }
        });
        final int i9 = 1;
        this.f8099j = AbstractC1291E.t(hVar, new B3.a(this) { // from class: a4.T

            /* renamed from: o, reason: collision with root package name */
            public final /* synthetic */ U f8089o;

            {
                this.f8089o = this;
            }

            @Override // B3.a
            public final Object a() {
                W3.a[] childSerializers;
                ArrayList arrayList;
                W3.a[] typeParametersSerializers;
                switch (i9) {
                    case 0:
                        A a6 = this.f8089o.f8091b;
                        return (a6 == null || (childSerializers = a6.childSerializers()) == null) ? S.f8087b : childSerializers;
                    case 1:
                        A a7 = this.f8089o.f8091b;
                        if (a7 == null || (typeParametersSerializers = a7.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(typeParametersSerializers.length);
                            for (W3.a aVar : typeParametersSerializers) {
                                arrayList.add(aVar.getDescriptor());
                            }
                        }
                        return S.c(arrayList);
                    default:
                        U u4 = this.f8089o;
                        return Integer.valueOf(S.e(u4, (Y3.g[]) u4.f8099j.getValue()));
                }
            }
        });
        final int i10 = 2;
        this.f8100k = AbstractC1291E.t(hVar, new B3.a(this) { // from class: a4.T

            /* renamed from: o, reason: collision with root package name */
            public final /* synthetic */ U f8089o;

            {
                this.f8089o = this;
            }

            @Override // B3.a
            public final Object a() {
                W3.a[] childSerializers;
                ArrayList arrayList;
                W3.a[] typeParametersSerializers;
                switch (i10) {
                    case 0:
                        A a6 = this.f8089o.f8091b;
                        return (a6 == null || (childSerializers = a6.childSerializers()) == null) ? S.f8087b : childSerializers;
                    case 1:
                        A a7 = this.f8089o.f8091b;
                        if (a7 == null || (typeParametersSerializers = a7.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(typeParametersSerializers.length);
                            for (W3.a aVar : typeParametersSerializers) {
                                arrayList.add(aVar.getDescriptor());
                            }
                        }
                        return S.c(arrayList);
                    default:
                        U u4 = this.f8089o;
                        return Integer.valueOf(S.e(u4, (Y3.g[]) u4.f8099j.getValue()));
                }
            }
        });
    }

    @Override // Y3.g
    public final int a(String str) {
        C3.l.f(str, "name");
        Integer num = (Integer) this.f8097h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // Y3.g
    public final String b() {
        return this.f8090a;
    }

    @Override // Y3.g
    public m4.l c() {
        return Y3.k.f7898m;
    }

    @Override // Y3.g
    public final List d() {
        return C1314v.f13647n;
    }

    @Override // Y3.g
    public final int e() {
        return this.f8092c;
    }

    public boolean equals(Object obj) {
        int i5;
        if (this == obj) {
            return true;
        }
        if (obj instanceof U) {
            Y3.g gVar = (Y3.g) obj;
            if (C3.l.a(this.f8090a, gVar.b()) && Arrays.equals((Y3.g[]) this.f8099j.getValue(), (Y3.g[]) ((U) obj).f8099j.getValue())) {
                int e5 = gVar.e();
                int i6 = this.f8092c;
                if (i6 == e5) {
                    for (0; i5 < i6; i5 + 1) {
                        i5 = (C3.l.a(k(i5).b(), gVar.k(i5).b()) && C3.l.a(k(i5).c(), gVar.k(i5).c())) ? i5 + 1 : 0;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // Y3.g
    public final String f(int i5) {
        return this.f8094e[i5];
    }

    @Override // Y3.g
    public boolean g() {
        return false;
    }

    @Override // a4.InterfaceC0490j
    public final Set h() {
        return this.f8097h.keySet();
    }

    public int hashCode() {
        return ((Number) this.f8100k.getValue()).intValue();
    }

    @Override // Y3.g
    public final boolean i() {
        return false;
    }

    @Override // Y3.g
    public final List j(int i5) {
        List list = this.f8095f[i5];
        return list == null ? C1314v.f13647n : list;
    }

    @Override // Y3.g
    public Y3.g k(int i5) {
        return ((W3.a[]) this.f8098i.getValue())[i5].getDescriptor();
    }

    @Override // Y3.g
    public final boolean l(int i5) {
        return this.f8096g[i5];
    }

    public final void m(String str, boolean z4) {
        C3.l.f(str, "name");
        int i5 = this.f8093d + 1;
        this.f8093d = i5;
        String[] strArr = this.f8094e;
        strArr[i5] = str;
        this.f8096g[i5] = z4;
        this.f8095f[i5] = null;
        if (i5 == this.f8092c - 1) {
            HashMap hashMap = new HashMap();
            int length = strArr.length;
            for (int i6 = 0; i6 < length; i6++) {
                hashMap.put(strArr[i6], Integer.valueOf(i6));
            }
            this.f8097h = hashMap;
        }
    }

    public String toString() {
        return AbstractC1306n.s0(m4.d.S(0, this.f8092c), ", ", B1.s.k(new StringBuilder(), this.f8090a, '('), ")", new N2.b(4, this), 24);
    }
}

package N;

import X.C0467b;
import android.os.Trace;
import java.util.List;
import java.util.Set;
import m.C0987A;
import p3.AbstractC1304l;

/* renamed from: N.w0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0384w0 extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0388y0 f5769o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C0987A f5770p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C0987A f5771q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ List f5772r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ List f5773s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ C0987A f5774t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ List f5775u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ C0987A f5776v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ Set f5777w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0384w0(C0388y0 c0388y0, C0987A c0987a, C0987A c0987a2, List list, List list2, C0987A c0987a3, List list3, C0987A c0987a4, Set set) {
        super(1);
        this.f5769o = c0388y0;
        this.f5770p = c0987a;
        this.f5771q = c0987a2;
        this.f5772r = list;
        this.f5773s = list2;
        this.f5774t = c0987a3;
        this.f5775u = list3;
        this.f5776v = c0987a4;
        this.f5777w = set;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        boolean v4;
        C0987A c0987a;
        boolean z4;
        C0987A c0987a2;
        boolean z5;
        long longValue = ((Number) obj).longValue();
        C0388y0 c0388y0 = this.f5769o;
        synchronized (c0388y0.f5794b) {
            v4 = c0388y0.v();
        }
        boolean z6 = true;
        if (v4) {
            C0388y0 c0388y02 = this.f5769o;
            Trace.beginSection("Recomposer:animation");
            try {
                c0388y02.f5793a.a(longValue);
                synchronized (X.n.f7749b) {
                    C0987A c0987a3 = ((C0467b) X.n.f7756i.get()).f7712h;
                    if (c0987a3 != null) {
                        z5 = c0987a3.h();
                    }
                }
                if (z5) {
                    X.n.a();
                }
            } finally {
            }
        }
        C0388y0 c0388y03 = this.f5769o;
        C0987A c0987a4 = this.f5770p;
        C0987A c0987a5 = this.f5771q;
        List list = this.f5772r;
        List list2 = this.f5773s;
        C0987A c0987a6 = this.f5774t;
        List list3 = this.f5775u;
        C0987A c0987a7 = this.f5776v;
        Set set = this.f5777w;
        Trace.beginSection("Recomposer:recompose");
        try {
            C0388y0.r(c0388y03);
            synchronized (c0388y03.f5794b) {
                try {
                    P.d dVar = c0388y03.f5800h;
                    int i5 = dVar.f6367p;
                    if (i5 > 0) {
                        Object[] objArr = dVar.f6365n;
                        int i6 = 0;
                        do {
                            list.add((C0381v) objArr[i6]);
                            i6++;
                        } while (i6 < i5);
                    }
                    c0388y03.f5800h.g();
                } finally {
                }
            }
            c0987a4.b();
            c0987a5.b();
        } finally {
        }
        while (true) {
            if (!(list.isEmpty() ^ z6) && !(list2.isEmpty() ^ z6)) {
                break;
            }
            C0987A c0987a8 = c0987a4;
            try {
                try {
                    int size = list.size();
                    int i7 = 0;
                    while (i7 < size) {
                        try {
                            C0381v c0381v = (C0381v) list.get(i7);
                            c0987a = c0987a8;
                            try {
                                C0381v q5 = C0388y0.q(c0388y03, c0381v, c0987a);
                                if (q5 != null) {
                                    list3.add(q5);
                                }
                                c0987a5.a(c0381v);
                                i7++;
                                c0987a8 = c0987a;
                            } catch (Exception e5) {
                                e = e5;
                                z4 = z6;
                                C0388y0.C(c0388y03, e, z4, 2);
                                C0386x0.j(c0388y03, list, list2, list3, c0987a6, c0987a7, c0987a, c0987a5);
                                list.clear();
                                return o3.z.f13166a;
                            }
                        } catch (Exception e6) {
                            e = e6;
                            c0987a = c0987a8;
                        }
                    }
                    c0987a4 = c0987a8;
                    list.clear();
                    if (c0987a4.h() || c0388y03.f5800h.l()) {
                        synchronized (c0388y03.f5794b) {
                            try {
                                List x4 = c0388y03.x();
                                int size2 = x4.size();
                                for (int i8 = 0; i8 < size2; i8++) {
                                    C0381v c0381v2 = (C0381v) x4.get(i8);
                                    if (!c0987a5.c(c0381v2) && c0381v2.v(set)) {
                                        list.add(c0381v2);
                                    }
                                }
                                P.d dVar2 = c0388y03.f5800h;
                                int i9 = dVar2.f6367p;
                                int i10 = 0;
                                for (int i11 = 0; i11 < i9; i11++) {
                                    C0381v c0381v3 = (C0381v) dVar2.f6365n[i11];
                                    if (!c0987a5.c(c0381v3) && !list.contains(c0381v3)) {
                                        list.add(c0381v3);
                                        i10++;
                                    } else if (i10 > 0) {
                                        Object[] objArr2 = dVar2.f6365n;
                                        objArr2[i11 - i10] = objArr2[i11];
                                    }
                                }
                                int i12 = i9 - i10;
                                AbstractC1304l.O(i12, i9, null, dVar2.f6365n);
                                dVar2.f6367p = i12;
                            } finally {
                            }
                        }
                    }
                    if (list.isEmpty()) {
                        try {
                            C0386x0.l(list2, c0388y03);
                            while (!list2.isEmpty()) {
                                List A4 = c0388y03.A(list2, c0987a4);
                                c0987a6.getClass();
                                for (Object obj2 : A4) {
                                    c0987a6.f11533b[c0987a6.d(obj2)] = obj2;
                                }
                                C0386x0.l(list2, c0388y03);
                            }
                        } catch (Exception e7) {
                            C0388y0.C(c0388y03, e7, true, 2);
                            C0386x0.j(c0388y03, list, list2, list3, c0987a6, c0987a7, c0987a4, c0987a5);
                        }
                    }
                    z6 = true;
                } finally {
                    list.clear();
                }
            } catch (Exception e8) {
                e = e8;
                c0987a = c0987a8;
                z4 = true;
            }
        }
        try {
            if (list3.isEmpty() ^ z6) {
                try {
                    int size3 = list3.size();
                    for (int i13 = 0; i13 < size3; i13++) {
                        c0987a7.a((C0381v) list3.get(i13));
                    }
                    int size4 = list3.size();
                    for (int i14 = 0; i14 < size4; i14++) {
                        ((C0381v) list3.get(i14)).f();
                    }
                    list3.clear();
                } catch (Exception e9) {
                    C0388y0.C(c0388y03, e9, false, 6);
                    C0386x0.j(c0388y03, list, list2, list3, c0987a6, c0987a7, c0987a4, c0987a5);
                    list3.clear();
                }
            }
            char c5 = 7;
            try {
                if (c0987a6.h()) {
                    try {
                        c0987a7.i(c0987a6);
                        Object[] objArr3 = c0987a6.f11533b;
                        long[] jArr = c0987a6.f11532a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i15 = length;
                            int i16 = 0;
                            while (true) {
                                long j5 = jArr[i16];
                                long[] jArr2 = jArr;
                                if ((((~j5) << c5) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i17 = 8 - ((~(i16 - i15)) >>> 31);
                                    for (int i18 = 0; i18 < i17; i18++) {
                                        if ((j5 & 255) < 128) {
                                            ((C0381v) objArr3[(i16 << 3) + i18]).h();
                                        }
                                        j5 >>= 8;
                                    }
                                    if (i17 != 8) {
                                        break;
                                    }
                                }
                                int i19 = i15;
                                if (i16 == i19) {
                                    break;
                                }
                                i16++;
                                i15 = i19;
                                jArr = jArr2;
                                c5 = 7;
                            }
                        }
                    } catch (Exception e10) {
                        C0388y0.C(c0388y03, e10, false, 6);
                        C0386x0.j(c0388y03, list, list2, list3, c0987a6, c0987a7, c0987a4, c0987a5);
                        c0987a6.b();
                    }
                }
                if (c0987a7.h()) {
                    try {
                        try {
                            Object[] objArr4 = c0987a7.f11533b;
                            long[] jArr3 = c0987a7.f11532a;
                            int length2 = jArr3.length - 2;
                            if (length2 >= 0) {
                                int i20 = 0;
                                while (true) {
                                    long j6 = jArr3[i20];
                                    c0987a2 = c0987a4;
                                    if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i21 = 8 - ((~(i20 - length2)) >>> 31);
                                        long j7 = j6;
                                        for (int i22 = 0; i22 < i21; i22++) {
                                            if ((j7 & 255) < 128) {
                                                try {
                                                    ((C0381v) objArr4[(i20 << 3) + i22]).i();
                                                } catch (Exception e11) {
                                                    e = e11;
                                                    C0388y0.C(c0388y03, e, false, 6);
                                                    C0386x0.j(c0388y03, list, list2, list3, c0987a6, c0987a7, c0987a2, c0987a5);
                                                    c0987a7.b();
                                                    return o3.z.f13166a;
                                                }
                                            }
                                            j7 >>= 8;
                                        }
                                        if (i21 != 8) {
                                            break;
                                        }
                                    }
                                    if (i20 == length2) {
                                        break;
                                    }
                                    i20++;
                                    c0987a4 = c0987a2;
                                }
                            } else {
                                c0987a2 = c0987a4;
                            }
                        } catch (Exception e12) {
                            e = e12;
                            c0987a2 = c0987a4;
                        }
                    } finally {
                        c0987a7.b();
                    }
                } else {
                    c0987a2 = c0987a4;
                }
                synchronized (c0388y03.f5794b) {
                    c0388y03.u();
                }
                X.n.k().m();
                c0987a5.b();
                c0987a2.b();
                c0388y03.f5806n = null;
                return o3.z.f13166a;
            } finally {
                c0987a6.b();
            }
        } finally {
            list3.clear();
        }
    }
}

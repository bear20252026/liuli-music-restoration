package N;

import java.util.ArrayList;
import java.util.List;
import m.C1011p;
import p3.AbstractC1291E;

/* renamed from: N.l0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0363l0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f5645a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5646b;

    /* renamed from: c, reason: collision with root package name */
    public int f5647c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f5648d;

    /* renamed from: e, reason: collision with root package name */
    public final C1011p f5649e;

    /* renamed from: f, reason: collision with root package name */
    public final o3.o f5650f;

    public C0363l0(int i5, ArrayList arrayList) {
        this.f5645a = arrayList;
        this.f5646b = i5;
        if (!(i5 >= 0)) {
            C0346d.a0("Invalid start index");
            throw null;
        }
        this.f5648d = new ArrayList();
        C1011p c1011p = new C1011p();
        int size = arrayList.size();
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            Q q5 = (Q) this.f5645a.get(i7);
            int i8 = q5.f5566c;
            int i9 = q5.f5567d;
            c1011p.i(i8, new K(i7, i6, i9));
            i6 += i9;
        }
        this.f5649e = c1011p;
        this.f5650f = AbstractC1291E.u(new A.b(17, this));
    }

    public final boolean a(int i5, int i6) {
        int i7;
        C1011p c1011p = this.f5649e;
        K k5 = (K) c1011p.f(i5);
        if (k5 == null) {
            return false;
        }
        int i8 = k5.f5536b;
        int i9 = i6 - k5.f5537c;
        k5.f5537c = i6;
        if (i9 == 0) {
            return true;
        }
        Object[] objArr = c1011p.f11590c;
        long[] jArr = c1011p.f11588a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i10 = 0;
        while (true) {
            long j5 = jArr[i10];
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j5) < 128) {
                        K k6 = (K) objArr[(i10 << 3) + i12];
                        if (k6.f5536b >= i8 && !k6.equals(k5) && (i7 = k6.f5536b + i9) >= 0) {
                            k6.f5536b = i7;
                        }
                    }
                    j5 >>= 8;
                }
                if (i11 != 8) {
                    return true;
                }
            }
            if (i10 == length) {
                return true;
            }
            i10++;
        }
    }
}

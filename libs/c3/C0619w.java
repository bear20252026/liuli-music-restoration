package c3;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* renamed from: c3.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0619w extends AbstractMap implements Serializable {

    /* renamed from: w, reason: collision with root package name */
    public static final Object f8921w = new Object();

    /* renamed from: n, reason: collision with root package name */
    public transient Object f8922n;

    /* renamed from: o, reason: collision with root package name */
    public transient int[] f8923o;

    /* renamed from: p, reason: collision with root package name */
    public transient Object[] f8924p;

    /* renamed from: q, reason: collision with root package name */
    public transient Object[] f8925q;

    /* renamed from: r, reason: collision with root package name */
    public transient int f8926r;

    /* renamed from: s, reason: collision with root package name */
    public transient int f8927s;

    /* renamed from: t, reason: collision with root package name */
    public transient C0616t f8928t;

    /* renamed from: u, reason: collision with root package name */
    public transient C0616t f8929u;

    /* renamed from: v, reason: collision with root package name */
    public transient C0611o f8930v;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.AbstractMap, c3.w] */
    public static C0619w a() {
        ?? abstractMap = new AbstractMap();
        abstractMap.f8926r = Math.min(Math.max(8, 1), 1073741823);
        return abstractMap;
    }

    public final Map b() {
        Object obj = this.f8922n;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (h()) {
            return;
        }
        this.f8926r += 32;
        Map b5 = b();
        if (b5 != null) {
            this.f8926r = Math.min(Math.max(size(), 3), 1073741823);
            b5.clear();
            this.f8922n = null;
            this.f8927s = 0;
            return;
        }
        Arrays.fill(k(), 0, this.f8927s, (Object) null);
        Arrays.fill(l(), 0, this.f8927s, (Object) null);
        Object obj = this.f8922n;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(j(), 0, this.f8927s, 0);
        this.f8927s = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map b5 = b();
        return b5 != null ? b5.containsKey(obj) : e(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map b5 = b();
        if (b5 != null) {
            return b5.containsValue(obj);
        }
        for (int i5 = 0; i5 < this.f8927s; i5++) {
            if (m4.d.y(obj, l()[i5])) {
                return true;
            }
        }
        return false;
    }

    public final int d() {
        return (1 << (this.f8926r & 31)) - 1;
    }

    public final int e(Object obj) {
        if (h()) {
            return -1;
        }
        int u4 = AbstractC0614r.u(obj);
        int d5 = d();
        Object obj2 = this.f8922n;
        Objects.requireNonNull(obj2);
        int v4 = AbstractC0614r.v(u4 & d5, obj2);
        if (v4 == 0) {
            return -1;
        }
        int i5 = ~d5;
        int i6 = u4 & i5;
        do {
            int i7 = v4 - 1;
            int i8 = j()[i7];
            if ((i8 & i5) == i6 && m4.d.y(obj, k()[i7])) {
                return i7;
            }
            v4 = i8 & d5;
        } while (v4 != 0);
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        C0616t c0616t = this.f8929u;
        if (c0616t != null) {
            return c0616t;
        }
        C0616t c0616t2 = new C0616t(this, 0);
        this.f8929u = c0616t2;
        return c0616t2;
    }

    public final void g(int i5, int i6) {
        Object obj = this.f8922n;
        Objects.requireNonNull(obj);
        int[] j5 = j();
        Object[] k5 = k();
        Object[] l5 = l();
        int size = size();
        int i7 = size - 1;
        if (i5 >= i7) {
            k5[i5] = null;
            l5[i5] = null;
            j5[i5] = 0;
            return;
        }
        Object obj2 = k5[i7];
        k5[i5] = obj2;
        l5[i5] = l5[i7];
        k5[i7] = null;
        l5[i7] = null;
        j5[i5] = j5[i7];
        j5[i7] = 0;
        int u4 = AbstractC0614r.u(obj2) & i6;
        int v4 = AbstractC0614r.v(u4, obj);
        if (v4 == size) {
            AbstractC0614r.w(u4, i5 + 1, obj);
            return;
        }
        while (true) {
            int i8 = v4 - 1;
            int i9 = j5[i8];
            int i10 = i9 & i6;
            if (i10 == size) {
                j5[i8] = AbstractC0614r.p(i9, i5 + 1, i6);
                return;
            }
            v4 = i10;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map b5 = b();
        if (b5 != null) {
            return b5.get(obj);
        }
        int e5 = e(obj);
        if (e5 == -1) {
            return null;
        }
        return l()[e5];
    }

    public final boolean h() {
        return this.f8922n == null;
    }

    public final Object i(Object obj) {
        boolean h5 = h();
        Object obj2 = f8921w;
        if (h5) {
            return obj2;
        }
        int d5 = d();
        Object obj3 = this.f8922n;
        Objects.requireNonNull(obj3);
        int r5 = AbstractC0614r.r(obj, null, d5, obj3, j(), k(), null);
        if (r5 == -1) {
            return obj2;
        }
        Object obj4 = l()[r5];
        g(r5, d5);
        this.f8927s--;
        this.f8926r += 32;
        return obj4;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    public final int[] j() {
        int[] iArr = this.f8923o;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final Object[] k() {
        Object[] objArr = this.f8924p;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        C0616t c0616t = this.f8928t;
        if (c0616t != null) {
            return c0616t;
        }
        C0616t c0616t2 = new C0616t(this, 1);
        this.f8928t = c0616t2;
        return c0616t2;
    }

    public final Object[] l() {
        Object[] objArr = this.f8925q;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final int m(int i5, int i6, int i7, int i8) {
        Object h5 = AbstractC0614r.h(i6);
        int i9 = i6 - 1;
        if (i8 != 0) {
            AbstractC0614r.w(i7 & i9, i8 + 1, h5);
        }
        Object obj = this.f8922n;
        Objects.requireNonNull(obj);
        int[] j5 = j();
        for (int i10 = 0; i10 <= i5; i10++) {
            int v4 = AbstractC0614r.v(i10, obj);
            while (v4 != 0) {
                int i11 = v4 - 1;
                int i12 = j5[i11];
                int i13 = ((~i5) & i12) | i10;
                int i14 = i13 & i9;
                int v5 = AbstractC0614r.v(i14, h5);
                AbstractC0614r.w(i14, v4, h5);
                j5[i11] = AbstractC0614r.p(i13, v5, i9);
                v4 = i12 & i5;
            }
        }
        this.f8922n = h5;
        this.f8926r = AbstractC0614r.p(this.f8926r, 32 - Integer.numberOfLeadingZeros(i9), 31);
        return i9;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00ef  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x0102 -> B:47:0x00e8). Please report as a decompilation issue!!! */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object put(java.lang.Object r21, java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c3.C0619w.put(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map b5 = b();
        if (b5 != null) {
            return b5.remove(obj);
        }
        Object i5 = i(obj);
        if (i5 == f8921w) {
            return null;
        }
        return i5;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map b5 = b();
        return b5 != null ? b5.size() : this.f8927s;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        C0611o c0611o = this.f8930v;
        if (c0611o != null) {
            return c0611o;
        }
        C0611o c0611o2 = new C0611o(1, this);
        this.f8930v = c0611o2;
        return c0611o2;
    }
}

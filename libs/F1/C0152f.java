package F1;

import G.C0182k;
import android.content.Context;
import android.content.IntentFilter;
import android.util.SparseArray;
import c3.AbstractC0582K;
import c3.AbstractC0584M;
import c3.AbstractC0614r;
import c3.C0579H;
import c3.f0;
import java.util.Objects;
import u1.C1518e;

/* renamed from: F1.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0152f {

    /* renamed from: c, reason: collision with root package name */
    public static final C0152f f2423c = new C0152f(AbstractC0582K.p(C0151e.f2419d));

    /* renamed from: d, reason: collision with root package name */
    public static final f0 f2424d;

    /* renamed from: e, reason: collision with root package name */
    public static final AbstractC0584M f2425e;

    /* renamed from: a, reason: collision with root package name */
    public final SparseArray f2426a = new SparseArray();

    /* renamed from: b, reason: collision with root package name */
    public final int f2427b;

    static {
        Object[] objArr = {2, 5, 6};
        AbstractC0614r.d(3, objArr);
        f2424d = AbstractC0582K.i(3, objArr);
        C0182k c0182k = new C0182k(4);
        c0182k.t(5, 6);
        c0182k.t(17, 6);
        c0182k.t(7, 6);
        c0182k.t(30, 10);
        c0182k.t(18, 6);
        c0182k.t(6, 8);
        c0182k.t(8, 8);
        c0182k.t(14, 8);
        f2425e = c0182k.d();
    }

    public C0152f(f0 f0Var) {
        for (int i5 = 0; i5 < f0Var.f8861q; i5++) {
            C0151e c0151e = (C0151e) f0Var.get(i5);
            this.f2426a.put(c0151e.f2420a, c0151e);
        }
        int i6 = 0;
        for (int i7 = 0; i7 < this.f2426a.size(); i7++) {
            i6 = Math.max(i6, ((C0151e) this.f2426a.valueAt(i7)).f2421b);
        }
        this.f2427b = i6;
    }

    public static f0 a(int[] iArr, int i5) {
        C0579H j5 = AbstractC0582K.j();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i6 : iArr) {
            j5.a(new C0151e(i6, i5));
        }
        return j5.h();
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a9, code lost:
    
        if ("Xiaomi".equals(r3) == false) goto L44;
     */
    /* JADX WARN: Type inference failed for: r8v2, types: [c3.E, c3.N] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static F1.C0152f b(android.content.Context r5, android.content.Intent r6, u1.C1518e r7, F1.C0158l r8) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: F1.C0152f.b(android.content.Context, android.content.Intent, u1.e, F1.l):F1.f");
    }

    public static C0152f c(Context context, C1518e c1518e, C0158l c0158l) {
        return b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), c1518e, c0158l);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ce, code lost:
    
        if (r15 != 5) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.util.Pair d(u1.C1518e r17, u1.C1530q r18) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: F1.C0152f.d(u1.e, u1.q):android.util.Pair");
    }

    public final boolean e(int i5) {
        SparseArray sparseArray = this.f2426a;
        int i6 = x1.y.f16720a;
        return sparseArray.indexOfKey(i5) >= 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0014, code lost:
    
        if (r3 == null) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r9) {
        /*
            r8 = this;
            r0 = 1
            if (r8 != r9) goto L4
            return r0
        L4:
            boolean r1 = r9 instanceof F1.C0152f
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            F1.f r9 = (F1.C0152f) r9
            android.util.SparseArray r1 = r8.f2426a
            android.util.SparseArray r3 = r9.f2426a
            int r4 = x1.y.f16720a
            if (r1 != 0) goto L17
            if (r3 != 0) goto L19
            goto L49
        L17:
            if (r3 != 0) goto L1b
        L19:
            r1 = r2
            goto L4a
        L1b:
            int r4 = x1.y.f16720a
            r5 = 31
            if (r4 < r5) goto L26
            boolean r1 = x1.o.h(r1, r3)
            goto L4a
        L26:
            int r4 = r1.size()
            int r5 = r3.size()
            if (r4 == r5) goto L31
            goto L19
        L31:
            r5 = r2
        L32:
            if (r5 >= r4) goto L49
            int r6 = r1.keyAt(r5)
            java.lang.Object r7 = r1.valueAt(r5)
            java.lang.Object r6 = r3.get(r6)
            boolean r6 = java.util.Objects.equals(r7, r6)
            if (r6 != 0) goto L47
            goto L19
        L47:
            int r5 = r5 + r0
            goto L32
        L49:
            r1 = r0
        L4a:
            if (r1 == 0) goto L53
            int r1 = r8.f2427b
            int r9 = r9.f2427b
            if (r1 != r9) goto L53
            goto L54
        L53:
            r0 = r2
        L54:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: F1.C0152f.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i5;
        SparseArray sparseArray = this.f2426a;
        if (x1.y.f16720a >= 31) {
            i5 = sparseArray.contentHashCode();
        } else {
            int i6 = 17;
            for (int i7 = 0; i7 < sparseArray.size(); i7++) {
                i6 = Objects.hashCode(sparseArray.valueAt(i7)) + ((sparseArray.keyAt(i7) + (i6 * 31)) * 31);
            }
            i5 = i6;
        }
        return (i5 * 31) + this.f2427b;
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f2427b + ", audioProfiles=" + this.f2426a + "]";
    }
}

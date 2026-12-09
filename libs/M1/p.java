package M1;

import B2.C0045i;
import D1.U;
import D1.t0;
import G1.A;
import K1.h0;
import android.content.Context;
import android.media.AudioManager;
import android.media.Spatializer;
import android.text.TextUtils;
import android.util.Pair;
import c3.AbstractC0582K;
import c3.C0620x;
import c3.d0;
import c3.f0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.RandomAccess;
import u1.C1518e;
import u1.C1530q;
import u1.i0;
import u1.k0;
import u1.m0;
import x1.y;

/* loaded from: classes.dex */
public final class p extends t implements t0 {

    /* renamed from: j, reason: collision with root package name */
    public static final d0 f5394j = new C0620x(new I0.o(2));

    /* renamed from: c, reason: collision with root package name */
    public final Object f5395c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f5396d;

    /* renamed from: e, reason: collision with root package name */
    public final C0045i f5397e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f5398f;

    /* renamed from: g, reason: collision with root package name */
    public i f5399g;

    /* renamed from: h, reason: collision with root package name */
    public final A f5400h;

    /* renamed from: i, reason: collision with root package name */
    public C1518e f5401i;

    public p(Context context) {
        Spatializer spatializer;
        C0045i c0045i = new C0045i(14);
        String str = i.f5348z0;
        i iVar = new i(new h(context));
        this.f5395c = new Object();
        A a5 = null;
        this.f5396d = context != null ? context.getApplicationContext() : null;
        this.f5397e = c0045i;
        this.f5399g = iVar;
        this.f5401i = C1518e.f15174g;
        boolean z4 = context != null && y.D(context);
        this.f5398f = z4;
        if (!z4 && context != null && y.f16720a >= 32) {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager != null) {
                spatializer = audioManager.getSpatializer();
                a5 = new A(spatializer);
            }
            this.f5400h = a5;
        }
        if (this.f5399g.f5359s0 && context == null) {
            x1.c.x("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static int b(int i5, int i6) {
        if (i5 == 0 || i5 != i6) {
            return Integer.bitCount(i5 & i6);
        }
        return Integer.MAX_VALUE;
    }

    public static void c(h0 h0Var, m0 m0Var, HashMap hashMap) {
        for (int i5 = 0; i5 < h0Var.f4562a; i5++) {
            i0 i0Var = (i0) m0Var.f15344A.get(h0Var.a(i5));
            if (i0Var != null) {
                u1.h0 h0Var2 = i0Var.f15256a;
                i0 i0Var2 = (i0) hashMap.get(Integer.valueOf(h0Var2.f15237c));
                if (i0Var2 == null || (i0Var2.f15257b.isEmpty() && !i0Var.f15257b.isEmpty())) {
                    hashMap.put(Integer.valueOf(h0Var2.f15237c), i0Var);
                }
            }
        }
    }

    public static int d(C1530q c1530q, String str, boolean z4) {
        if (!TextUtils.isEmpty(str) && str.equals(c1530q.f15468d)) {
            return 4;
        }
        String g5 = g(str);
        String g6 = g(c1530q.f15468d);
        if (g6 == null || g5 == null) {
            return (z4 && g6 == null) ? 1 : 0;
        }
        if (g6.startsWith(g5) || g5.startsWith(g6)) {
            return 3;
        }
        int i5 = y.f16720a;
        return g6.split("-", 2)[0].equals(g5.split("-", 2)[0]) ? 2 : 0;
    }

    public static String g(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    public static boolean h(i iVar, int i5, C1530q c1530q) {
        if ((i5 & 3584) == 0) {
            return false;
        }
        k0 k0Var = iVar.f15364s;
        if (k0Var.f15276c && (i5 & 2048) == 0) {
            return false;
        }
        if (k0Var.f15275b) {
            return !(c1530q.f15459E != 0 || c1530q.f15460F != 0) || ((i5 & 1024) != 0);
        }
        return true;
    }

    public static Pair i(int i5, s sVar, int[][][] iArr, m mVar, Comparator comparator) {
        RandomAccess randomAccess;
        boolean z4;
        s sVar2 = sVar;
        ArrayList arrayList = new ArrayList();
        int i6 = 0;
        while (i6 < sVar2.f5404a) {
            if (i5 == sVar2.f5405b[i6]) {
                h0 h0Var = sVar2.f5406c[i6];
                for (int i7 = 0; i7 < h0Var.f4562a; i7++) {
                    u1.h0 a5 = h0Var.a(i7);
                    f0 h5 = mVar.h(i6, a5, iArr[i6][i7]);
                    int i8 = a5.f15235a;
                    boolean[] zArr = new boolean[i8];
                    for (int i9 = 0; i9 < i8; i9++) {
                        n nVar = (n) h5.get(i9);
                        int a6 = nVar.a();
                        if (!zArr[i9] && a6 != 0) {
                            if (a6 == 1) {
                                randomAccess = AbstractC0582K.p(nVar);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(nVar);
                                for (int i10 = i9 + 1; i10 < i8; i10++) {
                                    n nVar2 = (n) h5.get(i10);
                                    if (nVar2.a() == 2 && nVar.b(nVar2)) {
                                        arrayList2.add(nVar2);
                                        z4 = true;
                                        zArr[i10] = true;
                                    } else {
                                        z4 = true;
                                    }
                                }
                                randomAccess = arrayList2;
                            }
                            arrayList.add(randomAccess);
                        }
                    }
                }
            }
            i6++;
            sVar2 = sVar;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i11 = 0; i11 < list.size(); i11++) {
            iArr2[i11] = ((n) list.get(i11)).f5377p;
        }
        n nVar3 = (n) list.get(0);
        return Pair.create(new q(nVar3.f5376o, iArr2), Integer.valueOf(nVar3.f5375n));
    }

    @Override // M1.t
    public final void a(C1518e c1518e) {
        boolean z4;
        synchronized (this.f5395c) {
            z4 = !this.f5401i.equals(c1518e);
            this.f5401i = c1518e;
        }
        if (z4) {
            f();
        }
    }

    public final i e() {
        i iVar;
        synchronized (this.f5395c) {
            iVar = this.f5399g;
        }
        return iVar;
    }

    public final void f() {
        boolean z4;
        u uVar;
        A a5;
        synchronized (this.f5395c) {
            try {
                z4 = this.f5399g.f5359s0 && !this.f5398f && y.f16720a >= 32 && (a5 = this.f5400h) != null && a5.f2690a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z4 || (uVar = this.f5410a) == null) {
            return;
        }
        ((U) uVar).f1462u.e(10);
    }

    public final void j(i iVar) {
        boolean z4;
        iVar.getClass();
        synchronized (this.f5395c) {
            z4 = !this.f5399g.equals(iVar);
            this.f5399g = iVar;
        }
        if (z4) {
            if (iVar.f5359s0 && this.f5396d == null) {
                x1.c.x("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
            }
            u uVar = this.f5410a;
            if (uVar != null) {
                ((U) uVar).f1462u.e(10);
            }
        }
    }
}

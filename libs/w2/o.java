package w2;

import Q1.I;
import Q1.K;
import android.util.SparseArray;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final I f16363a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f16364b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f16365c;

    /* renamed from: f, reason: collision with root package name */
    public final K f16368f;

    /* renamed from: g, reason: collision with root package name */
    public byte[] f16369g;

    /* renamed from: h, reason: collision with root package name */
    public int f16370h;

    /* renamed from: i, reason: collision with root package name */
    public int f16371i;

    /* renamed from: j, reason: collision with root package name */
    public long f16372j;

    /* renamed from: l, reason: collision with root package name */
    public long f16374l;

    /* renamed from: p, reason: collision with root package name */
    public long f16378p;

    /* renamed from: q, reason: collision with root package name */
    public long f16379q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f16380r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f16381s;

    /* renamed from: d, reason: collision with root package name */
    public final SparseArray f16366d = new SparseArray();

    /* renamed from: e, reason: collision with root package name */
    public final SparseArray f16367e = new SparseArray();

    /* renamed from: m, reason: collision with root package name */
    public n f16375m = new Object();

    /* renamed from: n, reason: collision with root package name */
    public n f16376n = new Object();

    /* renamed from: k, reason: collision with root package name */
    public boolean f16373k = false;

    /* renamed from: o, reason: collision with root package name */
    public boolean f16377o = false;

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, w2.n] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, w2.n] */
    public o(I i5, boolean z4, boolean z5) {
        this.f16363a = i5;
        this.f16364b = z4;
        this.f16365c = z5;
        byte[] bArr = new byte[128];
        this.f16369g = bArr;
        this.f16368f = new K(bArr, 0, 0);
        n nVar = this.f16376n;
        nVar.f16348b = false;
        nVar.f16347a = false;
    }

    public final void a() {
        boolean z4;
        int i5;
        boolean z5 = false;
        if (this.f16364b) {
            n nVar = this.f16376n;
            z4 = nVar.f16348b && ((i5 = nVar.f16351e) == 7 || i5 == 2);
        } else {
            z4 = this.f16381s;
        }
        boolean z6 = this.f16380r;
        int i6 = this.f16371i;
        if (i6 == 5 || (z4 && i6 == 1)) {
            z5 = true;
        }
        this.f16380r = z6 | z5;
    }
}

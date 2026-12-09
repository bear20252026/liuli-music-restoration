package R1;

import Q1.C;
import Q1.C0438j;
import Q1.C0439k;
import Q1.I;
import Q1.o;
import Q1.p;
import Q1.q;
import b3.AbstractC0545d;
import java.nio.charset.Charset;
import java.util.Arrays;
import u1.N;
import x1.y;

/* loaded from: classes.dex */
public final class a implements o {

    /* renamed from: p, reason: collision with root package name */
    public static final int[] f6925p = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* renamed from: q, reason: collision with root package name */
    public static final int[] f6926q;

    /* renamed from: r, reason: collision with root package name */
    public static final byte[] f6927r;

    /* renamed from: s, reason: collision with root package name */
    public static final byte[] f6928s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f6929t;

    /* renamed from: c, reason: collision with root package name */
    public boolean f6932c;

    /* renamed from: d, reason: collision with root package name */
    public long f6933d;

    /* renamed from: e, reason: collision with root package name */
    public int f6934e;

    /* renamed from: f, reason: collision with root package name */
    public int f6935f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f6936g;

    /* renamed from: h, reason: collision with root package name */
    public long f6937h;

    /* renamed from: j, reason: collision with root package name */
    public int f6939j;

    /* renamed from: k, reason: collision with root package name */
    public long f6940k;

    /* renamed from: l, reason: collision with root package name */
    public q f6941l;

    /* renamed from: m, reason: collision with root package name */
    public I f6942m;

    /* renamed from: n, reason: collision with root package name */
    public C f6943n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f6944o;

    /* renamed from: b, reason: collision with root package name */
    public final int f6931b = 0;

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f6930a = new byte[1];

    /* renamed from: i, reason: collision with root package name */
    public int f6938i = -1;

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        f6926q = iArr;
        int i5 = y.f16720a;
        Charset charset = AbstractC0545d.f8670c;
        f6927r = "#!AMR\n".getBytes(charset);
        f6928s = "#!AMR-WB\n".getBytes(charset);
        f6929t = iArr[8];
    }

    @Override // Q1.o
    public final void a() {
    }

    public final int c(C0439k c0439k) {
        boolean z4;
        c0439k.f6624s = 0;
        byte[] bArr = this.f6930a;
        c0439k.i(bArr, 0, 1, false);
        byte b5 = bArr[0];
        if ((b5 & 131) > 0) {
            throw N.a(null, "Invalid padding bits for frame header " + ((int) b5));
        }
        int i5 = (b5 >> 3) & 15;
        if (i5 >= 0 && i5 <= 15 && (((z4 = this.f6932c) && (i5 < 10 || i5 > 13)) || (!z4 && (i5 < 12 || i5 > 14)))) {
            return z4 ? f6926q[i5] : f6925p[i5];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.f6932c ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i5);
        throw N.a(null, sb.toString());
    }

    @Override // Q1.o
    public final void d(long j5, long j6) {
        this.f6933d = 0L;
        this.f6934e = 0;
        this.f6935f = 0;
        if (j5 != 0) {
            C c5 = this.f6943n;
            if (c5 instanceof C0438j) {
                this.f6940k = (Math.max(0L, j5 - ((C0438j) c5).f6613b) * 8000000) / r0.f6616e;
                return;
            }
        }
        this.f6940k = 0L;
    }

    @Override // Q1.o
    public final boolean e(p pVar) {
        return g((C0439k) pVar);
    }

    public final boolean g(C0439k c0439k) {
        c0439k.f6624s = 0;
        byte[] bArr = f6927r;
        byte[] bArr2 = new byte[bArr.length];
        c0439k.i(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.f6932c = false;
            c0439k.f(bArr.length);
            return true;
        }
        c0439k.f6624s = 0;
        byte[] bArr3 = f6928s;
        byte[] bArr4 = new byte[bArr3.length];
        c0439k.i(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.f6932c = true;
        c0439k.f(bArr3.length);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00b8  */
    @Override // Q1.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int i(Q1.p r20, Q1.s r21) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: R1.a.i(Q1.p, Q1.s):int");
    }

    @Override // Q1.o
    public final void m(q qVar) {
        this.f6941l = qVar;
        this.f6942m = qVar.z(0, 1);
        qVar.k();
    }
}

package x2;

import N0.j;
import Q1.I;
import Q1.q;
import java.math.RoundingMode;
import u1.C1529p;
import u1.C1530q;
import u1.M;
import u1.N;
import x1.r;
import x1.y;

/* renamed from: x2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1733a implements b {

    /* renamed from: m, reason: collision with root package name */
    public static final int[] f16735m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

    /* renamed from: n, reason: collision with root package name */
    public static final int[] f16736n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

    /* renamed from: a, reason: collision with root package name */
    public final q f16737a;

    /* renamed from: b, reason: collision with root package name */
    public final I f16738b;

    /* renamed from: c, reason: collision with root package name */
    public final j f16739c;

    /* renamed from: d, reason: collision with root package name */
    public final int f16740d;

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f16741e;

    /* renamed from: f, reason: collision with root package name */
    public final r f16742f;

    /* renamed from: g, reason: collision with root package name */
    public final int f16743g;

    /* renamed from: h, reason: collision with root package name */
    public final C1530q f16744h;

    /* renamed from: i, reason: collision with root package name */
    public int f16745i;

    /* renamed from: j, reason: collision with root package name */
    public long f16746j;

    /* renamed from: k, reason: collision with root package name */
    public int f16747k;

    /* renamed from: l, reason: collision with root package name */
    public long f16748l;

    public C1733a(q qVar, I i5, j jVar) {
        this.f16737a = qVar;
        this.f16738b = i5;
        this.f16739c = jVar;
        int i6 = jVar.f5875p;
        int max = Math.max(1, i6 / 10);
        this.f16743g = max;
        r rVar = new r((byte[]) jVar.f5878s);
        rVar.n();
        int n5 = rVar.n();
        this.f16740d = n5;
        int i7 = jVar.f5874o;
        int i8 = jVar.f5876q;
        int i9 = (((i8 - (i7 * 4)) * 8) / (jVar.f5877r * i7)) + 1;
        if (n5 != i9) {
            throw N.a(null, "Expected frames per block: " + i9 + "; got: " + n5);
        }
        int f5 = y.f(max, n5);
        this.f16741e = new byte[f5 * i8];
        this.f16742f = new r(n5 * 2 * i7 * f5);
        int i10 = ((i8 * i6) * 8) / n5;
        C1529p c1529p = new C1529p();
        c1529p.f15406m = M.i("audio/raw");
        c1529p.f15400g = i10;
        c1529p.f15401h = i10;
        c1529p.f15407n = max * 2 * i7;
        c1529p.f15386A = i7;
        c1529p.f15387B = i6;
        c1529p.f15388C = 2;
        this.f16744h = new C1530q(c1529p);
    }

    @Override // x2.b
    public final void a(long j5, int i5) {
        this.f16737a.K(new e(this.f16739c, this.f16740d, i5, j5));
        this.f16738b.d(this.f16744h);
    }

    @Override // x2.b
    public final void b(long j5) {
        this.f16745i = 0;
        this.f16746j = j5;
        this.f16747k = 0;
        this.f16748l = 0L;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0045 A[ADDED_TO_REGION, EDGE_INSN: B:50:0x0045->B:14:0x0045 BREAK  A[LOOP:0: B:5:0x0023->B:11:0x003f], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x003c -> B:3:0x0020). Please report as a decompilation issue!!! */
    @Override // x2.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean c(Q1.C0439k r26, long r27) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x2.C1733a.c(Q1.k, long):boolean");
    }

    public final void d(int i5) {
        long j5 = this.f16746j;
        long j6 = this.f16748l;
        j jVar = this.f16739c;
        long j7 = jVar.f5875p;
        int i6 = y.f16720a;
        long L4 = j5 + y.L(j6, 1000000L, j7, RoundingMode.FLOOR);
        int i7 = i5 * 2 * jVar.f5874o;
        this.f16738b.b(L4, 1, i7, this.f16747k - i7, null);
        this.f16748l += i5;
        this.f16747k -= i7;
    }
}

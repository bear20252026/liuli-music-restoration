package D1;

import android.os.Bundle;
import u1.C1530q;

/* renamed from: D1.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0128m extends u1.P {

    /* renamed from: D, reason: collision with root package name */
    public static final String f1630D;

    /* renamed from: E, reason: collision with root package name */
    public static final String f1631E;

    /* renamed from: F, reason: collision with root package name */
    public static final String f1632F;

    /* renamed from: G, reason: collision with root package name */
    public static final String f1633G;
    public static final String H;
    public static final String I;

    /* renamed from: A, reason: collision with root package name */
    public final int f1634A;

    /* renamed from: B, reason: collision with root package name */
    public final K1.A f1635B;

    /* renamed from: C, reason: collision with root package name */
    public final boolean f1636C;

    /* renamed from: w, reason: collision with root package name */
    public final int f1637w;

    /* renamed from: x, reason: collision with root package name */
    public final String f1638x;

    /* renamed from: y, reason: collision with root package name */
    public final int f1639y;

    /* renamed from: z, reason: collision with root package name */
    public final C1530q f1640z;

    static {
        int i5 = x1.y.f16720a;
        f1630D = Integer.toString(1001, 36);
        f1631E = Integer.toString(1002, 36);
        f1632F = Integer.toString(1003, 36);
        f1633G = Integer.toString(1004, 36);
        H = Integer.toString(1005, 36);
        I = Integer.toString(1006, 36);
    }

    public C0128m(int i5, Throwable th, int i6) {
        this(i5, th, i6, null, -1, null, 4, false);
    }

    @Override // u1.P
    public final boolean a(u1.P p4) {
        if (!super.a(p4)) {
            return false;
        }
        int i5 = x1.y.f16720a;
        C0128m c0128m = (C0128m) p4;
        return this.f1637w == c0128m.f1637w && x1.y.a(this.f1638x, c0128m.f1638x) && this.f1639y == c0128m.f1639y && x1.y.a(this.f1640z, c0128m.f1640z) && this.f1634A == c0128m.f1634A && x1.y.a(this.f1635B, c0128m.f1635B) && this.f1636C == c0128m.f1636C;
    }

    @Override // u1.P
    public final Bundle b() {
        Bundle b5 = super.b();
        b5.putInt(f1630D, this.f1637w);
        b5.putString(f1631E, this.f1638x);
        b5.putInt(f1632F, this.f1639y);
        C1530q c1530q = this.f1640z;
        if (c1530q != null) {
            b5.putBundle(f1633G, c1530q.d(false));
        }
        b5.putInt(H, this.f1634A);
        b5.putBoolean(I, this.f1636C);
        return b5;
    }

    public final C0128m c(K1.A a5) {
        String message = getMessage();
        int i5 = x1.y.f16720a;
        return new C0128m(message, getCause(), this.f15086n, this.f1637w, this.f1638x, this.f1639y, this.f1640z, this.f1634A, a5, this.f15087o, this.f1636C);
    }

    public C0128m(String str, Throwable th, int i5, int i6, String str2, int i7, C1530q c1530q, int i8, K1.A a5, long j5, boolean z4) {
        super(str, th, i5, Bundle.EMPTY, j5);
        x1.c.d(!z4 || i6 == 1);
        x1.c.d(th != null || i6 == 3);
        this.f1637w = i6;
        this.f1638x = str2;
        this.f1639y = i7;
        this.f1640z = c1530q;
        this.f1634A = i8;
        this.f1635B = a5;
        this.f1636C = z4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0128m(int r14, java.lang.Throwable r15, int r16, java.lang.String r17, int r18, u1.C1530q r19, int r20, boolean r21) {
        /*
            r13 = this;
            r4 = r14
            r8 = r20
            if (r4 == 0) goto L64
            r0 = 3
            r1 = 1
            if (r4 == r1) goto L17
            if (r4 == r0) goto L14
            java.lang.String r0 = "Unexpected runtime error"
        Ld:
            r5 = r17
            r6 = r18
            r7 = r19
            goto L6c
        L14:
            java.lang.String r0 = "Remote error"
            goto Ld
        L17:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r5 = r17
            r2.append(r5)
            java.lang.String r3 = " error, index="
            r2.append(r3)
            r6 = r18
            r2.append(r6)
            java.lang.String r3 = ", format="
            r2.append(r3)
            r7 = r19
            r2.append(r7)
            java.lang.String r3 = ", format_supported="
            r2.append(r3)
            int r3 = x1.y.f16720a
            if (r8 == 0) goto L5a
            if (r8 == r1) goto L57
            r1 = 2
            if (r8 == r1) goto L54
            if (r8 == r0) goto L51
            r0 = 4
            if (r8 != r0) goto L4b
            java.lang.String r0 = "YES"
            goto L5c
        L4b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L51:
            java.lang.String r0 = "NO_EXCEEDS_CAPABILITIES"
            goto L5c
        L54:
            java.lang.String r0 = "NO_UNSUPPORTED_DRM"
            goto L5c
        L57:
            java.lang.String r0 = "NO_UNSUPPORTED_TYPE"
            goto L5c
        L5a:
            java.lang.String r0 = "NO"
        L5c:
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            goto L6c
        L64:
            r5 = r17
            r6 = r18
            r7 = r19
            java.lang.String r0 = "Source error"
        L6c:
            r1 = 0
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L79
            java.lang.String r1 = ": null"
            java.lang.String r0 = B1.s.h(r0, r1)
        L79:
            r1 = r0
            r9 = 0
            long r10 = android.os.SystemClock.elapsedRealtime()
            r0 = r13
            r2 = r15
            r3 = r16
            r4 = r14
            r5 = r17
            r6 = r18
            r7 = r19
            r8 = r20
            r12 = r21
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: D1.C0128m.<init>(int, java.lang.Throwable, int, java.lang.String, int, u1.q, int, boolean):void");
    }
}

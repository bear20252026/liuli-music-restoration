package u1;

import android.os.Bundle;

/* loaded from: classes.dex */
public class P extends Exception {

    /* renamed from: q, reason: collision with root package name */
    public static final String f15080q;

    /* renamed from: r, reason: collision with root package name */
    public static final String f15081r;

    /* renamed from: s, reason: collision with root package name */
    public static final String f15082s;

    /* renamed from: t, reason: collision with root package name */
    public static final String f15083t;

    /* renamed from: u, reason: collision with root package name */
    public static final String f15084u;

    /* renamed from: v, reason: collision with root package name */
    public static final String f15085v;

    /* renamed from: n, reason: collision with root package name */
    public final int f15086n;

    /* renamed from: o, reason: collision with root package name */
    public final long f15087o;

    /* renamed from: p, reason: collision with root package name */
    public final Bundle f15088p;

    static {
        int i5 = x1.y.f16720a;
        f15080q = Integer.toString(0, 36);
        f15081r = Integer.toString(1, 36);
        f15082s = Integer.toString(2, 36);
        f15083t = Integer.toString(3, 36);
        f15084u = Integer.toString(4, 36);
        f15085v = Integer.toString(5, 36);
    }

    public P(String str, Throwable th, int i5, Bundle bundle, long j5) {
        super(str, th);
        this.f15086n = i5;
        this.f15088p = bundle;
        this.f15087o = j5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x003e, code lost:
    
        if (r3 == null) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(u1.P r7) {
        /*
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L60
            java.lang.Class r2 = r6.getClass()
            java.lang.Class r3 = r7.getClass()
            if (r2 == r3) goto L12
            goto L60
        L12:
            java.lang.Throwable r2 = r6.getCause()
            java.lang.Throwable r3 = r7.getCause()
            if (r2 == 0) goto L3c
            if (r3 == 0) goto L3c
            java.lang.String r4 = r2.getMessage()
            java.lang.String r5 = r3.getMessage()
            boolean r4 = x1.y.a(r4, r5)
            if (r4 != 0) goto L2d
            return r1
        L2d:
            java.lang.Class r2 = r2.getClass()
            java.lang.Class r3 = r3.getClass()
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L41
            return r1
        L3c:
            if (r2 != 0) goto L60
            if (r3 == 0) goto L41
            goto L60
        L41:
            int r2 = r6.f15086n
            int r3 = r7.f15086n
            if (r2 != r3) goto L5e
            java.lang.String r2 = r6.getMessage()
            java.lang.String r3 = r7.getMessage()
            boolean r2 = x1.y.a(r2, r3)
            if (r2 == 0) goto L5e
            long r2 = r6.f15087o
            long r4 = r7.f15087o
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 != 0) goto L5e
            goto L5f
        L5e:
            r0 = r1
        L5f:
            return r0
        L60:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: u1.P.a(u1.P):boolean");
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f15080q, this.f15086n);
        bundle.putLong(f15081r, this.f15087o);
        bundle.putString(f15082s, getMessage());
        bundle.putBundle(f15085v, this.f15088p);
        Throwable cause = getCause();
        if (cause != null) {
            bundle.putString(f15083t, cause.getClass().getName());
            bundle.putString(f15084u, cause.getMessage());
        }
        return bundle;
    }
}

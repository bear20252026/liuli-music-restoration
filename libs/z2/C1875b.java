package z2;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import c3.AbstractC0576E;
import java.util.Arrays;
import java.util.List;

/* renamed from: z2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1875b {

    /* renamed from: i, reason: collision with root package name */
    public static final String f17981i;

    /* renamed from: j, reason: collision with root package name */
    public static final String f17982j;

    /* renamed from: k, reason: collision with root package name */
    public static final String f17983k;

    /* renamed from: l, reason: collision with root package name */
    public static final String f17984l;

    /* renamed from: m, reason: collision with root package name */
    public static final String f17985m;

    /* renamed from: n, reason: collision with root package name */
    public static final String f17986n;

    /* renamed from: o, reason: collision with root package name */
    public static final String f17987o;

    /* renamed from: p, reason: collision with root package name */
    public static final String f17988p;

    /* renamed from: a, reason: collision with root package name */
    public final v1 f17989a;

    /* renamed from: b, reason: collision with root package name */
    public final int f17990b;

    /* renamed from: c, reason: collision with root package name */
    public final int f17991c;

    /* renamed from: d, reason: collision with root package name */
    public final int f17992d;

    /* renamed from: e, reason: collision with root package name */
    public final Uri f17993e;

    /* renamed from: f, reason: collision with root package name */
    public final CharSequence f17994f;

    /* renamed from: g, reason: collision with root package name */
    public final Bundle f17995g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f17996h;

    static {
        int i5 = x1.y.f16720a;
        f17981i = Integer.toString(0, 36);
        f17982j = Integer.toString(1, 36);
        f17983k = Integer.toString(2, 36);
        f17984l = Integer.toString(3, 36);
        f17985m = Integer.toString(4, 36);
        f17986n = Integer.toString(5, 36);
        f17987o = Integer.toString(6, 36);
        f17988p = Integer.toString(7, 36);
    }

    public C1875b(v1 v1Var, int i5, int i6, int i7, Uri uri, CharSequence charSequence, Bundle bundle, boolean z4) {
        this.f17989a = v1Var;
        this.f17990b = i5;
        this.f17991c = i6;
        this.f17992d = i7;
        this.f17993e = uri;
        this.f17994f = charSequence;
        this.f17995g = new Bundle(bundle);
        this.f17996h = z4;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [c3.H, c3.E] */
    public static c3.f0 a(List list, w1 w1Var, u1.T t4) {
        ?? abstractC0576E = new AbstractC0576E(4);
        for (int i5 = 0; i5 < list.size(); i5++) {
            C1875b c1875b = (C1875b) list.get(i5);
            if (c(c1875b, w1Var, t4)) {
                abstractC0576E.a(c1875b);
            } else {
                if (c1875b.f17996h) {
                    Bundle bundle = new Bundle(c1875b.f17995g);
                    c1875b = new C1875b(c1875b.f17989a, c1875b.f17990b, c1875b.f17991c, c1875b.f17992d, c1875b.f17993e, c1875b.f17994f, bundle, false);
                }
                abstractC0576E.a(c1875b);
            }
        }
        return abstractC0576E.h();
    }

    public static C1875b b(int i5, Bundle bundle) {
        int i6;
        Bundle bundle2 = bundle.getBundle(f17981i);
        v1 a5 = bundle2 == null ? null : v1.a(bundle2);
        int i7 = bundle.getInt(f17982j, -1);
        int i8 = bundle.getInt(f17983k, 0);
        CharSequence charSequence = bundle.getCharSequence(f17984l, "");
        Bundle bundle3 = bundle.getBundle(f17985m);
        boolean z4 = i5 < 3 || bundle.getBoolean(f17986n, true);
        Uri uri = (Uri) bundle.getParcelable(f17987o);
        int i9 = bundle.getInt(f17988p, 0);
        Bundle bundle4 = Bundle.EMPTY;
        if (a5 == null) {
            a5 = null;
        }
        if (i7 != -1) {
            x1.c.c("sessionCommand is already set. Only one of sessionCommand and playerCommand should be set.", a5 == null);
            i6 = i7;
        } else {
            i6 = -1;
        }
        Uri uri2 = uri != null ? uri : null;
        if (bundle3 == null) {
            bundle3 = bundle4;
        }
        Bundle bundle5 = new Bundle(bundle3);
        x1.c.h("Exactly one of sessionCommand and playerCommand should be set", (a5 == null) != (i6 == -1));
        return new C1875b(a5, i6, i9, i8, uri2, charSequence, bundle5, z4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000d, code lost:
    
        if (r2.f18282a.contains(r0) == false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean c(z2.C1875b r1, z2.w1 r2, u1.T r3) {
        /*
            z2.v1 r0 = r1.f17989a
            if (r0 == 0) goto Lf
            r2.getClass()
            c3.O r2 = r2.f18282a
            boolean r2 = r2.contains(r0)
            if (r2 != 0) goto L1a
        Lf:
            r2 = -1
            int r1 = r1.f17990b
            if (r1 == r2) goto L1c
            boolean r1 = r3.a(r1)
            if (r1 == 0) goto L1c
        L1a:
            r1 = 1
            goto L1d
        L1c:
            r1 = 0
        L1d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: z2.C1875b.c(z2.b, z2.w1, u1.T):boolean");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1875b)) {
            return false;
        }
        C1875b c1875b = (C1875b) obj;
        return m4.d.y(this.f17989a, c1875b.f17989a) && this.f17990b == c1875b.f17990b && this.f17991c == c1875b.f17991c && this.f17992d == c1875b.f17992d && m4.d.y(this.f17993e, c1875b.f17993e) && TextUtils.equals(this.f17994f, c1875b.f17994f) && this.f17996h == c1875b.f17996h;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f17989a, Integer.valueOf(this.f17990b), Integer.valueOf(this.f17991c), Integer.valueOf(this.f17992d), this.f17994f, Boolean.valueOf(this.f17996h), this.f17993e});
    }
}

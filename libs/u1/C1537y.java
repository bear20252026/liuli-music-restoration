package u1;

import android.net.Uri;
import c3.AbstractC0582K;
import c3.AbstractC0584M;
import java.util.Arrays;
import java.util.UUID;

/* renamed from: u1.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1537y {

    /* renamed from: i, reason: collision with root package name */
    public static final String f15533i;

    /* renamed from: j, reason: collision with root package name */
    public static final String f15534j;

    /* renamed from: k, reason: collision with root package name */
    public static final String f15535k;

    /* renamed from: l, reason: collision with root package name */
    public static final String f15536l;

    /* renamed from: m, reason: collision with root package name */
    public static final String f15537m;

    /* renamed from: n, reason: collision with root package name */
    public static final String f15538n;

    /* renamed from: o, reason: collision with root package name */
    public static final String f15539o;

    /* renamed from: p, reason: collision with root package name */
    public static final String f15540p;

    /* renamed from: a, reason: collision with root package name */
    public final UUID f15541a;

    /* renamed from: b, reason: collision with root package name */
    public final Uri f15542b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC0584M f15543c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f15544d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f15545e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f15546f;

    /* renamed from: g, reason: collision with root package name */
    public final AbstractC0582K f15547g;

    /* renamed from: h, reason: collision with root package name */
    public final byte[] f15548h;

    static {
        int i5 = x1.y.f16720a;
        f15533i = Integer.toString(0, 36);
        f15534j = Integer.toString(1, 36);
        f15535k = Integer.toString(2, 36);
        f15536l = Integer.toString(3, 36);
        f15537m = Integer.toString(4, 36);
        f15538n = Integer.toString(5, 36);
        f15539o = Integer.toString(6, 36);
        f15540p = Integer.toString(7, 36);
    }

    public C1537y(F1.L l5) {
        x1.c.i((l5.f2281c && ((Uri) l5.f2283e) == null) ? false : true);
        UUID uuid = (UUID) l5.f2282d;
        uuid.getClass();
        this.f15541a = uuid;
        this.f15542b = (Uri) l5.f2283e;
        this.f15543c = (AbstractC0584M) l5.f2284f;
        this.f15544d = l5.f2279a;
        this.f15546f = l5.f2281c;
        this.f15545e = l5.f2280b;
        this.f15547g = (AbstractC0582K) l5.f2285g;
        byte[] bArr = (byte[]) l5.f2286h;
        this.f15548h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1537y)) {
            return false;
        }
        C1537y c1537y = (C1537y) obj;
        return this.f15541a.equals(c1537y.f15541a) && x1.y.a(this.f15542b, c1537y.f15542b) && x1.y.a(this.f15543c, c1537y.f15543c) && this.f15544d == c1537y.f15544d && this.f15546f == c1537y.f15546f && this.f15545e == c1537y.f15545e && this.f15547g.equals(c1537y.f15547g) && Arrays.equals(this.f15548h, c1537y.f15548h);
    }

    public final int hashCode() {
        int hashCode = this.f15541a.hashCode() * 31;
        Uri uri = this.f15542b;
        return Arrays.hashCode(this.f15548h) + ((this.f15547g.hashCode() + ((((((((this.f15543c.hashCode() + ((hashCode + (uri != null ? uri.hashCode() : 0)) * 31)) * 31) + (this.f15544d ? 1 : 0)) * 31) + (this.f15546f ? 1 : 0)) * 31) + (this.f15545e ? 1 : 0)) * 31)) * 31);
    }
}

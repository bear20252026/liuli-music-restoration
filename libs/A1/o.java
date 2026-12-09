package A1;

import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f82k = 0;

    /* renamed from: a, reason: collision with root package name */
    public final Uri f83a;

    /* renamed from: b, reason: collision with root package name */
    public final long f84b;

    /* renamed from: c, reason: collision with root package name */
    public final int f85c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f86d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f87e;

    /* renamed from: f, reason: collision with root package name */
    public final long f88f;

    /* renamed from: g, reason: collision with root package name */
    public final long f89g;

    /* renamed from: h, reason: collision with root package name */
    public final String f90h;

    /* renamed from: i, reason: collision with root package name */
    public final int f91i;

    /* renamed from: j, reason: collision with root package name */
    public final Object f92j;

    static {
        u1.H.a("media3.datasource");
    }

    public o(Uri uri, long j5, int i5, byte[] bArr, Map map, long j6, long j7, String str, int i6, Object obj) {
        byte[] bArr2 = bArr;
        x1.c.d(j5 + j6 >= 0);
        x1.c.d(j6 >= 0);
        x1.c.d(j7 > 0 || j7 == -1);
        uri.getClass();
        this.f83a = uri;
        this.f84b = j5;
        this.f85c = i5;
        this.f86d = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.f87e = Collections.unmodifiableMap(new HashMap(map));
        this.f88f = j6;
        this.f89g = j7;
        this.f90h = str;
        this.f91i = i6;
        this.f92j = obj;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, A1.n] */
    public final n a() {
        ?? obj = new Object();
        obj.f72a = this.f83a;
        obj.f73b = this.f84b;
        obj.f74c = this.f85c;
        obj.f75d = this.f86d;
        obj.f76e = this.f87e;
        obj.f77f = this.f88f;
        obj.f78g = this.f89g;
        obj.f79h = this.f90h;
        obj.f80i = this.f91i;
        obj.f81j = this.f92j;
        return obj;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("DataSpec[");
        int i5 = this.f85c;
        if (i5 == 1) {
            str = "GET";
        } else if (i5 == 2) {
            str = "POST";
        } else {
            if (i5 != 3) {
                throw new IllegalStateException();
            }
            str = "HEAD";
        }
        sb.append(str);
        sb.append(" ");
        sb.append(this.f83a);
        sb.append(", ");
        sb.append(this.f88f);
        sb.append(", ");
        sb.append(this.f89g);
        sb.append(", ");
        sb.append(this.f90h);
        sb.append(", ");
        sb.append(this.f91i);
        sb.append("]");
        return sb.toString();
    }
}

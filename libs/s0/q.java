package s0;

import f0.C0699c;
import java.util.ArrayList;
import java.util.List;
import p3.C1314v;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final long f14638a;

    /* renamed from: b, reason: collision with root package name */
    public final long f14639b;

    /* renamed from: c, reason: collision with root package name */
    public final long f14640c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f14641d;

    /* renamed from: e, reason: collision with root package name */
    public final float f14642e;

    /* renamed from: f, reason: collision with root package name */
    public final long f14643f;

    /* renamed from: g, reason: collision with root package name */
    public final long f14644g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f14645h;

    /* renamed from: i, reason: collision with root package name */
    public final int f14646i;

    /* renamed from: j, reason: collision with root package name */
    public final long f14647j;

    /* renamed from: k, reason: collision with root package name */
    public final List f14648k;

    /* renamed from: l, reason: collision with root package name */
    public final long f14649l;

    /* renamed from: m, reason: collision with root package name */
    public C1468c f14650m;

    /* JADX WARN: Type inference failed for: r2v11, types: [s0.c, java.lang.Object] */
    public q(long j5, long j6, long j7, boolean z4, float f5, long j8, long j9, boolean z5, boolean z6, int i5, long j10) {
        this.f14638a = j5;
        this.f14639b = j6;
        this.f14640c = j7;
        this.f14641d = z4;
        this.f14642e = f5;
        this.f14643f = j8;
        this.f14644g = j9;
        this.f14645h = z5;
        this.f14646i = i5;
        this.f14647j = j10;
        this.f14649l = 0L;
        ?? obj = new Object();
        obj.f14603a = z6;
        obj.f14604b = z6;
        this.f14650m = obj;
    }

    public final void a() {
        C1468c c1468c = this.f14650m;
        c1468c.f14604b = true;
        c1468c.f14603a = true;
    }

    public final boolean b() {
        C1468c c1468c = this.f14650m;
        return c1468c.f14604b || c1468c.f14603a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PointerInputChange(id=");
        sb.append((Object) C1481p.b(this.f14638a));
        sb.append(", uptimeMillis=");
        sb.append(this.f14639b);
        sb.append(", position=");
        sb.append((Object) C0699c.j(this.f14640c));
        sb.append(", pressed=");
        sb.append(this.f14641d);
        sb.append(", pressure=");
        sb.append(this.f14642e);
        sb.append(", previousUptimeMillis=");
        sb.append(this.f14643f);
        sb.append(", previousPosition=");
        sb.append((Object) C0699c.j(this.f14644g));
        sb.append(", previousPressed=");
        sb.append(this.f14645h);
        sb.append(", isConsumed=");
        sb.append(b());
        sb.append(", type=");
        int i5 = this.f14646i;
        sb.append((Object) (i5 != 1 ? i5 != 2 ? i5 != 3 ? i5 != 4 ? "Unknown" : "Eraser" : "Stylus" : "Mouse" : "Touch"));
        sb.append(", historical=");
        Object obj = this.f14648k;
        if (obj == null) {
            obj = C1314v.f13647n;
        }
        sb.append(obj);
        sb.append(",scrollDelta=");
        sb.append((Object) C0699c.j(this.f14647j));
        sb.append(')');
        return sb.toString();
    }

    public q(long j5, long j6, long j7, boolean z4, float f5, long j8, long j9, boolean z5, int i5, ArrayList arrayList, long j10, long j11) {
        this(j5, j6, j7, z4, f5, j8, j9, z5, false, i5, j10);
        this.f14648k = arrayList;
        this.f14649l = j11;
    }
}

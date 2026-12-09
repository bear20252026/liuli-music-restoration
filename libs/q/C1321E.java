package q;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;

/* renamed from: q.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1321E {

    /* renamed from: a, reason: collision with root package name */
    public final Context f13670a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13671b;

    /* renamed from: c, reason: collision with root package name */
    public long f13672c = 0;

    /* renamed from: d, reason: collision with root package name */
    public EdgeEffect f13673d;

    /* renamed from: e, reason: collision with root package name */
    public EdgeEffect f13674e;

    /* renamed from: f, reason: collision with root package name */
    public EdgeEffect f13675f;

    /* renamed from: g, reason: collision with root package name */
    public EdgeEffect f13676g;

    /* renamed from: h, reason: collision with root package name */
    public EdgeEffect f13677h;

    /* renamed from: i, reason: collision with root package name */
    public EdgeEffect f13678i;

    /* renamed from: j, reason: collision with root package name */
    public EdgeEffect f13679j;

    /* renamed from: k, reason: collision with root package name */
    public EdgeEffect f13680k;

    public C1321E(Context context, int i5) {
        this.f13670a = context;
        this.f13671b = i5;
    }

    public static boolean f(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !edgeEffect.isFinished();
    }

    public static boolean g(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !((Build.VERSION.SDK_INT >= 31 ? C1345n.f13842a.b(edgeEffect) : 0.0f) == 0.0f);
    }

    public final EdgeEffect a() {
        int i5 = Build.VERSION.SDK_INT;
        Context context = this.f13670a;
        EdgeEffect a5 = i5 >= 31 ? C1345n.f13842a.a(context, null) : new O(context);
        a5.setColor(this.f13671b);
        if (!T0.j.a(this.f13672c, 0L)) {
            long j5 = this.f13672c;
            a5.setSize((int) (j5 >> 32), (int) (j5 & 4294967295L));
        }
        return a5;
    }

    public final EdgeEffect b() {
        EdgeEffect edgeEffect = this.f13674e;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect a5 = a();
        this.f13674e = a5;
        return a5;
    }

    public final EdgeEffect c() {
        EdgeEffect edgeEffect = this.f13675f;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect a5 = a();
        this.f13675f = a5;
        return a5;
    }

    public final EdgeEffect d() {
        EdgeEffect edgeEffect = this.f13676g;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect a5 = a();
        this.f13676g = a5;
        return a5;
    }

    public final EdgeEffect e() {
        EdgeEffect edgeEffect = this.f13673d;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect a5 = a();
        this.f13673d = a5;
        return a5;
    }
}

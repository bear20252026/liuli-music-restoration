package A2;

import android.os.Bundle;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class p0 {

    /* renamed from: b, reason: collision with root package name */
    public int f273b;

    /* renamed from: c, reason: collision with root package name */
    public long f274c;

    /* renamed from: d, reason: collision with root package name */
    public long f275d;

    /* renamed from: e, reason: collision with root package name */
    public float f276e;

    /* renamed from: f, reason: collision with root package name */
    public long f277f;

    /* renamed from: g, reason: collision with root package name */
    public int f278g;

    /* renamed from: h, reason: collision with root package name */
    public CharSequence f279h;

    /* renamed from: i, reason: collision with root package name */
    public long f280i;

    /* renamed from: k, reason: collision with root package name */
    public Bundle f282k;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f272a = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    public long f281j = -1;

    public final void a(q0 q0Var) {
        this.f272a.add(q0Var);
    }

    public final r0 b() {
        return new r0(this.f273b, this.f274c, this.f275d, this.f276e, this.f277f, this.f278g, this.f279h, this.f280i, this.f272a, this.f281j, this.f282k);
    }

    public final void c(long j5) {
        this.f277f = j5;
    }

    public final void d(long j5) {
        this.f281j = j5;
    }

    public final void e(long j5) {
        this.f275d = j5;
    }

    public final void f(int i5, String str) {
        this.f278g = i5;
        this.f279h = str;
    }

    public final void g(Bundle bundle) {
        this.f282k = bundle;
    }

    public final void h(int i5, long j5, float f5, long j6) {
        this.f273b = i5;
        this.f274c = j5;
        this.f280i = j6;
        this.f276e = f5;
    }
}

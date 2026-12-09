package Y2;

import L2.s;
import V2.j;
import V2.p;

/* loaded from: classes.dex */
public final class b implements f {

    /* renamed from: a, reason: collision with root package name */
    public final s f7853a;

    /* renamed from: b, reason: collision with root package name */
    public final j f7854b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7855c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f7856d;

    public b(s sVar, j jVar, int i5, boolean z4) {
        this.f7853a = sVar;
        this.f7854b = jVar;
        this.f7855c = i5;
        this.f7856d = z4;
        if (i5 <= 0) {
            throw new IllegalArgumentException("durationMillis must be > 0.".toString());
        }
    }

    @Override // Y2.f
    public final void a() {
        this.f7853a.getClass();
        j jVar = this.f7854b;
        boolean z4 = jVar instanceof p;
        new O2.a(jVar.a(), jVar.b().f7432C, this.f7855c, (z4 && ((p) jVar).f7492g) ? false : true, this.f7856d);
        if (!z4 && !(jVar instanceof V2.e)) {
            throw new RuntimeException();
        }
    }
}

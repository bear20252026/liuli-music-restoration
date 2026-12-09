package K1;

import c3.AbstractC0582K;
import java.util.List;

/* renamed from: K1.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0304j implements Y {

    /* renamed from: n, reason: collision with root package name */
    public final Y f4568n;

    /* renamed from: o, reason: collision with root package name */
    public final AbstractC0582K f4569o;

    public C0304j(Y y2, List list) {
        this.f4568n = y2;
        this.f4569o = AbstractC0582K.k(list);
    }

    public final AbstractC0582K a() {
        return this.f4569o;
    }

    @Override // K1.Y
    public final boolean c() {
        return this.f4568n.c();
    }

    @Override // K1.Y
    public final long f() {
        return this.f4568n.f();
    }

    @Override // K1.Y
    public final boolean h(D1.X x4) {
        return this.f4568n.h(x4);
    }

    @Override // K1.Y
    public final long l() {
        return this.f4568n.l();
    }

    @Override // K1.Y
    public final void p(long j5) {
        this.f4568n.p(j5);
    }
}

package r;

import W0.x;
import e1.AbstractC0672c;

/* renamed from: r.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1374h implements x {

    /* renamed from: a, reason: collision with root package name */
    public final long f14023a;

    public C1374h(long j5) {
        this.f14023a = j5;
    }

    @Override // W0.x
    public final long a(T0.i iVar, long j5, T0.k kVar, long j6) {
        int i5 = iVar.f7200a;
        long j7 = this.f14023a;
        return m4.l.a(AbstractC0672c.l(i5 + ((int) (j7 >> 32)), (int) (j6 >> 32), (int) (j5 >> 32), kVar == T0.k.f7205n), AbstractC0672c.l(iVar.f7201b + ((int) (j7 & 4294967295L)), (int) (j6 & 4294967295L), (int) (j5 & 4294967295L), true));
    }
}

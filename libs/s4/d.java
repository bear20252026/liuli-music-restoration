package s4;

import C3.l;
import java.io.IOException;
import r4.C1392h;
import r4.H;
import r4.p;

/* loaded from: classes.dex */
public final class d extends p {

    /* renamed from: o, reason: collision with root package name */
    public final long f14707o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f14708p;

    /* renamed from: q, reason: collision with root package name */
    public long f14709q;

    public d(H h5, long j5, boolean z4) {
        super(h5);
        this.f14707o = j5;
        this.f14708p = z4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [r4.h, java.lang.Object] */
    @Override // r4.p, r4.H
    public final long G(C1392h c1392h, long j5) {
        l.f(c1392h, "sink");
        long j6 = this.f14709q;
        long j7 = this.f14707o;
        if (j6 > j7) {
            j5 = 0;
        } else if (this.f14708p) {
            long j8 = j7 - j6;
            if (j8 == 0) {
                return -1L;
            }
            j5 = Math.min(j5, j8);
        }
        long G4 = super.G(c1392h, j5);
        if (G4 != -1) {
            this.f14709q += G4;
        }
        long j9 = this.f14709q;
        if ((j9 >= j7 || G4 != -1) && j9 <= j7) {
            return G4;
        }
        if (G4 > 0 && j9 > j7) {
            long j10 = c1392h.f14154o - (j9 - j7);
            ?? obj = new Object();
            obj.I(c1392h);
            c1392h.e(obj, j10);
            obj.b();
        }
        throw new IOException("expected " + j7 + " bytes but got " + this.f14709q);
    }
}

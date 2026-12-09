package z2;

import c3.AbstractC0582K;
import java.util.List;
import u1.C1518e;

/* loaded from: classes.dex */
public final /* synthetic */ class U0 implements h1, x1.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f17908n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f17909o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f17910p;

    public /* synthetic */ U0(int i5, Object obj, boolean z4) {
        this.f17908n = i5;
        this.f17910p = obj;
        this.f17909o = z4;
    }

    @Override // x1.e
    public void b(Object obj) {
        ((r1) obj).B((C1518e) this.f17910p, this.f17909o);
    }

    @Override // z2.h1
    public Object f(B0 b02, C1912s0 c1912s0, int i5) {
        switch (this.f17908n) {
            case 0:
                c3.f0 p4 = AbstractC0582K.p((u1.G) this.f17910p);
                boolean z4 = this.f17909o;
                return b02.q(c1912s0, p4, z4 ? -1 : b02.f17759s.Y(), z4 ? -9223372036854775807L : b02.f17759s.I0());
            default:
                boolean z5 = this.f17909o;
                return b02.q(c1912s0, (c3.f0) ((List) this.f17910p), z5 ? -1 : b02.f17759s.Y(), z5 ? -9223372036854775807L : b02.f17759s.I0());
        }
    }
}

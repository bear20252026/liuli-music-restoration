package k2;

import android.util.SparseArray;
import p.C1236E;
import p.E0;
import p.InterfaceC1274z;
import u1.C1530q;
import x1.y;

/* renamed from: k2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0882e implements InterfaceC0881d, E0 {

    /* renamed from: n, reason: collision with root package name */
    public final int f10553n;

    /* renamed from: o, reason: collision with root package name */
    public final int f10554o;

    /* renamed from: p, reason: collision with root package name */
    public final Object f10555p;

    public C0882e() {
        this.f10555p = new C0882e[256];
        this.f10553n = 0;
        this.f10554o = 0;
    }

    @Override // k2.InterfaceC0881d
    public int a() {
        return this.f10553n;
    }

    @Override // k2.InterfaceC0881d
    public int d() {
        return this.f10554o;
    }

    @Override // p.D0
    public p.r f(long j5, p.r rVar, p.r rVar2, p.r rVar3) {
        return ((D2.a) this.f10555p).f(j5, rVar, rVar2, rVar3);
    }

    @Override // p.D0
    public p.r g(long j5, p.r rVar, p.r rVar2, p.r rVar3) {
        return ((D2.a) this.f10555p).g(j5, rVar, rVar2, rVar3);
    }

    @Override // k2.InterfaceC0881d
    public int h() {
        int i5 = this.f10553n;
        return i5 == -1 ? ((x1.r) this.f10555p).y() : i5;
    }

    @Override // p.E0
    public int j() {
        return this.f10554o;
    }

    @Override // p.E0
    public int l() {
        return this.f10553n;
    }

    public C0882e(int i5, int i6) {
        this.f10555p = null;
        this.f10553n = i5;
        int i7 = i6 & 7;
        this.f10554o = i7 == 0 ? 8 : i7;
    }

    public C0882e(int i5, int i6, InterfaceC1274z interfaceC1274z) {
        this.f10553n = i5;
        this.f10554o = i6;
        this.f10555p = new D2.a(new C1236E(i5, i6, interfaceC1274z));
    }

    public C0882e(int i5, int i6, SparseArray sparseArray) {
        this.f10553n = i5;
        this.f10554o = i6;
        this.f10555p = sparseArray;
    }

    public C0882e(C0879b c0879b, C1530q c1530q) {
        x1.r rVar = c0879b.f10543p;
        this.f10555p = rVar;
        rVar.G(12);
        int y2 = rVar.y();
        if ("audio/raw".equals(c1530q.f15478n)) {
            int v4 = y.v(c1530q.f15458D, c1530q.f15456B);
            if (y2 == 0 || y2 % v4 != 0) {
                x1.c.x("AtomParsers", "Audio sample size mismatch. stsd sample size: " + v4 + ", stsz sample size: " + y2);
                y2 = v4;
            }
        }
        this.f10553n = y2 == 0 ? -1 : y2;
        this.f10554o = rVar.y();
    }
}

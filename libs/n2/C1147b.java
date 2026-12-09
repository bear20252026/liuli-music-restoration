package n2;

import G.C0188q;
import c3.AbstractC0582K;
import c3.C0613q;
import c3.c0;
import java.util.List;
import x1.y;

/* renamed from: n2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1147b implements InterfaceC1149d {

    /* renamed from: p, reason: collision with root package name */
    public static final C0613q f12722p;

    /* renamed from: n, reason: collision with root package name */
    public final AbstractC0582K f12723n;

    /* renamed from: o, reason: collision with root package name */
    public final long[] f12724o;

    static {
        c0 c0Var = c0.f8845n;
        C0188q c0188q = new C0188q(28);
        c0Var.getClass();
        f12722p = new C0613q(c0188q, c0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1147b(c3.f0 r20) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n2.C1147b.<init>(c3.f0):void");
    }

    @Override // n2.InterfaceC1149d
    public final int h(long j5) {
        int b5 = y.b(this.f12724o, j5, false);
        if (b5 < this.f12723n.size()) {
            return b5;
        }
        return -1;
    }

    @Override // n2.InterfaceC1149d
    public final long m(int i5) {
        x1.c.d(i5 < this.f12723n.size());
        return this.f12724o[i5];
    }

    @Override // n2.InterfaceC1149d
    public final List t(long j5) {
        int e5 = y.e(this.f12724o, j5, false);
        return e5 == -1 ? AbstractC0582K.n() : (AbstractC0582K) this.f12723n.get(e5);
    }

    @Override // n2.InterfaceC1149d
    public final int w() {
        return this.f12723n.size();
    }
}

package c0;

import A2.C0032v;
import Z.n;
import y0.InterfaceC1759l;
import y0.o0;

/* renamed from: c0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0560d extends n implements o0, InterfaceC1759l {

    /* renamed from: A, reason: collision with root package name */
    public C0560d f8764A;

    /* renamed from: B, reason: collision with root package name */
    public C0560d f8765B;

    @Override // Z.n
    public final void I0() {
        this.f8765B = null;
        this.f8764A = null;
    }

    public final boolean P0(C0032v c0032v) {
        C0560d c0560d = this.f8764A;
        if (c0560d != null) {
            return c0560d.P0(c0032v);
        }
        C0560d c0560d2 = this.f8765B;
        if (c0560d2 != null) {
            return c0560d2.P0(c0032v);
        }
        return false;
    }

    public final void Q0(C0032v c0032v) {
        C0560d c0560d = this.f8765B;
        if (c0560d != null) {
            c0560d.Q0(c0032v);
            return;
        }
        C0560d c0560d2 = this.f8764A;
        if (c0560d2 != null) {
            c0560d2.Q0(c0032v);
        }
    }

    public final void R0(C0032v c0032v) {
        C0560d c0560d = this.f8765B;
        if (c0560d != null) {
            c0560d.R0(c0032v);
        }
        C0560d c0560d2 = this.f8764A;
        if (c0560d2 != null) {
            c0560d2.R0(c0032v);
        }
        this.f8764A = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    /* JADX WARN: Type inference failed for: r1v2, types: [C3.w, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void S0(A2.C0032v r5) {
        /*
            r4 = this;
            c0.d r0 = r4.f8764A
            if (r0 == 0) goto L1d
            java.lang.Object r1 = r5.f311n
            android.view.DragEvent r1 = (android.view.DragEvent) r1
            float r2 = r1.getX()
            float r1 = r1.getY()
            long r1 = e3.d.r(r2, r1)
            boolean r1 = android.support.v4.media.session.b.e(r0, r1)
            r2 = 1
            if (r1 != r2) goto L1d
            r1 = r0
            goto L39
        L1d:
            Z.n r1 = r4.f7933n
            boolean r1 = r1.f7945z
            if (r1 != 0) goto L25
            r1 = 0
            goto L37
        L25:
            C3.w r1 = new C3.w
            r1.<init>()
            C.h r2 = new C.h
            r3 = 7
            r2.<init>(r1, r4, r5, r3)
            y0.AbstractC1753f.x(r4, r2)
            java.lang.Object r1 = r1.f1301n
            y0.o0 r1 = (y0.o0) r1
        L37:
            c0.d r1 = (c0.C0560d) r1
        L39:
            if (r1 == 0) goto L4b
            if (r0 != 0) goto L4b
            r1.Q0(r5)
            r1.S0(r5)
            c0.d r0 = r4.f8765B
            if (r0 == 0) goto L7e
            r0.R0(r5)
            goto L7e
        L4b:
            if (r1 != 0) goto L5d
            if (r0 == 0) goto L5d
            c0.d r2 = r4.f8765B
            if (r2 == 0) goto L59
            r2.Q0(r5)
            r2.S0(r5)
        L59:
            r0.R0(r5)
            goto L7e
        L5d:
            boolean r2 = C3.l.a(r1, r0)
            if (r2 != 0) goto L71
            if (r1 == 0) goto L6b
            r1.Q0(r5)
            r1.S0(r5)
        L6b:
            if (r0 == 0) goto L7e
            r0.R0(r5)
            goto L7e
        L71:
            if (r1 == 0) goto L77
            r1.S0(r5)
            goto L7e
        L77:
            c0.d r0 = r4.f8765B
            if (r0 == 0) goto L7e
            r0.S0(r5)
        L7e:
            r4.f8764A = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c0.C0560d.S0(A2.v):void");
    }

    public final void T0(C0032v c0032v) {
        C0560d c0560d = this.f8765B;
        if (c0560d != null) {
            c0560d.T0(c0032v);
            return;
        }
        C0560d c0560d2 = this.f8764A;
        if (c0560d2 != null) {
            c0560d2.T0(c0032v);
        }
    }

    @Override // y0.o0
    public final Object v() {
        return C0558b.f8761a;
    }
}

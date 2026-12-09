package O;

import G.C0185n;
import N.C0346d;
import N.C0379u;
import N.G0;
import N.InterfaceC0348e;
import java.util.Arrays;
import p3.AbstractC1304l;

/* loaded from: classes.dex */
public final class H extends android.support.v4.media.session.b {

    /* renamed from: p, reason: collision with root package name */
    public int f6134p;

    /* renamed from: r, reason: collision with root package name */
    public int f6136r;

    /* renamed from: t, reason: collision with root package name */
    public int f6138t;

    /* renamed from: u, reason: collision with root package name */
    public int f6139u;

    /* renamed from: v, reason: collision with root package name */
    public int f6140v;

    /* renamed from: o, reason: collision with root package name */
    public G[] f6133o = new G[16];

    /* renamed from: q, reason: collision with root package name */
    public int[] f6135q = new int[16];

    /* renamed from: s, reason: collision with root package name */
    public Object[] f6137s = new Object[16];

    public static final int H(H h5, int i5) {
        h5.getClass();
        if (i5 == 0) {
            return 0;
        }
        return (-1) >>> (32 - i5);
    }

    public final void I() {
        this.f6134p = 0;
        this.f6136r = 0;
        AbstractC1304l.O(0, this.f6138t, null, this.f6137s);
        this.f6138t = 0;
    }

    public final void J(InterfaceC0348e interfaceC0348e, G0 g02, C0379u c0379u) {
        H h5;
        int i5;
        if (L()) {
            C0185n c0185n = new C0185n(this);
            do {
                h5 = (H) c0185n.f2640e;
                G g5 = h5.f6133o[c0185n.f2637b];
                C3.l.c(g5);
                g5.a(c0185n, interfaceC0348e, g02, c0379u);
                int i6 = c0185n.f2637b;
                if (i6 >= h5.f6134p) {
                    break;
                }
                G g6 = h5.f6133o[i6];
                C3.l.c(g6);
                c0185n.f2638c += g6.f6131a;
                c0185n.f2639d += g6.f6132b;
                i5 = c0185n.f2637b + 1;
                c0185n.f2637b = i5;
            } while (i5 < h5.f6134p);
        }
        I();
    }

    public final boolean K() {
        return this.f6134p == 0;
    }

    public final boolean L() {
        return this.f6134p != 0;
    }

    public final G M() {
        G g5 = this.f6133o[this.f6134p - 1];
        C3.l.c(g5);
        return g5;
    }

    public final void N(G g5) {
        int i5 = g5.f6131a;
        int i6 = g5.f6132b;
        if (i5 == 0 && i6 == 0) {
            O(g5);
            return;
        }
        C0346d.a0("Cannot push " + g5 + " without arguments because it expects " + i5 + " ints and " + i6 + " objects.");
        throw null;
    }

    public final void O(G g5) {
        this.f6139u = 0;
        this.f6140v = 0;
        int i5 = this.f6134p;
        G[] gArr = this.f6133o;
        if (i5 == gArr.length) {
            Object[] copyOf = Arrays.copyOf(gArr, i5 + (i5 > 1024 ? 1024 : i5));
            C3.l.e(copyOf, "copyOf(this, newSize)");
            this.f6133o = (G[]) copyOf;
        }
        int i6 = this.f6136r + g5.f6131a;
        int[] iArr = this.f6135q;
        int length = iArr.length;
        if (i6 > length) {
            int i7 = length + (length > 1024 ? 1024 : length);
            if (i7 >= i6) {
                i6 = i7;
            }
            int[] copyOf2 = Arrays.copyOf(iArr, i6);
            C3.l.e(copyOf2, "copyOf(this, newSize)");
            this.f6135q = copyOf2;
        }
        int i8 = this.f6138t;
        int i9 = g5.f6132b;
        int i10 = i8 + i9;
        Object[] objArr = this.f6137s;
        int length2 = objArr.length;
        if (i10 > length2) {
            int i11 = length2 + (length2 <= 1024 ? length2 : 1024);
            if (i11 >= i10) {
                i10 = i11;
            }
            Object[] copyOf3 = Arrays.copyOf(objArr, i10);
            C3.l.e(copyOf3, "copyOf(this, newSize)");
            this.f6137s = copyOf3;
        }
        G[] gArr2 = this.f6133o;
        int i12 = this.f6134p;
        this.f6134p = i12 + 1;
        gArr2[i12] = g5;
        this.f6136r += g5.f6131a;
        this.f6138t += i9;
    }
}

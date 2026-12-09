package O;

import G.C0185n;
import N.C0379u;
import N.G0;
import N.InterfaceC0348e;

/* loaded from: classes.dex */
public abstract class G {

    /* renamed from: a, reason: collision with root package name */
    public final int f6131a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6132b;

    public G(int i5, int i6) {
        this.f6131a = i5;
        this.f6132b = i6;
    }

    public abstract void a(C0185n c0185n, InterfaceC0348e interfaceC0348e, G0 g02, C0379u c0379u);

    public String b(int i5) {
        return "IntParameter(" + i5 + ')';
    }

    public String c(int i5) {
        return "ObjectParameter(" + i5 + ')';
    }

    public final String toString() {
        String b5 = C3.x.a(getClass()).b();
        return b5 == null ? "" : b5;
    }

    public /* synthetic */ G(int i5, int i6, int i7) {
        this((i7 & 1) != 0 ? 0 : i5, (i7 & 2) != 0 ? 0 : i6);
    }
}

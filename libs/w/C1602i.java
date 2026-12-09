package w;

import G.C0182k;
import o.C1191e;

/* renamed from: w.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1602i extends e4.l {

    /* renamed from: a, reason: collision with root package name */
    public final C0182k f15864a = new C0182k();

    public C1602i(B3.c cVar) {
        cVar.invoke(this);
    }

    public static void T(C1602i c1602i, String str, V.a aVar, int i5) {
        if ((i5 & 1) != 0) {
            str = null;
        }
        c1602i.getClass();
        c1602i.f15864a.a(1, new C1601h(str != null ? new C1191e(1, str) : null, new C1191e(2, null), new V.a(-1010194746, new P0.c(2, aVar), true)));
    }

    @Override // e4.l
    public final C0182k C() {
        return this.f15864a;
    }

    public final void U(int i5, B3.c cVar, B3.c cVar2, V.a aVar) {
        this.f15864a.a(i5, new C1601h(cVar, cVar2, aVar));
    }
}

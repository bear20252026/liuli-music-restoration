package C;

import java.util.List;
import w0.InterfaceC1616J;
import w0.InterfaceC1647q;

/* renamed from: C.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0101u implements InterfaceC1616J {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0081j0 f1028a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B3.c f1029b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ N0.y f1030c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ N0.s f1031d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ T0.b f1032e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f1033f;

    public C0101u(C0081j0 c0081j0, B3.c cVar, N0.y yVar, N0.s sVar, T0.b bVar, int i5) {
        this.f1028a = c0081j0;
        this.f1029b = cVar;
        this.f1030c = yVar;
        this.f1031d = sVar;
        this.f1032e = bVar;
        this.f1033f = i5;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0275  */
    @Override // w0.InterfaceC1616J
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final w0.InterfaceC1617K b(w0.InterfaceC1618L r33, java.util.List r34, long r35) {
        /*
            Method dump skipped, instructions count: 652
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C.C0101u.b(w0.L, java.util.List, long):w0.K");
    }

    @Override // w0.InterfaceC1616J
    public final int d(InterfaceC1647q interfaceC1647q, List list, int i5) {
        C0081j0 c0081j0 = this.f1028a;
        c0081j0.f915a.a(interfaceC1647q.getLayoutDirection());
        H0.p pVar = c0081j0.f915a.f1026j;
        if (pVar != null) {
            return AbstractC0073f0.k(pVar.c());
        }
        throw new IllegalStateException("layoutIntrinsics must be called first");
    }
}

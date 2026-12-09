package C2;

import B2.C0049m;
import C.C0;
import N3.InterfaceC0417w;
import androidx.lifecycle.EnumC0519n;
import androidx.lifecycle.InterfaceC0524t;
import java.util.List;
import y.C1739d;

/* loaded from: classes.dex */
public final class p extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f1229o = 0;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f1230p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f1231q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f1232r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(C0049m c0049m, X.s sVar, boolean z4) {
        super(1);
        this.f1231q = c0049m;
        this.f1230p = z4;
        this.f1232r = sVar;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        int i5 = 1;
        Object obj2 = this.f1231q;
        Object obj3 = this.f1232r;
        final boolean z4 = this.f1230p;
        switch (this.f1229o) {
            case 0:
                final X.s sVar = (X.s) ((List) obj3);
                final C0049m c0049m = (C0049m) obj2;
                androidx.lifecycle.r rVar = new androidx.lifecycle.r() { // from class: C2.o
                    @Override // androidx.lifecycle.r
                    public final void f(InterfaceC0524t interfaceC0524t, EnumC0519n enumC0519n) {
                        boolean z5 = z4;
                        List list = sVar;
                        C0049m c0049m2 = c0049m;
                        if (z5 && !list.contains(c0049m2)) {
                            list.add(c0049m2);
                        }
                        if (enumC0519n == EnumC0519n.ON_START && !list.contains(c0049m2)) {
                            list.add(c0049m2);
                        }
                        if (enumC0519n == EnumC0519n.ON_STOP) {
                            list.remove(c0049m2);
                        }
                    }
                };
                c0049m.f603u.a(rVar);
                return new C0(c0049m, i5, rVar);
            default:
                F0.i iVar = (F0.i) obj;
                InterfaceC0417w interfaceC0417w = (InterfaceC0417w) obj3;
                y.D d5 = (y.D) obj2;
                if (z4) {
                    C1739d c1739d = (C1739d) d5;
                    S3.c cVar = (S3.c) interfaceC0417w;
                    y.r rVar2 = new y.r(c1739d, cVar, 0);
                    I3.d[] dVarArr = F0.s.f2218a;
                    iVar.e(F0.h.f2149w, new F0.a(null, rVar2));
                    iVar.e(F0.h.f2151y, new F0.a(null, new y.r(c1739d, cVar, i5)));
                } else {
                    C1739d c1739d2 = (C1739d) d5;
                    S3.c cVar2 = (S3.c) interfaceC0417w;
                    y.r rVar3 = new y.r(c1739d2, cVar2, 2);
                    I3.d[] dVarArr2 = F0.s.f2218a;
                    iVar.e(F0.h.f2150x, new F0.a(null, rVar3));
                    iVar.e(F0.h.f2152z, new F0.a(null, new y.r(c1739d2, cVar2, 3)));
                }
                return o3.z.f13166a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(boolean z4, C1739d c1739d, S3.c cVar) {
        super(1);
        this.f1230p = z4;
        this.f1231q = c1739d;
        this.f1232r = cVar;
    }
}

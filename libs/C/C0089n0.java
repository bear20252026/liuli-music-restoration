package C;

import f0.C0699c;
import s0.AbstractC1480o;

/* renamed from: C.n0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0089n0 extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f966o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0100t0 f967p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0089n0(InterfaceC0100t0 interfaceC0100t0, int i5) {
        super(1);
        this.f966o = i5;
        this.f967p = interfaceC0100t0;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f966o) {
            case 0:
                this.f967p.c(((C0699c) obj).f9515a);
                return o3.z.f13166a;
            default:
                s0.q qVar = (s0.q) obj;
                this.f967p.e(AbstractC1480o.h(qVar, false));
                qVar.a();
                return o3.z.f13166a;
        }
    }
}

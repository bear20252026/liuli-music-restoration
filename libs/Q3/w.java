package Q3;

import a.AbstractC0474a;
import j3.C0858e;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public final class w implements InterfaceC0444e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0444e f6886n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0444e f6887o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.f f6888p;

    public w(Q q5, B b5, C0858e c0858e) {
        this.f6886n = q5;
        this.f6887o = b5;
        this.f6888p = c0858e;
    }

    @Override // Q3.InterfaceC0444e
    public final Object a(InterfaceC0445f interfaceC0445f, InterfaceC1488d interfaceC1488d) {
        R3.s sVar = new R3.s(new InterfaceC0444e[]{this.f6886n, this.f6887o}, new C0454o(this.f6888p, null, 1), interfaceC0445f, null);
        S3.q qVar = new S3.q(interfaceC1488d, interfaceC1488d.getContext());
        Object I = AbstractC0474a.I(qVar, qVar, sVar);
        t3.a aVar = t3.a.f14864n;
        o3.z zVar = o3.z.f13166a;
        if (I != aVar) {
            I = zVar;
        }
        return I == aVar ? I : zVar;
    }
}

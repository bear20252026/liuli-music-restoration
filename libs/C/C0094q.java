package C;

import N.C0346d;
import N.InterfaceC0341a0;
import N3.InterfaceC0417w;
import Q3.C0446g;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: C.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0094q extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f979n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0081j0 f980o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ N.U0 f981p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ N0.z f982q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ G.P f983r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ N0.m f984s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0094q(C0081j0 c0081j0, InterfaceC0341a0 interfaceC0341a0, N0.z zVar, G.P p4, N0.m mVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f980o = c0081j0;
        this.f981p = interfaceC0341a0;
        this.f982q = zVar;
        this.f983r = p4;
        this.f984s = mVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        N0.z zVar = this.f982q;
        return new C0094q(this.f980o, (InterfaceC0341a0) this.f981p, zVar, this.f983r, this.f984s, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0094q) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f979n;
        C0081j0 c0081j0 = this.f980o;
        try {
            if (i5 == 0) {
                e3.d.a0(obj);
                C0446g Z4 = C0346d.Z(new C0090o((InterfaceC0341a0) this.f981p, 0));
                C0092p c0092p = new C0092p(c0081j0, this.f982q, this.f983r, this.f984s, 0);
                this.f979n = 1;
                if (Z4.a(c0092p, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                e3.d.a0(obj);
            }
            AbstractC0073f0.g(c0081j0);
            return o3.z.f13166a;
        } catch (Throwable th) {
            AbstractC0073f0.g(c0081j0);
            throw th;
        }
    }
}

package K;

import N.C0349e0;
import f0.C0699c;
import r0.InterfaceC1378a;
import s.EnumC1418c0;
import s3.InterfaceC1488d;

/* renamed from: K.c1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0231c1 implements InterfaceC1378a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0240f1 f3878n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ B3.c f3879o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ EnumC1418c0 f3880p;

    public C0231c1(C0240f1 c0240f1, B3.c cVar) {
        EnumC1418c0 enumC1418c0 = EnumC1418c0.f14418n;
        this.f3878n = c0240f1;
        this.f3879o = cVar;
        this.f3880p = enumC1418c0;
    }

    @Override // r0.InterfaceC1378a
    public final long N(int i5, long j5, long j6) {
        if (i5 != 1) {
            return 0L;
        }
        L.t tVar = this.f3878n.f3936c;
        EnumC1418c0 enumC1418c0 = EnumC1418c0.f14419o;
        EnumC1418c0 enumC1418c02 = this.f3880p;
        float f5 = tVar.f(enumC1418c02 == enumC1418c0 ? C0699c.d(j6) : C0699c.e(j6));
        C0349e0 c0349e0 = tVar.f4834j;
        float j7 = Float.isNaN(c0349e0.j()) ? 0.0f : c0349e0.j();
        c0349e0.k(f5);
        float f6 = f5 - j7;
        return e3.d.r(enumC1418c02 == enumC1418c0 ? f6 : 0.0f, enumC1418c02 == EnumC1418c0.f14418n ? f6 : 0.0f);
    }

    @Override // r0.InterfaceC1378a
    public final Object g0(long j5, InterfaceC1488d interfaceC1488d) {
        float b5 = this.f3880p == EnumC1418c0.f14419o ? T0.o.b(j5) : T0.o.c(j5);
        C0240f1 c0240f1 = this.f3878n;
        float g5 = c0240f1.f3936c.g();
        float c5 = c0240f1.f3936c.d().c();
        if (b5 >= 0.0f || g5 <= c5) {
            j5 = 0;
        } else {
            this.f3879o.invoke(new Float(b5));
        }
        return new T0.o(j5);
    }

    @Override // r0.InterfaceC1378a
    public final Object k(long j5, long j6, InterfaceC1488d interfaceC1488d) {
        this.f3879o.invoke(new Float(this.f3880p == EnumC1418c0.f14419o ? T0.o.b(j6) : T0.o.c(j6)));
        return new T0.o(j6);
    }

    @Override // r0.InterfaceC1378a
    public final long q(long j5, int i5) {
        EnumC1418c0 enumC1418c0 = EnumC1418c0.f14419o;
        EnumC1418c0 enumC1418c02 = this.f3880p;
        float d5 = enumC1418c02 == enumC1418c0 ? C0699c.d(j5) : C0699c.e(j5);
        if (d5 >= 0.0f || i5 != 1) {
            return 0L;
        }
        L.t tVar = this.f3878n.f3936c;
        float f5 = tVar.f(d5);
        C0349e0 c0349e0 = tVar.f4834j;
        float j6 = Float.isNaN(c0349e0.j()) ? 0.0f : c0349e0.j();
        c0349e0.k(f5);
        float f6 = f5 - j6;
        return e3.d.r(enumC1418c02 == enumC1418c0 ? f6 : 0.0f, enumC1418c02 == EnumC1418c0.f14418n ? f6 : 0.0f);
    }
}

package L;

import N.C0353g0;
import N.C0357i0;
import N.InterfaceC0341a0;
import e4.AbstractC0691c;
import f0.C0702f;
import p.v0;

/* loaded from: classes.dex */
public final class E extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f4708o = 0;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ float f4709p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f4710q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(float f5, InterfaceC0341a0 interfaceC0341a0) {
        super(1);
        this.f4709p = f5;
        this.f4710q = interfaceC0341a0;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f4708o) {
            case 0:
                long j5 = ((C0702f) obj).f9529a;
                float d5 = C0702f.d(j5);
                float f5 = this.f4709p;
                float f6 = d5 * f5;
                float b5 = C0702f.b(j5) * f5;
                InterfaceC0341a0 interfaceC0341a0 = (InterfaceC0341a0) this.f4710q;
                if (C0702f.d(((C0702f) interfaceC0341a0.getValue()).f9529a) != f6 || C0702f.b(((C0702f) interfaceC0341a0.getValue()).f9529a) != b5) {
                    interfaceC0341a0.setValue(new C0702f(AbstractC0691c.i(f6, b5)));
                }
                return o3.z.f13166a;
            default:
                long longValue = ((Number) obj).longValue();
                v0 v0Var = (v0) this.f4710q;
                if (!v0Var.g()) {
                    C0353g0 c0353g0 = v0Var.f13537g;
                    if (c0353g0.j() == Long.MIN_VALUE) {
                        c0353g0.k(longValue);
                        ((C0357i0) v0Var.f13531a.f7654a).setValue(Boolean.TRUE);
                    }
                    long j6 = longValue - c0353g0.j();
                    float f7 = this.f4709p;
                    if (f7 != 0.0f) {
                        j6 = E3.a.h0(j6 / f7);
                    }
                    v0Var.o(j6);
                    v0Var.h(j6, f7 == 0.0f);
                }
                return o3.z.f13166a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(v0 v0Var, float f5) {
        super(1);
        this.f4710q = v0Var;
        this.f4709p = f5;
    }
}

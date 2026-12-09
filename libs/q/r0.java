package q;

import f0.C0699c;
import f0.C0700d;
import f0.C0702f;
import r.C1370d;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public final class r0 implements Y, u0, g0.S {

    /* renamed from: o, reason: collision with root package name */
    public static final r0 f13880o = new r0(0);

    /* renamed from: p, reason: collision with root package name */
    public static final r0 f13881p = new r0(1);

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f13882n;

    public /* synthetic */ r0(int i5) {
        this.f13882n = i5;
    }

    @Override // q.u0
    public long a(long j5, int i5, C1370d c1370d) {
        c1370d.getClass();
        s.F0 f02 = (s.F0) c1370d.f14015p;
        return new C0699c(s.F0.a(f02, f02.f14261h, j5, f02.f14260g)).f9515a;
    }

    @Override // q.u0
    public boolean b() {
        return false;
    }

    @Override // q.Y
    public void c(y0.F f5) {
        f5.b();
    }

    @Override // g0.S
    public g0.I d(long j5, T0.k kVar, T0.b bVar) {
        switch (this.f13882n) {
            case 3:
                float Q4 = bVar.Q(AbstractC1356z.f13929a);
                return new g0.G(new C0700d(0.0f, -Q4, C0702f.d(j5), C0702f.b(j5) + Q4));
            default:
                float Q5 = bVar.Q(AbstractC1356z.f13929a);
                return new g0.G(new C0700d(-Q5, 0.0f, C0702f.d(j5) + Q5, C0702f.b(j5)));
        }
    }

    @Override // q.u0
    public Z.o e() {
        return Z.l.f7932b;
    }

    @Override // q.u0
    public Object f(long j5, s.D0 d02, InterfaceC1488d interfaceC1488d) {
        s.D0 d03 = new s.D0(d02.f14238q, interfaceC1488d);
        d03.f14237p = j5;
        o3.z zVar = o3.z.f13166a;
        Object invokeSuspend = d03.invokeSuspend(zVar);
        return invokeSuspend == t3.a.f14864n ? invokeSuspend : zVar;
    }
}

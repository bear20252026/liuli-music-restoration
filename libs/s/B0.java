package s;

import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class B0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public F0 f14207n;

    /* renamed from: o, reason: collision with root package name */
    public C3.v f14208o;

    /* renamed from: p, reason: collision with root package name */
    public long f14209p;

    /* renamed from: q, reason: collision with root package name */
    public int f14210q;

    /* renamed from: r, reason: collision with root package name */
    public /* synthetic */ Object f14211r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ F0 f14212s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ C3.v f14213t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ long f14214u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B0(F0 f02, C3.v vVar, long j5, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14212s = f02;
        this.f14213t = vVar;
        this.f14214u = j5;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        B0 b02 = new B0(this.f14212s, this.f14213t, this.f14214u, interfaceC1488d);
        b02.f14211r = obj;
        return b02;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((B0) create((C0) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        F0 f02;
        C3.v vVar;
        long j5;
        F0 f03;
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f14210q;
        EnumC1418c0 enumC1418c0 = EnumC1418c0.f14419o;
        if (i5 == 0) {
            e3.d.a0(obj);
            C0 c02 = (C0) this.f14211r;
            f02 = this.f14212s;
            A0 a02 = new A0(f02, c02);
            Z z4 = f02.f14256c;
            vVar = this.f14213t;
            long j6 = vVar.f1300n;
            EnumC1418c0 enumC1418c02 = f02.f14257d;
            long j7 = this.f14214u;
            float c5 = f02.c(enumC1418c02 == enumC1418c0 ? T0.o.b(j7) : T0.o.c(j7));
            this.f14211r = f02;
            this.f14207n = f02;
            this.f14208o = vVar;
            this.f14209p = j6;
            this.f14210q = 1;
            obj = z4.a(a02, c5, this);
            if (obj == aVar) {
                return aVar;
            }
            j5 = j6;
            f03 = f02;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j5 = this.f14209p;
            vVar = this.f14208o;
            f02 = this.f14207n;
            f03 = (F0) this.f14211r;
            e3.d.a0(obj);
        }
        float c6 = f03.c(((Number) obj).floatValue());
        vVar.f1300n = f02.f14257d == enumC1418c0 ? T0.o.a(c6, 0.0f, 2, j5) : T0.o.a(0.0f, c6, 1, j5);
        return o3.z.f13166a;
    }
}

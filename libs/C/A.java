package C;

import N3.InterfaceC0417w;
import f0.C0700d;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;
import z.C1780c;

/* loaded from: classes.dex */
public final class A extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f651n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1780c f652o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ N0.y f653p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C0081j0 f654q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ R0 f655r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ N0.s f656s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(C1780c c1780c, N0.y yVar, C0081j0 c0081j0, R0 r02, N0.s sVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f652o = c1780c;
        this.f653p = yVar;
        this.f654q = c0081j0;
        this.f655r = r02;
        this.f656s = sVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new A(this.f652o, this.f653p, this.f654q, this.f655r, this.f656s, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((A) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        long a5;
        C0700d c0700d;
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f651n;
        o3.z zVar = o3.z.f13166a;
        if (i5 == 0) {
            e3.d.a0(obj);
            C0098s0 c0098s0 = this.f654q.f915a;
            H0.G g5 = this.f655r.f800a;
            this.f651n = 1;
            int b5 = this.f656s.b(H0.I.d(this.f653p.f5907b));
            if (b5 < g5.f2836a.f2826a.f2873a.length()) {
                c0700d = g5.b(b5);
            } else if (b5 != 0) {
                c0700d = g5.b(b5 - 1);
            } else {
                a5 = x0.a(c0098s0.f1018b, c0098s0.f1023g, c0098s0.f1024h, x0.f1088a, 1);
                c0700d = new C0700d(0.0f, 0.0f, 1.0f, (int) (a5 & 4294967295L));
            }
            Object a6 = this.f652o.a(c0700d, this);
            if (a6 != aVar) {
                a6 = zVar;
            }
            if (a6 == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        return zVar;
    }
}

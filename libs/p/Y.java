package p;

import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class Y extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f13297n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f13298o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f13299p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f13300q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C1245d0 f13301r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ v0 f13302s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ float f13303t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(Object obj, Object obj2, C1245d0 c1245d0, v0 v0Var, float f5, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f13299p = obj;
        this.f13300q = obj2;
        this.f13301r = c1245d0;
        this.f13302s = v0Var;
        this.f13303t = f5;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        Y y2 = new Y(this.f13299p, this.f13300q, this.f13301r, this.f13302s, this.f13303t, interfaceC1488d);
        y2.f13298o = obj;
        return y2;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((Y) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f13297n;
        o3.z zVar = o3.z.f13166a;
        C1245d0 c1245d0 = this.f13301r;
        if (i5 == 0) {
            e3.d.a0(obj);
            InterfaceC0417w interfaceC0417w = (InterfaceC0417w) this.f13298o;
            Object obj2 = this.f13299p;
            Object obj3 = this.f13300q;
            if (C3.l.a(obj2, obj3)) {
                c1245d0.f13367n = null;
                if (C3.l.a(c1245d0.f13356c.getValue(), obj2)) {
                    return zVar;
                }
            } else {
                C1245d0.b1(c1245d0);
            }
            boolean a5 = C3.l.a(obj2, obj3);
            float f5 = this.f13303t;
            if (!a5) {
                v0 v0Var = this.f13302s;
                v0Var.q(obj2);
                v0Var.o(0L);
                c1245d0.f13355b.setValue(obj2);
                v0Var.j(f5);
            }
            c1245d0.k1(f5);
            if (c1245d0.f13366m.f11623b != 0) {
                AbstractC0419y.s(interfaceC0417w, null, null, new X(c1245d0, null), 3);
            } else {
                c1245d0.f13365l = Long.MIN_VALUE;
            }
            this.f13297n = 1;
            if (C1245d0.f1(c1245d0, this) == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        c1245d0.j1();
        return zVar;
    }
}

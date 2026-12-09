package Q3;

import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: Q3.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0459u extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f6876n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f6877o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0444e f6878p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ y f6879q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f6880r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0459u(InterfaceC0444e interfaceC0444e, T t4, Float f5, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f6878p = interfaceC0444e;
        this.f6879q = t4;
        this.f6880r = f5;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C0459u c0459u = new C0459u(this.f6878p, (T) this.f6879q, (Float) this.f6880r, interfaceC1488d);
        c0459u.f6877o = obj;
        return c0459u;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0459u) create((H) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f6876n;
        if (i5 == 0) {
            e3.d.a0(obj);
            int ordinal = ((H) this.f6877o).ordinal();
            y yVar = this.f6879q;
            if (ordinal == 0) {
                this.f6876n = 1;
                if (this.f6878p.a(yVar, this) == aVar) {
                    return aVar;
                }
            } else if (ordinal != 1) {
                if (ordinal != 2) {
                    throw new RuntimeException();
                }
                Q1.n nVar = AbstractC0448i.f6835c;
                Object obj2 = this.f6880r;
                if (obj2 == nVar) {
                    yVar.d();
                } else {
                    yVar.f(obj2);
                }
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        return o3.z.f13166a;
    }
}

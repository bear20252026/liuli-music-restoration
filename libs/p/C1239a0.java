package p;

import N.C0357i0;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: p.a0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1239a0 extends AbstractC1548i implements B3.c {

    /* renamed from: n, reason: collision with root package name */
    public int f13318n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1245d0 f13319o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f13320p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ v0 f13321q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1239a0(C1245d0 c1245d0, Object obj, v0 v0Var, InterfaceC1488d interfaceC1488d) {
        super(1, interfaceC1488d);
        this.f13319o = c1245d0;
        this.f13320p = obj;
        this.f13321q = v0Var;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(InterfaceC1488d interfaceC1488d) {
        return new C1239a0(this.f13319o, this.f13320p, this.f13321q, interfaceC1488d);
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        return ((C1239a0) create((InterfaceC1488d) obj)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f13318n;
        v0 v0Var = this.f13321q;
        if (i5 == 0) {
            e3.d.a0(obj);
            C1245d0 c1245d0 = this.f13319o;
            c1245d0.h1();
            c1245d0.f13365l = Long.MIN_VALUE;
            c1245d0.k1(0.0f);
            Object value = c1245d0.f13356c.getValue();
            Object obj2 = this.f13320p;
            boolean a5 = C3.l.a(obj2, value);
            C0357i0 c0357i0 = c1245d0.f13355b;
            float f5 = a5 ? -4.0f : C3.l.a(obj2, c0357i0.getValue()) ? -5.0f : -3.0f;
            v0Var.q(obj2);
            v0Var.o(0L);
            c0357i0.setValue(obj2);
            c1245d0.k1(0.0f);
            c1245d0.Y0(obj2);
            v0Var.j(f5);
            if (f5 == -3.0f) {
                this.f13318n = 1;
                if (C1245d0.f1(c1245d0, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        v0Var.i();
        return o3.z.f13166a;
    }
}

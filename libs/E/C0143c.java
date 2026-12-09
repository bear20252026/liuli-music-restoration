package E;

import C2.H;
import N.C0346d;
import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: E.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0143c extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f1801n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0146f f1802o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ v f1803p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0143c(C0146f c0146f, v vVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f1802o = c0146f;
        this.f1803p = vVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C0143c(this.f1802o, this.f1803p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0143c) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f1801n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C0141a c0141a = C0141a.f1795p;
            this.f1801n = 1;
            if (C0346d.J(getContext()).A(new H(1, c0141a), this) == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                e3.d.a0(obj);
                throw new RuntimeException();
            }
            e3.d.a0(obj);
        }
        Q3.y i6 = this.f1802o.i();
        if (i6 == null) {
            return o3.z.f13166a;
        }
        C0142b c0142b = new C0142b(0, this.f1803p);
        this.f1801n = 2;
        Q3.F.m((Q3.F) i6, c0142b, this);
        return aVar;
    }
}

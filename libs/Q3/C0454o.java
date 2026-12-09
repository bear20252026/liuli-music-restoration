package Q3;

import o3.InterfaceC1230e;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: Q3.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0454o extends AbstractC1548i implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f6855n;

    /* renamed from: o, reason: collision with root package name */
    public int f6856o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ InterfaceC0445f f6857p;

    /* renamed from: q, reason: collision with root package name */
    public /* synthetic */ Object f6858q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1230e f6859r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0454o(InterfaceC1230e interfaceC1230e, InterfaceC1488d interfaceC1488d, int i5) {
        super(3, interfaceC1488d);
        this.f6855n = i5;
        this.f6859r = interfaceC1230e;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        InterfaceC0445f interfaceC0445f = (InterfaceC0445f) obj;
        switch (this.f6855n) {
            case 0:
                C0454o c0454o = new C0454o((B3.e) this.f6859r, (InterfaceC1488d) obj3, 0);
                c0454o.f6857p = interfaceC0445f;
                c0454o.f6858q = obj2;
                return c0454o.invokeSuspend(o3.z.f13166a);
            default:
                C0454o c0454o2 = new C0454o((B3.f) this.f6859r, (InterfaceC1488d) obj3, 1);
                c0454o2.f6857p = interfaceC0445f;
                c0454o2.f6858q = (Object[]) obj2;
                return c0454o2.invokeSuspend(o3.z.f13166a);
        }
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        InterfaceC0445f interfaceC0445f;
        InterfaceC0445f interfaceC0445f2;
        switch (this.f6855n) {
            case 0:
                t3.a aVar = t3.a.f14864n;
                int i5 = this.f6856o;
                if (i5 == 0) {
                    e3.d.a0(obj);
                    interfaceC0445f = this.f6857p;
                    Object obj2 = this.f6858q;
                    this.f6857p = interfaceC0445f;
                    this.f6856o = 1;
                    obj = ((B3.e) this.f6859r).invoke(obj2, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i5 != 1) {
                        if (i5 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        e3.d.a0(obj);
                        return o3.z.f13166a;
                    }
                    interfaceC0445f = this.f6857p;
                    e3.d.a0(obj);
                }
                this.f6857p = null;
                this.f6856o = 2;
                if (interfaceC0445f.g(obj, this) == aVar) {
                    return aVar;
                }
                return o3.z.f13166a;
            default:
                t3.a aVar2 = t3.a.f14864n;
                int i6 = this.f6856o;
                if (i6 == 0) {
                    e3.d.a0(obj);
                    interfaceC0445f2 = this.f6857p;
                    Object[] objArr = (Object[]) this.f6858q;
                    Object obj3 = objArr[0];
                    Object obj4 = objArr[1];
                    this.f6857p = interfaceC0445f2;
                    this.f6856o = 1;
                    obj = ((B3.f) this.f6859r).c(obj3, obj4, this);
                    if (obj == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i6 != 1) {
                        if (i6 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        e3.d.a0(obj);
                        return o3.z.f13166a;
                    }
                    interfaceC0445f2 = this.f6857p;
                    e3.d.a0(obj);
                }
                this.f6857p = null;
                this.f6856o = 2;
                if (interfaceC0445f2.g(obj, this) == aVar2) {
                    return aVar2;
                }
                return o3.z.f13166a;
        }
    }
}

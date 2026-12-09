package E;

import B2.C0054s;
import N3.AbstractC0419y;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;
import z0.C1804Q;

/* renamed from: E.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0145e extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f1810n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f1811o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.c f1812p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C0146f f1813q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ x f1814r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0145e(C0054s c0054s, C0146f c0146f, x xVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f1812p = c0054s;
        this.f1813q = c0146f;
        this.f1814r = xVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C0145e c0145e = new C0145e((C0054s) this.f1812p, this.f1813q, this.f1814r, interfaceC1488d);
        c0145e.f1811o = obj;
        return c0145e;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        ((C0145e) create((C1804Q) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
        return t3.a.f14864n;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f1810n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C0144d c0144d = new C0144d((C1804Q) this.f1811o, (C0054s) this.f1812p, this.f1813q, this.f1814r, null);
            this.f1810n = 1;
            if (AbstractC0419y.f(c0144d, this) == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        throw new RuntimeException();
    }
}

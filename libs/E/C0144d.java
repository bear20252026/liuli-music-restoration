package E;

import B2.C0054s;
import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import android.view.View;
import k3.C0920j;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;
import z0.C1804Q;

/* renamed from: E.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0144d extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f1804n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f1805o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1804Q f1806p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.c f1807q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C0146f f1808r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ x f1809s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0144d(C1804Q c1804q, C0054s c0054s, C0146f c0146f, x xVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f1806p = c1804q;
        this.f1807q = c0054s;
        this.f1808r = c0146f;
        this.f1809s = xVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C0144d c0144d = new C0144d(this.f1806p, (C0054s) this.f1807q, this.f1808r, this.f1809s, interfaceC1488d);
        c0144d.f1805o = obj;
        return c0144d;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        ((C0144d) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
        return t3.a.f14864n;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f1804n;
        C0146f c0146f = this.f1808r;
        try {
            if (i5 != 0) {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                e3.d.a0(obj);
                throw new RuntimeException();
            }
            e3.d.a0(obj);
            InterfaceC0417w interfaceC0417w = (InterfaceC0417w) this.f1805o;
            z zVar = A.f1769a;
            C1804Q c1804q = this.f1806p;
            View view = c1804q.f17422n;
            zVar.getClass();
            v vVar = new v(view);
            B b5 = new B(c1804q.f17422n, new C0920j(this.f1809s), vVar);
            if (D.e.f1318a) {
                AbstractC0419y.s(interfaceC0417w, null, null, new C0143c(c0146f, vVar, null), 3);
            }
            B3.c cVar = this.f1807q;
            if (cVar != null) {
                cVar.invoke(b5);
            }
            c0146f.f1817c = b5;
            this.f1804n = 1;
            c1804q.a(b5, this);
            return aVar;
        } catch (Throwable th) {
            c0146f.f1817c = null;
            throw th;
        }
    }
}

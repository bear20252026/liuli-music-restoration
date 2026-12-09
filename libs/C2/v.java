package C2;

import B2.C0049m;
import N.C0349e0;
import N.InterfaceC0341a0;
import N.U0;
import Q3.InterfaceC0444e;
import java.util.List;
import java.util.concurrent.CancellationException;
import p3.AbstractC1306n;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class v extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f1251n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f1252o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ i f1253p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C0349e0 f1254q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ U0 f1255r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f1256s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(i iVar, C0349e0 c0349e0, InterfaceC0341a0 interfaceC0341a0, InterfaceC0341a0 interfaceC0341a02, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f1253p = iVar;
        this.f1254q = c0349e0;
        this.f1255r = interfaceC0341a0;
        this.f1256s = interfaceC0341a02;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        v vVar = new v(this.f1253p, this.f1254q, (InterfaceC0341a0) this.f1255r, this.f1256s, interfaceC1488d);
        vVar.f1252o = obj;
        return vVar;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((v) create((InterfaceC0444e) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        C0049m c0049m;
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f1251n;
        InterfaceC0341a0 interfaceC0341a0 = this.f1256s;
        i iVar = this.f1253p;
        try {
            if (i5 == 0) {
                e3.d.a0(obj);
                InterfaceC0444e interfaceC0444e = (InterfaceC0444e) this.f1252o;
                C0349e0 c0349e0 = this.f1254q;
                c0349e0.k(0.0f);
                U0 u02 = this.f1255r;
                C0049m c0049m2 = (C0049m) AbstractC1306n.u0((List) u02.getValue());
                C3.l.c(c0049m2);
                iVar.g(c0049m2);
                iVar.g((C0049m) ((List) u02.getValue()).get(((List) u02.getValue()).size() - 2));
                u uVar = new u(interfaceC0341a0, 0, c0349e0);
                this.f1252o = c0049m2;
                this.f1251n = 1;
                if (interfaceC0444e.a(uVar, this) == aVar) {
                    return aVar;
                }
                c0049m = c0049m2;
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c0049m = (C0049m) this.f1252o;
                e3.d.a0(obj);
            }
            interfaceC0341a0.setValue(Boolean.FALSE);
            iVar.e(c0049m, false);
        } catch (CancellationException unused) {
            interfaceC0341a0.setValue(Boolean.FALSE);
        }
        return o3.z.f13166a;
    }
}

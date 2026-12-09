package L2;

import N3.AbstractC0419y;
import N3.G;
import android.graphics.drawable.Drawable;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;
import w0.C1641k;
import w0.InterfaceC1642l;

/* loaded from: classes.dex */
public final class k extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f4935n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f4936o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ r f4937p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(r rVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f4937p = rVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        k kVar = new k(this.f4937p, interfaceC1488d);
        kVar.f4936o = obj;
        return kVar;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((k) create((V2.i) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        r rVar;
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f4935n;
        if (i5 == 0) {
            e3.d.a0(obj);
            V2.i iVar = (V2.i) this.f4936o;
            r rVar2 = this.f4937p;
            K2.l lVar = (K2.l) rVar2.f4955F.getValue();
            V2.h a5 = V2.i.a(iVar);
            a5.f7407d = new n(rVar2);
            a5.f7401M = null;
            a5.f7402N = null;
            a5.f7403O = null;
            V2.d dVar = iVar.f7439L;
            if (dVar.f7372b == null) {
                a5.f7399K = new n(rVar2);
                a5.f7401M = null;
                a5.f7402N = null;
                a5.f7403O = null;
            }
            if (dVar.f7373c == null) {
                InterfaceC1642l interfaceC1642l = rVar2.f4950A;
                W2.e eVar = E.f4902b;
                a5.f7400L = (C3.l.a(interfaceC1642l, C1641k.f16075b) || C3.l.a(interfaceC1642l, C1641k.f16076c)) ? W2.f.f7670o : W2.f.f7669n;
            }
            if (dVar.f7379i != W2.d.f7664n) {
                a5.f7413j = W2.d.f7665o;
            }
            V2.i a6 = a5.a();
            this.f4936o = rVar2;
            this.f4935n = 1;
            lVar.getClass();
            U3.e eVar2 = G.f6020a;
            obj = AbstractC0419y.B(S3.m.f7169a.f6357s, new K2.h(lVar, a6, null), this);
            if (obj == aVar) {
                return aVar;
            }
            rVar = rVar2;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rVar = (r) this.f4936o;
            e3.d.a0(obj);
        }
        V2.j jVar = (V2.j) obj;
        rVar.getClass();
        if (jVar instanceof V2.p) {
            V2.p pVar = (V2.p) jVar;
            return new h(rVar.j(pVar.f7486a), pVar);
        }
        if (!(jVar instanceof V2.e)) {
            throw new RuntimeException();
        }
        V2.e eVar3 = (V2.e) jVar;
        Drawable drawable = eVar3.f7386a;
        return new f(drawable != null ? rVar.j(drawable) : null, eVar3);
    }
}

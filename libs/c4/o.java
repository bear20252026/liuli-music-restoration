package c4;

import o3.C1227b;
import o3.z;
import s3.InterfaceC1488d;
import u3.AbstractC1547h;

/* loaded from: classes.dex */
public final class o extends AbstractC1547h implements B3.f {

    /* renamed from: o, reason: collision with root package name */
    public int f8952o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ C1227b f8953p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ q f8954q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(q qVar, InterfaceC1488d interfaceC1488d) {
        super(3, interfaceC1488d);
        this.f8954q = qVar;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        o oVar = new o(this.f8954q, (InterfaceC1488d) obj3);
        oVar.f8953p = (C1227b) obj;
        return oVar.invokeSuspend(z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f8952o;
        if (i5 == 0) {
            e3.d.a0(obj);
            C1227b c1227b = this.f8953p;
            q qVar = this.f8954q;
            byte u4 = ((u) qVar.f8965d).u();
            if (u4 == 1) {
                return qVar.e(true);
            }
            if (u4 == 0) {
                return qVar.e(false);
            }
            if (u4 != 6) {
                if (u4 == 8) {
                    return qVar.d();
                }
                u.q((u) qVar.f8965d, "Can't begin reading element, unexpected token", 0, null, 6);
                throw null;
            }
            this.f8952o = 1;
            obj = q.a(qVar, c1227b, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        return (b4.m) obj;
    }
}

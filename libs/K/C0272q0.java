package K;

import C.C0074g;
import N3.InterfaceC0417w;
import java.io.Serializable;
import java.util.List;
import v.AbstractC1569o;
import v.C1571q;
import w0.AbstractC1623Q;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1618L;

/* renamed from: K.q0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0272q0 extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f4102o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f4103p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f4104q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f4105r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Serializable f4106s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f4107t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f4108u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0272q0(Object obj, Object obj2, Object obj3, Serializable serializable, Object obj4, Object obj5, int i5) {
        super(1);
        this.f4102o = i5;
        this.f4103p = obj;
        this.f4104q = obj2;
        this.f4105r = obj3;
        this.f4106s = serializable;
        this.f4107t = obj4;
        this.f4108u = obj5;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        o3.z zVar = o3.z.f13166a;
        Object obj2 = this.f4108u;
        Object obj3 = this.f4107t;
        Serializable serializable = this.f4106s;
        Object obj4 = this.f4105r;
        Object obj5 = this.f4104q;
        int i5 = 0;
        Object obj6 = this.f4103p;
        switch (this.f4102o) {
            case 0:
                F0.i iVar = (F0.i) obj;
                C0263n0 c0263n0 = new C0263n0((B3.a) obj3, i5);
                I3.d[] dVarArr = F0.s.f2218a;
                iVar.e(F0.h.f2146t, new F0.a((String) obj5, c0263n0));
                C0240f1 c0240f1 = (C0240f1) obj6;
                EnumC0243g1 enumC0243g1 = (EnumC0243g1) c0240f1.f3936c.f4831g.getValue();
                EnumC0243g1 enumC0243g12 = EnumC0243g1.f3944p;
                InterfaceC0417w interfaceC0417w = (InterfaceC0417w) obj2;
                if (enumC0243g1 == enumC0243g12) {
                    iVar.e(F0.h.f2144r, new F0.a((String) obj4, new C0254k0(c0240f1, (S3.c) interfaceC0417w, c0240f1, 1)));
                } else if (c0240f1.f3936c.d().f4701a.containsKey(enumC0243g12)) {
                    iVar.e(F0.h.f2145s, new F0.a((String) serializable, new C0074g(c0240f1, 4, (S3.c) interfaceC0417w)));
                }
                return zVar;
            default:
                AbstractC1623Q abstractC1623Q = (AbstractC1623Q) obj;
                AbstractC1624S[] abstractC1624SArr = (AbstractC1624S[]) obj6;
                int i6 = 0;
                for (int length = abstractC1624SArr.length; i5 < length; length = length) {
                    AbstractC1624S abstractC1624S = abstractC1624SArr[i5];
                    C3.l.d(abstractC1624S, "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable");
                    AbstractC1569o.b(abstractC1623Q, abstractC1624S, (InterfaceC1615I) ((List) obj5).get(i6), ((InterfaceC1618L) obj4).getLayoutDirection(), ((C3.u) serializable).f1299n, ((C3.u) obj3).f1299n, ((C1571q) obj2).f15701a);
                    i5++;
                    i6++;
                }
                return zVar;
        }
    }
}

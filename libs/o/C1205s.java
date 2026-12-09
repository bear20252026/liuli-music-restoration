package o;

import L.C0328i;
import N.C0346d;
import N.C0369o0;
import N.InterfaceC0341a0;
import N.U0;
import Q3.C0446g;
import p.v0;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: o.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1205s extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f12957n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f12958o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ v0 f12959p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ U0 f12960q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1205s(v0 v0Var, InterfaceC0341a0 interfaceC0341a0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f12959p = v0Var;
        this.f12960q = interfaceC0341a0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C1205s c1205s = new C1205s(this.f12959p, (InterfaceC0341a0) this.f12960q, interfaceC1488d);
        c1205s.f12958o = obj;
        return c1205s;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1205s) create((C0369o0) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f12957n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C0369o0 c0369o0 = (C0369o0) this.f12958o;
            v0 v0Var = this.f12959p;
            C0446g Z4 = C0346d.Z(new C1204r(v0Var, 0));
            C0328i c0328i = new C0328i(c0369o0, v0Var, (InterfaceC0341a0) this.f12960q, 4);
            this.f12957n = 1;
            if (Z4.a(c0328i, this) == aVar) {
                return aVar;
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

package C2;

import B2.C0049m;
import N.InterfaceC0341a0;
import N.U0;
import java.util.List;
import java.util.Map;
import o.C1171J;
import o.C1172K;
import o.C1184X;
import o.C1201o;
import o.C1210x;

/* loaded from: classes.dex */
public final class B extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Map f1156o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ i f1157p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.c f1158q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ B3.c f1159r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ B3.c f1160s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ U0 f1161t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f1162u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(Map map, i iVar, B3.c cVar, B3.c cVar2, B3.c cVar3, U0 u02, InterfaceC0341a0 interfaceC0341a0) {
        super(1);
        this.f1156o = map;
        this.f1157p = iVar;
        this.f1158q = cVar;
        this.f1159r = cVar2;
        this.f1160s = cVar3;
        this.f1161t = u02;
        this.f1162u = interfaceC0341a0;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        float f5;
        C1201o c1201o = (C1201o) obj;
        if (!((List) this.f1161t.getValue()).contains(c1201o.a())) {
            return e3.g.I(C1171J.f12839b, C1172K.f12841b);
        }
        String str = ((C0049m) c1201o.a()).f601s;
        Map map = this.f1156o;
        Float f6 = (Float) map.get(str);
        if (f6 != null) {
            f5 = f6.floatValue();
        } else {
            map.put(((C0049m) c1201o.a()).f601s, Float.valueOf(0.0f));
            f5 = 0.0f;
        }
        if (!C3.l.a(((C0049m) c1201o.c()).f601s, ((C0049m) c1201o.a()).f601s)) {
            f5 = (((Boolean) this.f1157p.f1203c.getValue()).booleanValue() || android.support.v4.media.session.b.d(this.f1162u)) ? f5 - 1.0f : f5 + 1.0f;
        }
        map.put(((C0049m) c1201o.c()).f601s, Float.valueOf(f5));
        return new C1210x((C1171J) this.f1158q.invoke(c1201o), (C1172K) this.f1159r.invoke(c1201o), f5, (C1184X) this.f1160s.invoke(c1201o));
    }
}

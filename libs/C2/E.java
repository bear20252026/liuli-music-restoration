package C2;

import B2.C0049m;
import N.U0;
import N3.InterfaceC0417w;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p.v0;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class E extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ v0 f1168n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Map f1169o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ U0 f1170p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ i f1171q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(v0 v0Var, Map map, U0 u02, i iVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f1168n = v0Var;
        this.f1169o = map;
        this.f1170p = u02;
        this.f1171q = iVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new E(this.f1168n, this.f1169o, this.f1170p, this.f1171q, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        E e5 = (E) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2);
        o3.z zVar = o3.z.f13166a;
        e5.invokeSuspend(zVar);
        return zVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        e3.d.a0(obj);
        v0 v0Var = this.f1168n;
        if (C3.l.a(v0Var.f13531a.a(), v0Var.f13534d.getValue())) {
            Iterator it = ((List) this.f1170p.getValue()).iterator();
            while (it.hasNext()) {
                this.f1171q.b().b((C0049m) it.next());
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map map = this.f1169o;
            for (Map.Entry entry : map.entrySet()) {
                if (!C3.l.a(entry.getKey(), ((C0049m) r7.getValue()).f601s)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Iterator it2 = linkedHashMap.entrySet().iterator();
            while (it2.hasNext()) {
                map.remove(((Map.Entry) it2.next()).getKey());
            }
        }
        return o3.z.f13166a;
    }
}

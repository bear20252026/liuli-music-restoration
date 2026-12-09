package W;

import B2.b0;
import N.V0;
import java.util.Map;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final Object f7535a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f7536b = true;

    /* renamed from: c, reason: collision with root package name */
    public final j f7537c;

    public f(g gVar, Object obj) {
        this.f7535a = obj;
        Map map = (Map) gVar.f7539a.get(obj);
        b0 b0Var = new b0(16, gVar);
        V0 v0 = k.f7548a;
        this.f7537c = new j(map, b0Var);
    }
}

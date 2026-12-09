package C2;

import B2.C0049m;
import B2.C0052p;
import java.util.Map;
import o.C1201o;

/* loaded from: classes.dex */
public final class k implements N.H {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1211a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1212b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1213c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1214d;

    public /* synthetic */ k(Object obj, Object obj2, Object obj3, int i5) {
        this.f1211a = i5;
        this.f1212b = obj;
        this.f1213c = obj2;
        this.f1214d = obj3;
    }

    @Override // N.H
    public final void a() {
        switch (this.f1211a) {
            case 0:
                C0052p b5 = ((r) this.f1212b).b();
                C0049m c0049m = (C0049m) this.f1213c;
                b5.b(c0049m);
                ((X.s) this.f1214d).remove(c0049m);
                return;
            case 1:
                W.g gVar = (W.g) this.f1213c;
                Map map = gVar.f7539a;
                W.f fVar = (W.f) this.f1212b;
                if (fVar.f7536b) {
                    Map c5 = fVar.f7537c.c();
                    boolean isEmpty = c5.isEmpty();
                    Object obj = fVar.f7535a;
                    if (isEmpty) {
                        map.remove(obj);
                    } else {
                        map.put(obj, c5);
                    }
                }
                gVar.f7540b.remove(this.f1214d);
                return;
            default:
                X.s sVar = (X.s) this.f1214d;
                Object obj2 = this.f1212b;
                sVar.remove(obj2);
                ((C1201o) this.f1213c).f12944d.g(obj2);
                return;
        }
    }

    public k(X.s sVar, Object obj, C1201o c1201o) {
        this.f1211a = 2;
        this.f1214d = sVar;
        this.f1212b = obj;
        this.f1213c = c1201o;
    }
}

package s;

import B2.C0056u;
import N3.InterfaceC0417w;
import java.util.concurrent.CancellationException;
import p.AbstractC1244d;
import p.C1262m;
import p.C1272x;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: s.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1437m extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public C3.t f14498n;

    /* renamed from: o, reason: collision with root package name */
    public C1262m f14499o;

    /* renamed from: p, reason: collision with root package name */
    public int f14500p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ float f14501q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C1439n f14502r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1426g0 f14503s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1437m(float f5, C1439n c1439n, A0 a02, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14501q = f5;
        this.f14502r = c1439n;
        this.f14503s = a02;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C1437m(this.f14501q, this.f14502r, (A0) this.f14503s, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1437m) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [C3.t, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6, types: [C3.t] */
    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        float f5;
        C3.t obj2;
        C1262m c1262m;
        C3.t tVar;
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f14500p;
        if (i5 == 0) {
            e3.d.a0(obj);
            f5 = this.f14501q;
            if (Math.abs(f5) > 1.0f) {
                obj2 = new Object();
                obj2.f1298n = f5;
                Object obj3 = new Object();
                C1262m b5 = AbstractC1244d.b(0.0f, f5, 28);
                try {
                    C1439n c1439n = this.f14502r;
                    C1272x c1272x = c1439n.f14509a;
                    C0056u c0056u = new C0056u(obj3, (A0) this.f14503s, obj2, c1439n, 4);
                    this.f14498n = obj2;
                    this.f14499o = b5;
                    this.f14500p = 1;
                    tVar = obj2;
                    if (AbstractC1244d.f(b5, c1272x, false, c0056u, this) == aVar) {
                        return aVar;
                    }
                } catch (CancellationException unused) {
                    c1262m = b5;
                    obj2.f1298n = ((Number) c1262m.a()).floatValue();
                    tVar = obj2;
                    f5 = tVar.f1298n;
                    return new Float(f5);
                }
            }
            return new Float(f5);
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c1262m = this.f14499o;
        obj2 = this.f14498n;
        try {
            e3.d.a0(obj);
            tVar = obj2;
        } catch (CancellationException unused2) {
            obj2.f1298n = ((Number) c1262m.a()).floatValue();
            tVar = obj2;
            f5 = tVar.f1298n;
            return new Float(f5);
        }
        f5 = tVar.f1298n;
        return new Float(f5);
    }
}

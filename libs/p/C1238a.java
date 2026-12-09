package p;

import B2.C0056u;
import java.util.concurrent.CancellationException;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: p.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1238a extends AbstractC1548i implements B3.c {

    /* renamed from: n, reason: collision with root package name */
    public C1262m f13310n;

    /* renamed from: o, reason: collision with root package name */
    public C3.s f13311o;

    /* renamed from: p, reason: collision with root package name */
    public int f13312p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C1242c f13313q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f13314r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1252h f13315s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ long f13316t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ B3.c f13317u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1238a(C1242c c1242c, Object obj, o0 o0Var, long j5, B3.c cVar, InterfaceC1488d interfaceC1488d) {
        super(1, interfaceC1488d);
        this.f13313q = c1242c;
        this.f13314r = obj;
        this.f13315s = o0Var;
        this.f13316t = j5;
        this.f13317u = cVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(InterfaceC1488d interfaceC1488d) {
        return new C1238a(this.f13313q, this.f13314r, (o0) this.f13315s, this.f13316t, this.f13317u, interfaceC1488d);
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        return ((C1238a) create((InterfaceC1488d) obj)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object, C3.s] */
    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        C3.s sVar;
        C1262m c1262m;
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f13312p;
        int i6 = 1;
        C1242c c1242c = this.f13313q;
        try {
            if (i5 == 0) {
                e3.d.a0(obj);
                c1242c.f13331c.f13429p = (r) c1242c.f13329a.f13180a.invoke(this.f13314r);
                c1242c.f13333e.setValue(this.f13315s.f());
                c1242c.f13332d.setValue(Boolean.TRUE);
                C1262m c1262m2 = c1242c.f13331c;
                C1262m c1262m3 = new C1262m(c1262m2.f13427n, c1262m2.f13428o.getValue(), AbstractC1244d.k(c1262m2.f13429p), c1262m2.f13430q, Long.MIN_VALUE, c1262m2.f13432s);
                ?? obj2 = new Object();
                InterfaceC1252h interfaceC1252h = this.f13315s;
                long j5 = this.f13316t;
                C0056u c0056u = new C0056u(c1242c, c1262m3, this.f13317u, obj2);
                this.f13310n = c1262m3;
                this.f13311o = obj2;
                this.f13312p = 1;
                if (AbstractC1244d.d(c1262m3, interfaceC1252h, j5, c0056u, this) == aVar) {
                    return aVar;
                }
                sVar = obj2;
                c1262m = c1262m3;
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                sVar = this.f13311o;
                c1262m = this.f13310n;
                e3.d.a0(obj);
            }
            if (!sVar.f1297n) {
                i6 = 2;
            }
            C1242c.b(c1242c);
            return new C1256j(i6, c1262m);
        } catch (CancellationException e5) {
            C1242c.b(c1242c);
            throw e5;
        }
    }
}

package o;

import N3.InterfaceC0417w;
import p.C1242c;
import p.C1256j;
import p.InterfaceC1260l;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: o.U, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1181U extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f12858n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1180T f12859o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ long f12860p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C1183W f12861q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1181U(C1180T c1180t, long j5, C1183W c1183w, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f12859o = c1180t;
        this.f12860p = j5;
        this.f12861q = c1183w;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C1181U(this.f12859o, this.f12860p, this.f12861q, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1181U) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        B3.e eVar;
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f12858n;
        C1183W c1183w = this.f12861q;
        C1180T c1180t = this.f12859o;
        if (i5 == 0) {
            e3.d.a0(obj);
            C1242c c1242c = c1180t.f12856a;
            T0.j jVar = new T0.j(this.f12860p);
            InterfaceC1260l interfaceC1260l = c1183w.f12868A;
            this.f12858n = 1;
            obj = C1242c.c(c1242c, jVar, interfaceC1260l, null, this, 12);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        C1256j c1256j = (C1256j) obj;
        if (c1256j.f13402b == 2 && (eVar = c1183w.f12870C) != null) {
            eVar.invoke(new T0.j(c1180t.f12857b), c1256j.f13401a.f13428o.getValue());
        }
        return o3.z.f13166a;
    }
}

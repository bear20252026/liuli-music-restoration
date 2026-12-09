package m3;

import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import p.AbstractC1232A;
import p.AbstractC1244d;
import p.C1242c;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: m3.b1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1068b1 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f12286n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f12287o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f12288p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C1242c f12289q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f12290r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1068b1(boolean z4, C1242c c1242c, int i5, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f12288p = z4;
        this.f12289q = c1242c;
        this.f12290r = i5;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C1068b1 c1068b1 = new C1068b1(this.f12288p, this.f12289q, this.f12290r, interfaceC1488d);
        c1068b1.f12287o = obj;
        return c1068b1;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1068b1) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        InterfaceC0417w interfaceC0417w;
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f12286n;
        if (i5 == 0) {
            e3.d.a0(obj);
            InterfaceC0417w interfaceC0417w2 = (InterfaceC0417w) this.f12287o;
            if (this.f12288p) {
                interfaceC0417w = interfaceC0417w2;
            }
            return o3.z.f13166a;
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        interfaceC0417w = (InterfaceC0417w) this.f12287o;
        e3.d.a0(obj);
        while (AbstractC0419y.p(interfaceC0417w)) {
            C1242c c1242c = this.f12289q;
            Float f5 = new Float(((Number) c1242c.d()).floatValue() + 360.0f);
            p.A0 r5 = AbstractC1244d.r(this.f12290r, 0, AbstractC1232A.f13176b, 2);
            this.f12287o = interfaceC0417w;
            this.f12286n = 1;
            if (C1242c.c(c1242c, f5, r5, null, this, 12) == aVar) {
                return aVar;
            }
        }
        return o3.z.f13166a;
    }
}

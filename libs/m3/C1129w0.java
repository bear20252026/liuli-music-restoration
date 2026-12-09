package m3;

import N.C0353g0;
import N.InterfaceC0341a0;
import N3.InterfaceC0417w;
import java.util.List;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;
import w.C1599f;
import x.AbstractC1710k;
import x.C1709j;

/* renamed from: m3.w0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1129w0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f12599n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f12600o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ w.x f12601p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12602q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C0353g0 f12603r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1129w0(int i5, w.x xVar, InterfaceC0341a0 interfaceC0341a0, C0353g0 c0353g0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f12600o = i5;
        this.f12601p = xVar;
        this.f12602q = interfaceC0341a0;
        this.f12603r = c0353g0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C1129w0(this.f12600o, this.f12601p, (InterfaceC0341a0) this.f12602q, this.f12603r, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1129w0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f12599n;
        o3.z zVar = o3.z.f13166a;
        if (i5 == 0) {
            e3.d.a0(obj);
            if (this.f12600o >= 0) {
                List list = NowPlayingScreen.f12327a;
                if (!((Boolean) this.f12602q.getValue()).booleanValue() && System.currentTimeMillis() - this.f12603r.j() > 3000) {
                    this.f12599n = 1;
                    E.v vVar = w.x.f15969x;
                    w.x xVar = this.f12601p;
                    T0.b bVar = ((w.p) xVar.f15975f.getValue()).f15925h;
                    float f5 = AbstractC1710k.f16621a;
                    int i6 = this.f12600o;
                    C1599f c1599f = xVar.f15974e;
                    C1709j c1709j = new C1709j(i6, bVar, c1599f, 0, null);
                    Object d5 = c1599f.f15858n.d(q.n0.f13843n, c1709j, this);
                    if (d5 != aVar) {
                        d5 = zVar;
                    }
                    if (d5 != aVar) {
                        d5 = zVar;
                    }
                    if (d5 != aVar) {
                        d5 = zVar;
                    }
                    if (d5 == aVar) {
                        return aVar;
                    }
                }
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        return zVar;
    }
}

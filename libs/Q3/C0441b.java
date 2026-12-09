package Q3;

import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import R3.C0465e;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import s3.C1494j;
import s3.InterfaceC1488d;
import s3.InterfaceC1493i;

/* renamed from: Q3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0441b extends R3.g {

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f6816s = AtomicIntegerFieldUpdater.newUpdater(C0441b.class, "consumed$volatile");
    private volatile /* synthetic */ int consumed$volatile;

    /* renamed from: q, reason: collision with root package name */
    public final P3.v f6817q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f6818r;

    public /* synthetic */ C0441b(P3.v vVar, boolean z4) {
        this(vVar, z4, C1494j.f14697n, -3, P3.a.f6448n);
    }

    @Override // Q3.InterfaceC0444e
    public final Object a(InterfaceC0445f interfaceC0445f, InterfaceC1488d interfaceC1488d) {
        o3.z zVar = o3.z.f13166a;
        if (this.f6969o != -3) {
            Object f5 = AbstractC0419y.f(new C0465e(interfaceC0445f, this, null), interfaceC1488d);
            t3.a aVar = t3.a.f14864n;
            if (f5 != aVar) {
                f5 = zVar;
            }
            return f5 == aVar ? f5 : zVar;
        }
        boolean z4 = this.f6818r;
        if (z4 && f6816s.getAndSet(this, 1) != 0) {
            throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once".toString());
        }
        Object g5 = AbstractC0448i.g(interfaceC0445f, this.f6817q, z4, interfaceC1488d);
        return g5 == t3.a.f14864n ? g5 : zVar;
    }

    @Override // R3.g
    public final String c() {
        return "channel=" + this.f6817q;
    }

    @Override // R3.g
    public final Object e(P3.t tVar, InterfaceC1488d interfaceC1488d) {
        Object g5 = AbstractC0448i.g(new R3.B(tVar), this.f6817q, this.f6818r, interfaceC1488d);
        return g5 == t3.a.f14864n ? g5 : o3.z.f13166a;
    }

    @Override // R3.g
    public final R3.g g(InterfaceC1493i interfaceC1493i, int i5, P3.a aVar) {
        return new C0441b(this.f6817q, this.f6818r, interfaceC1493i, i5, aVar);
    }

    @Override // R3.g
    public final InterfaceC0444e h() {
        return new C0441b(this.f6817q, this.f6818r);
    }

    @Override // R3.g
    public final P3.v i(InterfaceC0417w interfaceC0417w) {
        if (!this.f6818r || f6816s.getAndSet(this, 1) == 0) {
            return this.f6969o == -3 ? this.f6817q : super.i(interfaceC0417w);
        }
        throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once".toString());
    }

    public C0441b(P3.v vVar, boolean z4, InterfaceC1493i interfaceC1493i, int i5, P3.a aVar) {
        super(interfaceC1493i, i5, aVar);
        this.f6817q = vVar;
        this.f6818r = z4;
        this.consumed$volatile = 0;
    }
}

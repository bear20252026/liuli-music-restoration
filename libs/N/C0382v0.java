package N;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: N.v0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0382v0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public D1.G f5761n;

    /* renamed from: o, reason: collision with root package name */
    public int f5762o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f5763p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C0388y0 f5764q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ B3.f f5765r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ W f5766s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0382v0(C0388y0 c0388y0, C0386x0 c0386x0, W w4, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f5764q = c0388y0;
        this.f5765r = c0386x0;
        this.f5766s = w4;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C0382v0 c0382v0 = new C0382v0(this.f5764q, (C0386x0) this.f5765r, this.f5766s, interfaceC1488d);
        c0382v0.f5763p = obj;
        return c0382v0;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0382v0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x013f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: N.C0382v0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

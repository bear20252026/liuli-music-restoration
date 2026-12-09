package m3;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class A1 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public D1 f11904n;

    /* renamed from: o, reason: collision with root package name */
    public int f11905o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ D1 f11906p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f11907q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A1(D1 d12, boolean z4, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f11906p = d12;
        this.f11907q = z4;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new A1(this.f11906p, this.f11907q, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((A1) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0139 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b5 A[Catch: all -> 0x001b, Exception -> 0x001e, CancellationException -> 0x0021, TryCatch #3 {CancellationException -> 0x0021, Exception -> 0x001e, blocks: (B:8:0x0016, B:9:0x013b, B:16:0x002c, B:17:0x00e4, B:21:0x0031, B:22:0x00ac, B:24:0x00b5, B:26:0x0039, B:29:0x0045, B:31:0x004d, B:35:0x0084, B:39:0x008f, B:41:0x009f, B:44:0x00c7, B:45:0x00d2, B:46:0x00d3), top: B:2:0x000c, outer: #2 }] */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m3.A1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

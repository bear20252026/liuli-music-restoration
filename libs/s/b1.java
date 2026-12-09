package s;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1547h;

/* loaded from: classes.dex */
public final class b1 extends AbstractC1547h implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public Object f14406o;

    /* renamed from: p, reason: collision with root package name */
    public Object f14407p;

    /* renamed from: q, reason: collision with root package name */
    public C3.w f14408q;

    /* renamed from: r, reason: collision with root package name */
    public long f14409r;

    /* renamed from: s, reason: collision with root package name */
    public int f14410s;

    /* renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f14411t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0417w f14412u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ B3.f f14413v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ B3.c f14414w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ B3.c f14415x;

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ B3.c f14416y;

    /* renamed from: z, reason: collision with root package name */
    public final /* synthetic */ C1424f0 f14417z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(InterfaceC0417w interfaceC0417w, B3.f fVar, B3.c cVar, B3.c cVar2, B3.c cVar3, C1424f0 c1424f0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14412u = interfaceC0417w;
        this.f14413v = fVar;
        this.f14414w = cVar;
        this.f14415x = cVar2;
        this.f14416y = cVar3;
        this.f14417z = c1424f0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        b1 b1Var = new b1(this.f14412u, this.f14413v, this.f14414w, this.f14415x, this.f14416y, this.f14417z, interfaceC1488d);
        b1Var.f14411t = obj;
        return b1Var;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((b1) create((s0.z) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0012. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x020b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f0 A[Catch: j -> 0x00f9, TryCatch #2 {j -> 0x00f9, blocks: (B:59:0x00ea, B:61:0x00f0, B:64:0x00fd), top: B:58:0x00ea }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00fd A[Catch: j -> 0x00f9, TRY_LEAVE, TryCatch #2 {j -> 0x00f9, blocks: (B:59:0x00ea, B:61:0x00f0, B:64:0x00fd), top: B:58:0x00ea }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0129 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00c4  */
    /* JADX WARN: Type inference failed for: r12v0, types: [B3.e, u3.h] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v43, types: [s3.d, N3.x, s3.i] */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v6, types: [C3.w, java.lang.Object] */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s.b1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

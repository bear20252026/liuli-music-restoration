package R3;

import N3.InterfaceC0417w;
import Q3.C0454o;
import Q3.InterfaceC0444e;
import Q3.InterfaceC0445f;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class s extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public P3.k f6999n;

    /* renamed from: o, reason: collision with root package name */
    public byte[] f7000o;

    /* renamed from: p, reason: collision with root package name */
    public int f7001p;

    /* renamed from: q, reason: collision with root package name */
    public int f7002q;

    /* renamed from: r, reason: collision with root package name */
    public int f7003r;

    /* renamed from: s, reason: collision with root package name */
    public /* synthetic */ Object f7004s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0444e[] f7005t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ B3.a f7006u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ B3.f f7007v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0445f f7008w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(InterfaceC0444e[] interfaceC0444eArr, C0454o c0454o, InterfaceC0445f interfaceC0445f, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        Q3.x xVar = Q3.x.f6889n;
        this.f7005t = interfaceC0444eArr;
        this.f7006u = xVar;
        this.f7007v = c0454o;
        this.f7008w = interfaceC0445f;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        s sVar = new s(this.f7005t, (C0454o) this.f7007v, this.f7008w, interfaceC1488d);
        sVar.f7004s = obj;
        return sVar;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((s) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00e1, code lost:
    
        if (r10 != 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00e3, code lost:
    
        r13 = (java.lang.Object[]) r20.f7006u.a();
        r14 = r20.f7008w;
        r15 = r20.f7007v;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ef, code lost:
    
        if (r13 != null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00f1, code lost:
    
        r20.f7004s = r11;
        r20.f6999n = r12;
        r20.f7000o = r2;
        r20.f7001p = r10;
        r20.f7002q = r7;
        r20.f7003r = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0101, code lost:
    
        if (r15.c(r14, r11, r20) != r1) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0103, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0104, code lost:
    
        p3.AbstractC1304l.L(0, 0, 14, r11, r13);
        r20.f7004s = r11;
        r20.f6999n = r12;
        r20.f7000o = r2;
        r20.f7001p = r10;
        r20.f7002q = r7;
        r20.f7003r = 3;
        r12 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x011a, code lost:
    
        if (r15.c(r14, r13, r20) != r1) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x011c, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x009f, code lost:
    
        if (r10 != 0) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00be A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00cf  */
    /* JADX WARN: Type inference failed for: r12v1, types: [P3.g] */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v2, types: [P3.k, P3.v] */
    /* JADX WARN: Type inference failed for: r12v3, types: [P3.k, P3.v] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v6, types: [P3.k] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r2v12, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0101 -> B:8:0x009f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x011a -> B:7:0x011d). Please report as a decompilation issue!!! */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: R3.s.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

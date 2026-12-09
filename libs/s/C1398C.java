package s;

import s3.InterfaceC1488d;
import u3.AbstractC1547h;

/* renamed from: s.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1398C extends AbstractC1547h implements B3.e {

    /* renamed from: A, reason: collision with root package name */
    public final /* synthetic */ EnumC1418c0 f14215A;

    /* renamed from: B, reason: collision with root package name */
    public final /* synthetic */ B3.f f14216B;

    /* renamed from: C, reason: collision with root package name */
    public final /* synthetic */ B3.e f14217C;

    /* renamed from: D, reason: collision with root package name */
    public final /* synthetic */ B3.a f14218D;

    /* renamed from: E, reason: collision with root package name */
    public final /* synthetic */ B3.c f14219E;

    /* renamed from: o, reason: collision with root package name */
    public Object f14220o;

    /* renamed from: p, reason: collision with root package name */
    public Object f14221p;

    /* renamed from: q, reason: collision with root package name */
    public Object f14222q;

    /* renamed from: r, reason: collision with root package name */
    public C3.v f14223r;

    /* renamed from: s, reason: collision with root package name */
    public F1.Q f14224s;

    /* renamed from: t, reason: collision with root package name */
    public s0.q f14225t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f14226u;

    /* renamed from: v, reason: collision with root package name */
    public float f14227v;

    /* renamed from: w, reason: collision with root package name */
    public int f14228w;

    /* renamed from: x, reason: collision with root package name */
    public /* synthetic */ Object f14229x;

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ B3.a f14230y;

    /* renamed from: z, reason: collision with root package name */
    public final /* synthetic */ C3.v f14231z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1398C(B3.a aVar, C3.v vVar, EnumC1418c0 enumC1418c0, B3.f fVar, B3.e eVar, B3.a aVar2, B3.c cVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14230y = aVar;
        this.f14231z = vVar;
        this.f14215A = enumC1418c0;
        this.f14216B = fVar;
        this.f14217C = eVar;
        this.f14218D = aVar2;
        this.f14219E = cVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C1398C c1398c = new C1398C(this.f14230y, this.f14231z, this.f14215A, this.f14216B, this.f14217C, this.f14218D, this.f14219E, interfaceC1488d);
        c1398c.f14229x = obj;
        return c1398c;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1398C) create((s0.z) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:127:0x0247, code lost:
    
        if (s.AbstractC1403H.g(r3, r4) != false) goto L86;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:38:0x02a8, B:51:0x02cf], limit reached: 146 */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0178 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0270 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0298 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0142 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x018c  */
    /* JADX WARN: Type inference failed for: r3v24, types: [C3.v, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v11, types: [C3.v, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v6, types: [C3.v] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:112:0x0200 -> B:67:0x0203). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x026e -> B:9:0x0271). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x0106 -> B:70:0x020c). Please report as a decompilation issue!!! */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 823
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s.C1398C.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

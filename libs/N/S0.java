package N;

import Q3.InterfaceC0445f;
import m.C0987A;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class S0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public C0987A f5578n;

    /* renamed from: o, reason: collision with root package name */
    public B3.c f5579o;

    /* renamed from: p, reason: collision with root package name */
    public P3.k f5580p;

    /* renamed from: q, reason: collision with root package name */
    public D1.G f5581q;

    /* renamed from: r, reason: collision with root package name */
    public Object f5582r;

    /* renamed from: s, reason: collision with root package name */
    public int f5583s;

    /* renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f5584t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ B3.a f5585u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S0(B3.a aVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f5585u = aVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        S0 s02 = new S0(this.f5585u, interfaceC1488d);
        s02.f5584t = obj;
        return s02;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        ((S0) create((InterfaceC0445f) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
        return t3.a.f14864n;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00d9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00df A[Catch: all -> 0x0029, TryCatch #4 {all -> 0x0029, blocks: (B:8:0x0020, B:11:0x00c5, B:15:0x00da, B:17:0x00df, B:20:0x00ea, B:22:0x00ff, B:24:0x010b, B:26:0x0115, B:31:0x014a, B:34:0x0154, B:39:0x015b, B:45:0x0173, B:47:0x017c, B:60:0x01a8, B:61:0x01ab, B:65:0x0124, B:72:0x0138, B:82:0x0042, B:85:0x0057, B:92:0x0097, B:98:0x00ac, B:108:0x01bc, B:109:0x01bf, B:41:0x0168, B:44:0x0170, B:56:0x01a3, B:57:0x01a6, B:43:0x016c, B:94:0x00a1, B:97:0x00a9, B:105:0x01b7, B:106:0x01ba), top: B:2:0x000a, inners: #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01ac A[LOOP:0: B:16:0x00dd->B:36:0x01ac, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0159 A[EDGE_INSN: B:37:0x0159->B:38:0x0159 BREAK  A[LOOP:0: B:16:0x00dd->B:36:0x01ac], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x015b A[Catch: all -> 0x0029, TRY_LEAVE, TryCatch #4 {all -> 0x0029, blocks: (B:8:0x0020, B:11:0x00c5, B:15:0x00da, B:17:0x00df, B:20:0x00ea, B:22:0x00ff, B:24:0x010b, B:26:0x0115, B:31:0x014a, B:34:0x0154, B:39:0x015b, B:45:0x0173, B:47:0x017c, B:60:0x01a8, B:61:0x01ab, B:65:0x0124, B:72:0x0138, B:82:0x0042, B:85:0x0057, B:92:0x0097, B:98:0x00ac, B:108:0x01bc, B:109:0x01bf, B:41:0x0168, B:44:0x0170, B:56:0x01a3, B:57:0x01a6, B:43:0x016c, B:94:0x00a1, B:97:0x00a9, B:105:0x01b7, B:106:0x01ba), top: B:2:0x000a, inners: #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0144  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x0194 -> B:10:0x0195). Please report as a decompilation issue!!! */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 455
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: N.S0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

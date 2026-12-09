package q;

import N3.InterfaceC0417w;
import s.C1424f0;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: q.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1329d extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public boolean f13762n;

    /* renamed from: o, reason: collision with root package name */
    public int f13763o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f13764p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C1424f0 f13765q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ long f13766r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ u.l f13767s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ C1354x f13768t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1329d(C1424f0 c1424f0, long j5, u.l lVar, C1354x c1354x, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f13765q = c1424f0;
        this.f13766r = j5;
        this.f13767s = lVar;
        this.f13768t = c1354x;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C1329d c1329d = new C1329d(this.f13765q, this.f13766r, this.f13767s, this.f13768t, interfaceC1488d);
        c1329d.f13764p = obj;
        return c1329d;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1329d) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00ac A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008a  */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q.C1329d.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

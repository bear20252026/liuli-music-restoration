package K;

import N3.InterfaceC0417w;
import p.C1242c;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: K.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0276s extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f4143n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1242c f4144o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ float f4145p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f4146q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C0279t f4147r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ u.k f4148s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0276s(C1242c c1242c, float f5, boolean z4, C0279t c0279t, u.k kVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f4144o = c1242c;
        this.f4145p = f5;
        this.f4146q = z4;
        this.f4147r = c0279t;
        this.f4148s = kVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C0276s(this.f4144o, this.f4145p, this.f4146q, this.f4147r, this.f4148s, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0276s) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x009b, code lost:
    
        if ((r1 instanceof u.f) != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b7, code lost:
    
        if ((r14 instanceof u.f) != false) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00dd A[RETURN] */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K.C0276s.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

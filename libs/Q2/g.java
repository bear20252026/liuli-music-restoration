package Q2;

import N3.InterfaceC0417w;
import V2.m;
import o3.z;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class g extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f6721n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ i f6722o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ V2.i f6723p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f6724q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ m f6725r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ K2.c f6726s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ T2.b f6727t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ k f6728u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar, V2.i iVar2, Object obj, m mVar, K2.c cVar, T2.b bVar, k kVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f6722o = iVar;
        this.f6723p = iVar2;
        this.f6724q = obj;
        this.f6725r = mVar;
        this.f6726s = cVar;
        this.f6727t = bVar;
        this.f6728u = kVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new g(this.f6722o, this.f6723p, this.f6724q, this.f6725r, this.f6726s, this.f6727t, this.f6728u, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((g) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c5  */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Q2.g.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

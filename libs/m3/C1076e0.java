package m3;

import N.InterfaceC0341a0;
import N3.InterfaceC0417w;
import e4.AbstractC0691c;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: m3.e0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1076e0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f12341n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0417w f12342o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12343p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12344q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12345r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12346s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12347t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1076e0(String str, S3.c cVar, InterfaceC0341a0 interfaceC0341a0, InterfaceC0341a0 interfaceC0341a02, InterfaceC0341a0 interfaceC0341a03, InterfaceC0341a0 interfaceC0341a04, InterfaceC0341a0 interfaceC0341a05, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f12341n = str;
        this.f12342o = cVar;
        this.f12343p = interfaceC0341a0;
        this.f12344q = interfaceC0341a02;
        this.f12345r = interfaceC0341a03;
        this.f12346s = interfaceC0341a04;
        this.f12347t = interfaceC0341a05;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        InterfaceC0341a0 interfaceC0341a0 = this.f12345r;
        return new C1076e0(this.f12341n, (S3.c) this.f12342o, this.f12343p, this.f12344q, interfaceC0341a0, this.f12346s, this.f12347t, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        C1076e0 c1076e0 = (C1076e0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2);
        o3.z zVar = o3.z.f13166a;
        c1076e0.invokeSuspend(zVar);
        return zVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        e3.d.a0(obj);
        if (!K3.o.u0(this.f12341n)) {
            AbstractC0691c.l((S3.c) this.f12342o, this.f12343p, this.f12344q, this.f12345r, this.f12346s, this.f12347t);
        }
        return o3.z.f13166a;
    }
}

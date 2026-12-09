package Q2;

import V2.m;
import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* loaded from: classes.dex */
public final class e extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public i f6706n;

    /* renamed from: o, reason: collision with root package name */
    public K2.b f6707o;

    /* renamed from: p, reason: collision with root package name */
    public V2.i f6708p;

    /* renamed from: q, reason: collision with root package name */
    public Object f6709q;

    /* renamed from: r, reason: collision with root package name */
    public m f6710r;

    /* renamed from: s, reason: collision with root package name */
    public K2.c f6711s;

    /* renamed from: t, reason: collision with root package name */
    public int f6712t;

    /* renamed from: u, reason: collision with root package name */
    public /* synthetic */ Object f6713u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ i f6714v;

    /* renamed from: w, reason: collision with root package name */
    public int f6715w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(i iVar, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f6714v = iVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f6713u = obj;
        this.f6715w |= Integer.MIN_VALUE;
        return this.f6714v.c(null, null, null, null, null, this);
    }
}

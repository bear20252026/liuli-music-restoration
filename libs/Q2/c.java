package Q2;

import C3.w;
import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* loaded from: classes.dex */
public final class c extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public i f6687n;

    /* renamed from: o, reason: collision with root package name */
    public V2.i f6688o;

    /* renamed from: p, reason: collision with root package name */
    public Object f6689p;

    /* renamed from: q, reason: collision with root package name */
    public Object f6690q;

    /* renamed from: r, reason: collision with root package name */
    public w f6691r;

    /* renamed from: s, reason: collision with root package name */
    public w f6692s;

    /* renamed from: t, reason: collision with root package name */
    public w f6693t;

    /* renamed from: u, reason: collision with root package name */
    public w f6694u;

    /* renamed from: v, reason: collision with root package name */
    public /* synthetic */ Object f6695v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ i f6696w;

    /* renamed from: x, reason: collision with root package name */
    public int f6697x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(i iVar, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f6696w = iVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f6695v = obj;
        this.f6697x |= Integer.MIN_VALUE;
        return i.b(this.f6696w, null, null, null, null, this);
    }
}

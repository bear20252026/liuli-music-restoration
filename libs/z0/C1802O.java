package z0;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* renamed from: z0.O, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1802O extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f17416n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1804Q f17417o;

    /* renamed from: p, reason: collision with root package name */
    public int f17418p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1802O(C1804Q c1804q, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f17417o = c1804q;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f17416n = obj;
        this.f17418p |= Integer.MIN_VALUE;
        this.f17417o.a(null, this);
        return t3.a.f14864n;
    }
}

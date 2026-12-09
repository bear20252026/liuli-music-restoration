package Q3;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* renamed from: Q3.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0450k extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f6841n;

    /* renamed from: o, reason: collision with root package name */
    public int f6842o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C0451l f6843p;

    /* renamed from: q, reason: collision with root package name */
    public Object f6844q;

    /* renamed from: r, reason: collision with root package name */
    public InterfaceC0445f f6845r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0450k(C0451l c0451l, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f6843p = c0451l;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f6841n = obj;
        this.f6842o |= Integer.MIN_VALUE;
        return this.f6843p.a(null, this);
    }
}

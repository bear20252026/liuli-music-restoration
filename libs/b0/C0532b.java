package b0;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* renamed from: b0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0532b extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public c f8610n;

    /* renamed from: o, reason: collision with root package name */
    public P3.c f8611o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f8612p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ c f8613q;

    /* renamed from: r, reason: collision with root package name */
    public int f8614r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0532b(c cVar, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f8613q = cVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f8612p = obj;
        this.f8614r |= Integer.MIN_VALUE;
        return this.f8613q.a(this);
    }
}

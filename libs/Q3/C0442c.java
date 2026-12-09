package Q3;

import L.C0328i;
import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* renamed from: Q3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0442c extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f6819n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0328i f6820o;

    /* renamed from: p, reason: collision with root package name */
    public int f6821p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0442c(C0328i c0328i, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f6820o = c0328i;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f6819n = obj;
        this.f6821p |= Integer.MIN_VALUE;
        return this.f6820o.g(null, this);
    }
}

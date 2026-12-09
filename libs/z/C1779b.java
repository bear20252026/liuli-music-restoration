package z;

import f0.C0700d;
import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* renamed from: z.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1779b extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public C0700d f17267n;

    /* renamed from: o, reason: collision with root package name */
    public Object[] f17268o;

    /* renamed from: p, reason: collision with root package name */
    public int f17269p;

    /* renamed from: q, reason: collision with root package name */
    public int f17270q;

    /* renamed from: r, reason: collision with root package name */
    public /* synthetic */ Object f17271r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ C1780c f17272s;

    /* renamed from: t, reason: collision with root package name */
    public int f17273t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1779b(C1780c c1780c, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f17272s = c1780c;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f17271r = obj;
        this.f17273t |= Integer.MIN_VALUE;
        return this.f17272s.a(null, this);
    }
}

package androidx.compose.foundation;

import B3.f;
import C3.m;
import N.C0364m;
import N.C0372q;
import Z.o;
import q.X;
import u.l;

/* loaded from: classes.dex */
public final class b extends m implements f {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ X f8291o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f8292p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String f8293q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ F0.f f8294r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ B3.a f8295s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(X x4, boolean z4, String str, F0.f fVar, B3.a aVar) {
        super(3);
        this.f8291o = x4;
        this.f8292p = z4;
        this.f8293q = str;
        this.f8294r = fVar;
        this.f8295s = aVar;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        C0372q c0372q = (C0372q) obj2;
        ((Number) obj3).intValue();
        c0372q.X(-1525724089);
        Object N4 = c0372q.N();
        if (N4 == C0364m.f5651a) {
            N4 = new l();
            c0372q.h0(N4);
        }
        l lVar = (l) N4;
        o i5 = d.a(Z.l.f7932b, lVar, this.f8291o).i(new ClickableElement(lVar, null, this.f8292p, this.f8293q, this.f8294r, this.f8295s));
        c0372q.q(false);
        return i5;
    }
}

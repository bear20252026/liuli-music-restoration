package e4;

import java.util.List;

/* loaded from: classes.dex */
public final class o extends C3.m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f9419o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ List f9420p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(int i5, List list) {
        super(0);
        this.f9419o = i5;
        this.f9420p = list;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f9419o) {
            case 0:
                return this.f9420p;
            default:
                Object obj = this.f9420p.get(2);
                C3.l.d(obj, "null cannot be cast to non-null type kotlin.Int");
                return (Integer) obj;
        }
    }
}

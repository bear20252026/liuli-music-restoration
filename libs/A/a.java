package A;

import C3.m;
import e.C0650c;
import o3.z;

/* loaded from: classes.dex */
public final class a extends m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f1o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f2p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f3q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i5, Object obj, boolean z4) {
        super(0);
        this.f1o = i5;
        this.f3q = obj;
        this.f2p = z4;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f1o) {
            case 0:
                ((B3.c) this.f3q).invoke(Boolean.valueOf(!this.f2p));
                return z.f13166a;
            case 1:
                C0650c c0650c = (C0650c) this.f3q;
                c0650c.f9126a = this.f2p;
                B3.a aVar = c0650c.f9128c;
                if (aVar != null) {
                    aVar.a();
                }
                return z.f13166a;
            default:
                if (this.f2p) {
                    ((B3.a) this.f3q).a();
                }
                return z.f13166a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(B3.a aVar, boolean z4) {
        super(0);
        this.f1o = 2;
        this.f2p = z4;
        this.f3q = aVar;
    }
}

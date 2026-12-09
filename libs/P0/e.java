package P0;

import C3.m;
import g0.AbstractC0739p;
import g0.P;
import o3.z;
import y0.K;
import y0.N;

/* loaded from: classes.dex */
public final class e extends m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f6394o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ long f6395p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f6396q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(int i5, long j5, Object obj) {
        super(0);
        this.f6394o = i5;
        this.f6396q = obj;
        this.f6395p = j5;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f6394o) {
            case 0:
                return ((P) ((AbstractC0739p) this.f6396q)).b(this.f6395p);
            default:
                N V0 = ((K) this.f6396q).a().V0();
                C3.l.c(V0);
                V0.b(this.f6395p);
                return z.f13166a;
        }
    }
}

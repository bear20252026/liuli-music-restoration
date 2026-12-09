package C;

import N.C0346d;
import N.C0372q;
import o3.InterfaceC1230e;

/* loaded from: classes.dex */
public final class L extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f760o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f761p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f762q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f763r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(G.P p4, boolean z4, int i5) {
        super(2);
        this.f760o = 0;
        this.f763r = p4;
        this.f761p = z4;
        this.f762q = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        int i5 = this.f760o;
        C0372q c0372q = (C0372q) obj;
        ((Number) obj2).intValue();
        switch (i5) {
            case 0:
                AbstractC0073f0.f((G.P) this.f763r, this.f761p, c0372q, C0346d.c0(this.f762q | 1));
                return o3.z.f13166a;
            case 1:
                m4.d.a(this.f761p, (B3.a) this.f763r, c0372q, this.f762q | 1);
                return o3.z.f13166a;
            default:
                m4.l.b(this.f761p, (B3.e) this.f763r, c0372q, this.f762q | 1);
                return o3.z.f13166a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ L(boolean z4, InterfaceC1230e interfaceC1230e, int i5, int i6) {
        super(2);
        this.f760o = i6;
        this.f761p = z4;
        this.f763r = interfaceC1230e;
        this.f762q = i5;
    }
}

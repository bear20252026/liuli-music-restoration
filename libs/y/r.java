package y;

import N3.AbstractC0419y;
import N3.InterfaceC0417w;

/* loaded from: classes.dex */
public final class r extends C3.m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f16900o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ D f16901p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0417w f16902q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(C1739d c1739d, S3.c cVar, int i5) {
        super(0);
        this.f16900o = i5;
        this.f16901p = c1739d;
        this.f16902q = cVar;
    }

    @Override // B3.a
    public final Object a() {
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        switch (this.f16900o) {
            case 0:
                C1739d c1739d = (C1739d) this.f16901p;
                S3.c cVar = (S3.c) this.f16902q;
                if (c1739d.a()) {
                    AbstractC0419y.s(cVar, null, null, new s(c1739d, null), 3);
                    z4 = true;
                } else {
                    z4 = false;
                }
                return Boolean.valueOf(z4);
            case 1:
                C1739d c1739d2 = (C1739d) this.f16901p;
                S3.c cVar2 = (S3.c) this.f16902q;
                if (c1739d2.c()) {
                    AbstractC0419y.s(cVar2, null, null, new t(c1739d2, null), 3);
                    z5 = true;
                } else {
                    z5 = false;
                }
                return Boolean.valueOf(z5);
            case 2:
                C1739d c1739d3 = (C1739d) this.f16901p;
                S3.c cVar3 = (S3.c) this.f16902q;
                if (c1739d3.a()) {
                    AbstractC0419y.s(cVar3, null, null, new s(c1739d3, null), 3);
                    z6 = true;
                } else {
                    z6 = false;
                }
                return Boolean.valueOf(z6);
            default:
                C1739d c1739d4 = (C1739d) this.f16901p;
                S3.c cVar4 = (S3.c) this.f16902q;
                if (c1739d4.c()) {
                    AbstractC0419y.s(cVar4, null, null, new t(c1739d4, null), 3);
                    z7 = true;
                } else {
                    z7 = false;
                }
                return Boolean.valueOf(z7);
        }
    }
}

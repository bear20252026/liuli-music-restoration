package q;

import f0.C0699c;
import w0.InterfaceC1650t;

/* renamed from: q.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1330d0 extends C3.m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f13769o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1334f0 f13770p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1330d0(C1334f0 c1334f0, int i5) {
        super(0);
        this.f13769o = i5;
        this.f13770p = c1334f0;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f13769o) {
            case 0:
                InterfaceC1650t interfaceC1650t = (InterfaceC1650t) this.f13770p.f13790N.getValue();
                return new C0699c(interfaceC1650t != null ? interfaceC1650t.Z(0L) : 9205357640488583168L);
            case 1:
                return new C0699c(this.f13770p.f13792P);
            default:
                this.f13770p.R0();
                return o3.z.f13166a;
        }
    }
}

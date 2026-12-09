package w0;

import java.util.Map;

/* renamed from: w0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1634d implements InterfaceC1617K {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16060a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16061b;

    /* renamed from: c, reason: collision with root package name */
    public final int f16062c;

    /* renamed from: d, reason: collision with root package name */
    public final Map f16063d;

    /* renamed from: e, reason: collision with root package name */
    public final B3.c f16064e = null;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ B3.c f16065f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1618L f16066g;

    public /* synthetic */ C1634d(int i5, int i6, Map map, B3.c cVar, InterfaceC1618L interfaceC1618L, int i7) {
        this.f16060a = i7;
        this.f16065f = cVar;
        this.f16066g = interfaceC1618L;
        this.f16061b = i5;
        this.f16062c = i6;
        this.f16063d = map;
    }

    @Override // w0.InterfaceC1617K
    public final int d() {
        switch (this.f16060a) {
            case 0:
                return this.f16062c;
            default:
                return this.f16062c;
        }
    }

    @Override // w0.InterfaceC1617K
    public final int l() {
        switch (this.f16060a) {
            case 0:
                return this.f16061b;
            default:
                return this.f16061b;
        }
    }

    @Override // w0.InterfaceC1617K
    public final Map m() {
        switch (this.f16060a) {
            case 0:
                return this.f16063d;
            default:
                return this.f16063d;
        }
    }

    @Override // w0.InterfaceC1617K
    public final void n() {
        switch (this.f16060a) {
            case 0:
                this.f16065f.invoke(((C1635e) this.f16066g).f16067n.f17062v);
                return;
            default:
                this.f16065f.invoke(((y0.M) this.f16066g).f17062v);
                return;
        }
    }

    @Override // w0.InterfaceC1617K
    public final B3.c o() {
        switch (this.f16060a) {
            case 0:
                return this.f16064e;
            default:
                return this.f16064e;
        }
    }
}

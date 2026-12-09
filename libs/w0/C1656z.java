package w0;

import java.util.Map;
import y0.C1766t;

/* renamed from: w0.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1656z implements InterfaceC1617K {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16100a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f16101b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f16102c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B3.c f16103d = null;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1607A f16104e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1612F f16105f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ B3.c f16106g;

    public C1656z(int i5, int i6, Map map, C1607A c1607a, C1612F c1612f, B3.c cVar) {
        this.f16100a = i5;
        this.f16101b = i6;
        this.f16102c = map;
        this.f16104e = c1607a;
        this.f16105f = c1612f;
        this.f16106g = cVar;
    }

    @Override // w0.InterfaceC1617K
    public final int d() {
        return this.f16101b;
    }

    @Override // w0.InterfaceC1617K
    public final int l() {
        return this.f16100a;
    }

    @Override // w0.InterfaceC1617K
    public final Map m() {
        return this.f16102c;
    }

    @Override // w0.InterfaceC1617K
    public final void n() {
        y0.N n5;
        boolean x4 = this.f16104e.x();
        B3.c cVar = this.f16106g;
        C1612F c1612f = this.f16105f;
        if (!x4 || (n5 = ((C1766t) c1612f.f16011n.I.f5730c).f17202Z) == null) {
            cVar.invoke(((C1766t) c1612f.f16011n.I.f5730c).f17062v);
        } else {
            cVar.invoke(n5.f17062v);
        }
    }

    @Override // w0.InterfaceC1617K
    public final B3.c o() {
        return this.f16103d;
    }
}

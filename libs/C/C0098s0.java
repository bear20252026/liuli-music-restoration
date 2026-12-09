package C;

import H0.C0205f;
import a.AbstractC0474a;
import java.util.List;

/* renamed from: C.s0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0098s0 {

    /* renamed from: a, reason: collision with root package name */
    public final C0205f f1017a;

    /* renamed from: b, reason: collision with root package name */
    public final H0.J f1018b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1019c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1020d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f1021e;

    /* renamed from: f, reason: collision with root package name */
    public final int f1022f;

    /* renamed from: g, reason: collision with root package name */
    public final T0.b f1023g;

    /* renamed from: h, reason: collision with root package name */
    public final M0.d f1024h;

    /* renamed from: i, reason: collision with root package name */
    public final List f1025i;

    /* renamed from: j, reason: collision with root package name */
    public H0.p f1026j;

    /* renamed from: k, reason: collision with root package name */
    public T0.k f1027k;

    public C0098s0(C0205f c0205f, H0.J j5, int i5, int i6, boolean z4, int i7, T0.b bVar, M0.d dVar, List list) {
        this.f1017a = c0205f;
        this.f1018b = j5;
        this.f1019c = i5;
        this.f1020d = i6;
        this.f1021e = z4;
        this.f1022f = i7;
        this.f1023g = bVar;
        this.f1024h = dVar;
        this.f1025i = list;
        if (i5 <= 0) {
            throw new IllegalArgumentException("no maxLines".toString());
        }
        if (i6 <= 0) {
            throw new IllegalArgumentException("no minLines".toString());
        }
        if (i6 > i5) {
            throw new IllegalArgumentException("minLines greater than maxLines".toString());
        }
    }

    public final void a(T0.k kVar) {
        H0.p pVar = this.f1026j;
        if (pVar == null || kVar != this.f1027k || pVar.b()) {
            this.f1027k = kVar;
            pVar = new H0.p(this.f1017a, AbstractC0474a.F(this.f1018b, kVar), this.f1025i, this.f1023g, this.f1024h);
        }
        this.f1026j = pVar;
    }
}

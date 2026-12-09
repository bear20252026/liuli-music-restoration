package o;

import p.InterfaceC1233B;

/* renamed from: o.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1209w {

    /* renamed from: a, reason: collision with root package name */
    public final Z.c f12970a;

    /* renamed from: b, reason: collision with root package name */
    public final B3.c f12971b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1233B f12972c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f12973d;

    public C1209w(Z.c cVar, B3.c cVar2, InterfaceC1233B interfaceC1233B, boolean z4) {
        this.f12970a = cVar;
        this.f12971b = cVar2;
        this.f12972c = interfaceC1233B;
        this.f12973d = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1209w)) {
            return false;
        }
        C1209w c1209w = (C1209w) obj;
        return C3.l.a(this.f12970a, c1209w.f12970a) && C3.l.a(this.f12971b, c1209w.f12971b) && C3.l.a(this.f12972c, c1209w.f12972c) && this.f12973d == c1209w.f12973d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f12973d) + ((this.f12972c.hashCode() + ((this.f12971b.hashCode() + (this.f12970a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ChangeSize(alignment=" + this.f12970a + ", size=" + this.f12971b + ", animationSpec=" + this.f12972c + ", clip=" + this.f12973d + ')';
    }
}

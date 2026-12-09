package s;

import N3.AbstractC0416v;
import N3.C0403h;
import N3.InterfaceC0401f;
import p.AbstractC1254i;
import z.C1782e;

/* renamed from: s.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1429i {

    /* renamed from: a, reason: collision with root package name */
    public final B3.a f14473a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0401f f14474b;

    public C1429i(C1782e c1782e, C0403h c0403h) {
        this.f14473a = c1782e;
        this.f14474b = c0403h;
    }

    public final String toString() {
        InterfaceC0401f interfaceC0401f = this.f14474b;
        AbstractC1254i.b(interfaceC0401f.getContext().i(AbstractC0416v.f6103o));
        StringBuilder sb = new StringBuilder("Request@");
        int hashCode = hashCode();
        android.support.v4.media.session.b.h(16);
        String num = Integer.toString(hashCode, 16);
        C3.l.e(num, "toString(this, checkRadix(radix))");
        sb.append(num);
        sb.append("(currentBounds()=");
        sb.append(this.f14473a.a());
        sb.append(", continuation=");
        sb.append(interfaceC0401f);
        sb.append(')');
        return sb.toString();
    }
}

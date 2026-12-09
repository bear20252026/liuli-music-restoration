package K;

import N.C0372q;
import v.AbstractC1569o;

/* renamed from: K.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0256l extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ float f4035o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ float f4036p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0256l(float f5, float f6) {
        super(2);
        this.f4035o = f5;
        this.f4036p = f6;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        C0372q c0372q = (C0372q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
            c0372q.S();
        } else {
            AbstractC1569o.a(androidx.compose.foundation.layout.d.l(Z.l.f7932b, this.f4035o, this.f4036p), c0372q, 0);
        }
        return o3.z.f13166a;
    }
}

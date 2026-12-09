package h0;

import m.AbstractC1004i;
import m.C1011p;

/* renamed from: h0.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0765h {

    /* renamed from: a, reason: collision with root package name */
    public static final C1011p f9828a;

    static {
        C0774q c0774q = C0761d.f9802c;
        int i5 = c0774q.f9799c;
        C0764g c0764g = new C0764g(c0774q, c0774q, 1);
        C0769l c0769l = C0761d.f9819t;
        int i6 = c0769l.f9799c << 6;
        int i7 = c0774q.f9799c;
        int i8 = i6 | i7;
        C0764g c0764g2 = new C0764g(c0774q, c0769l, 0);
        int i9 = (i7 << 6) | c0769l.f9799c;
        C0764g c0764g3 = new C0764g(c0769l, c0774q, 0);
        C1011p c1011p = AbstractC1004i.f11570a;
        C1011p c1011p2 = new C1011p();
        c1011p2.i(i5 | (i5 << 6), c0764g);
        c1011p2.i(i8, c0764g2);
        c1011p2.i(i9, c0764g3);
        f9828a = c1011p2;
    }
}

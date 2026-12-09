package U2;

import C3.l;
import K3.o;
import android.graphics.Bitmap;
import e4.AbstractC0691c;
import e4.C0692d;
import e4.D;
import e4.q;
import e4.v;
import java.util.regex.Pattern;
import o3.g;
import o3.h;
import p3.AbstractC1291E;
import r4.A;
import r4.B;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final g f7253a;

    /* renamed from: b, reason: collision with root package name */
    public final g f7254b;

    /* renamed from: c, reason: collision with root package name */
    public final long f7255c;

    /* renamed from: d, reason: collision with root package name */
    public final long f7256d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f7257e;

    /* renamed from: f, reason: collision with root package name */
    public final q f7258f;

    public b(B b5) {
        h hVar = h.f13143o;
        final int i5 = 0;
        this.f7253a = AbstractC1291E.t(hVar, new B3.a(this) { // from class: U2.a

            /* renamed from: o, reason: collision with root package name */
            public final /* synthetic */ b f7252o;

            {
                this.f7252o = this;
            }

            @Override // B3.a
            public final Object a() {
                b bVar = this.f7252o;
                switch (i5) {
                    case 0:
                        C0692d c0692d = C0692d.f9359n;
                        return AbstractC0691c.w(bVar.f7258f);
                    default:
                        String a5 = bVar.f7258f.a("Content-Type");
                        if (a5 == null) {
                            return null;
                        }
                        Pattern pattern = v.f9445c;
                        try {
                            return e3.d.M(a5);
                        } catch (IllegalArgumentException unused) {
                            return null;
                        }
                }
            }
        });
        final int i6 = 1;
        this.f7254b = AbstractC1291E.t(hVar, new B3.a(this) { // from class: U2.a

            /* renamed from: o, reason: collision with root package name */
            public final /* synthetic */ b f7252o;

            {
                this.f7252o = this;
            }

            @Override // B3.a
            public final Object a() {
                b bVar = this.f7252o;
                switch (i6) {
                    case 0:
                        C0692d c0692d = C0692d.f9359n;
                        return AbstractC0691c.w(bVar.f7258f);
                    default:
                        String a5 = bVar.f7258f.a("Content-Type");
                        if (a5 == null) {
                            return null;
                        }
                        Pattern pattern = v.f9445c;
                        try {
                            return e3.d.M(a5);
                        } catch (IllegalArgumentException unused) {
                            return null;
                        }
                }
            }
        });
        this.f7255c = Long.parseLong(b5.E(Long.MAX_VALUE));
        this.f7256d = Long.parseLong(b5.E(Long.MAX_VALUE));
        this.f7257e = Integer.parseInt(b5.E(Long.MAX_VALUE)) > 0;
        int parseInt = Integer.parseInt(b5.E(Long.MAX_VALUE));
        L1.c cVar = new L1.c(2);
        for (int i7 = 0; i7 < parseInt; i7++) {
            String E4 = b5.E(Long.MAX_VALUE);
            Bitmap.Config[] configArr = Z2.e.f8010a;
            int r02 = o.r0(E4, ':', 0, false, 6);
            if (r02 != -1) {
                String substring = E4.substring(0, r02);
                l.e(substring, "substring(...)");
                String obj = o.N0(substring).toString();
                String substring2 = E4.substring(r02 + 1);
                l.e(substring2, "substring(...)");
                cVar.g(obj, substring2);
            } else {
                throw new IllegalArgumentException("Unexpected header: ".concat(E4).toString());
            }
        }
        this.f7258f = cVar.i();
    }

    public final void a(A a5) {
        a5.M(this.f7255c);
        a5.w(10);
        a5.M(this.f7256d);
        a5.w(10);
        a5.M(this.f7257e ? 1L : 0L);
        a5.w(10);
        q qVar = this.f7258f;
        a5.M(qVar.size());
        a5.w(10);
        int size = qVar.size();
        for (int i5 = 0; i5 < size; i5++) {
            a5.K(qVar.d(i5));
            a5.K(": ");
            a5.K(qVar.g(i5));
            a5.w(10);
        }
    }

    public b(D d5) {
        h hVar = h.f13143o;
        final int i5 = 0;
        this.f7253a = AbstractC1291E.t(hVar, new B3.a(this) { // from class: U2.a

            /* renamed from: o, reason: collision with root package name */
            public final /* synthetic */ b f7252o;

            {
                this.f7252o = this;
            }

            @Override // B3.a
            public final Object a() {
                b bVar = this.f7252o;
                switch (i5) {
                    case 0:
                        C0692d c0692d = C0692d.f9359n;
                        return AbstractC0691c.w(bVar.f7258f);
                    default:
                        String a5 = bVar.f7258f.a("Content-Type");
                        if (a5 == null) {
                            return null;
                        }
                        Pattern pattern = v.f9445c;
                        try {
                            return e3.d.M(a5);
                        } catch (IllegalArgumentException unused) {
                            return null;
                        }
                }
            }
        });
        final int i6 = 1;
        this.f7254b = AbstractC1291E.t(hVar, new B3.a(this) { // from class: U2.a

            /* renamed from: o, reason: collision with root package name */
            public final /* synthetic */ b f7252o;

            {
                this.f7252o = this;
            }

            @Override // B3.a
            public final Object a() {
                b bVar = this.f7252o;
                switch (i6) {
                    case 0:
                        C0692d c0692d = C0692d.f9359n;
                        return AbstractC0691c.w(bVar.f7258f);
                    default:
                        String a5 = bVar.f7258f.a("Content-Type");
                        if (a5 == null) {
                            return null;
                        }
                        Pattern pattern = v.f9445c;
                        try {
                            return e3.d.M(a5);
                        } catch (IllegalArgumentException unused) {
                            return null;
                        }
                }
            }
        });
        this.f7255c = d5.f9328x;
        this.f7256d = d5.f9329y;
        this.f7257e = d5.f9322r != null;
        this.f7258f = d5.f9323s;
    }
}

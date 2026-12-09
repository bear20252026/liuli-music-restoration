package j0;

import B2.b0;
import J.E;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import e1.AbstractC0672c;
import f0.AbstractC0697a;
import f0.C0699c;
import f0.C0700d;
import f0.C0701e;
import f0.C0702f;
import g0.C0732i;
import g0.F;
import g0.G;
import g0.H;
import g0.I;
import g0.J;
import i0.AbstractC0810c;
import m.AbstractC0992F;
import m.C0987A;
import x1.q;

/* renamed from: j0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0839b {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0841d f10223a;

    /* renamed from: f, reason: collision with root package name */
    public Outline f10228f;

    /* renamed from: j, reason: collision with root package name */
    public float f10232j;

    /* renamed from: k, reason: collision with root package name */
    public I f10233k;

    /* renamed from: l, reason: collision with root package name */
    public J f10234l;

    /* renamed from: m, reason: collision with root package name */
    public C0732i f10235m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f10236n;

    /* renamed from: o, reason: collision with root package name */
    public q f10237o;

    /* renamed from: p, reason: collision with root package name */
    public int f10238p;

    /* renamed from: r, reason: collision with root package name */
    public boolean f10240r;

    /* renamed from: s, reason: collision with root package name */
    public long f10241s;

    /* renamed from: t, reason: collision with root package name */
    public long f10242t;

    /* renamed from: u, reason: collision with root package name */
    public long f10243u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f10244v;

    /* renamed from: w, reason: collision with root package name */
    public RectF f10245w;

    /* renamed from: b, reason: collision with root package name */
    public T0.b f10224b = AbstractC0810c.f9977a;

    /* renamed from: c, reason: collision with root package name */
    public T0.k f10225c = T0.k.f7205n;

    /* renamed from: d, reason: collision with root package name */
    public B3.c f10226d = C0838a.f10220p;

    /* renamed from: e, reason: collision with root package name */
    public final b0 f10227e = new b0(21, this);

    /* renamed from: g, reason: collision with root package name */
    public boolean f10229g = true;

    /* renamed from: h, reason: collision with root package name */
    public long f10230h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f10231i = 9205357640488583168L;

    /* renamed from: q, reason: collision with root package name */
    public final E f10239q = new Object();

    static {
        int i5 = j.f10326a;
        int i6 = j.f10326a;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [J.E, java.lang.Object] */
    public C0839b(InterfaceC0841d interfaceC0841d) {
        this.f10223a = interfaceC0841d;
        interfaceC0841d.z(false);
        this.f10241s = 0L;
        this.f10242t = 0L;
        this.f10243u = 9205357640488583168L;
    }

    public final void a() {
        Outline outline;
        if (this.f10229g) {
            boolean z4 = this.f10244v;
            Outline outline2 = null;
            InterfaceC0841d interfaceC0841d = this.f10223a;
            if (z4 || interfaceC0841d.H() > 0.0f) {
                J j5 = this.f10234l;
                if (j5 != null) {
                    RectF rectF = this.f10245w;
                    if (rectF == null) {
                        rectF = new RectF();
                        this.f10245w = rectF;
                    }
                    boolean z5 = j5 instanceof C0732i;
                    if (!z5) {
                        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                    }
                    Path path = ((C0732i) j5).f9667a;
                    path.computeBounds(rectF, false);
                    int i5 = Build.VERSION.SDK_INT;
                    if (i5 > 28 || ((C0732i) j5).f9667a.isConvex()) {
                        outline = this.f10228f;
                        if (outline == null) {
                            outline = new Outline();
                            this.f10228f = outline;
                        }
                        if (i5 >= 30) {
                            k.f10327a.a(outline, j5);
                        } else {
                            if (!z5) {
                                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                            }
                            outline.setConvexPath(path);
                        }
                        this.f10236n = !outline.canClip();
                    } else {
                        Outline outline3 = this.f10228f;
                        if (outline3 != null) {
                            outline3.setEmpty();
                        }
                        this.f10236n = true;
                        interfaceC0841d.getClass();
                        outline = null;
                    }
                    this.f10234l = j5;
                    if (outline != null) {
                        outline.setAlpha(interfaceC0841d.a());
                        outline2 = outline;
                    }
                    interfaceC0841d.v(outline2, q0.c.d(Math.round(rectF.width()), Math.round(rectF.height())));
                    if (this.f10236n && this.f10244v) {
                        interfaceC0841d.z(false);
                        interfaceC0841d.h();
                    } else {
                        interfaceC0841d.z(this.f10244v);
                    }
                } else {
                    interfaceC0841d.z(this.f10244v);
                    Outline outline4 = this.f10228f;
                    if (outline4 == null) {
                        outline4 = new Outline();
                        this.f10228f = outline4;
                    }
                    long U4 = q0.c.U(this.f10242t);
                    long j6 = this.f10230h;
                    long j7 = this.f10231i;
                    long j8 = j7 == 9205357640488583168L ? U4 : j7;
                    outline4.setRoundRect(Math.round(C0699c.d(j6)), Math.round(C0699c.e(j6)), Math.round(C0702f.d(j8) + C0699c.d(j6)), Math.round(C0702f.b(j8) + C0699c.e(j6)), this.f10232j);
                    outline4.setAlpha(interfaceC0841d.a());
                    interfaceC0841d.v(outline4, (Math.round(C0702f.d(j8)) << 32) | (Math.round(C0702f.b(j8)) & 4294967295L));
                }
            } else {
                interfaceC0841d.z(false);
                interfaceC0841d.v(null, 0L);
            }
        }
        this.f10229g = false;
    }

    public final void b() {
        if (this.f10240r && this.f10238p == 0) {
            E e5 = this.f10239q;
            C0839b c0839b = (C0839b) e5.f3253b;
            if (c0839b != null) {
                c0839b.d();
                e5.f3253b = null;
            }
            C0987A c0987a = (C0987A) e5.f3255d;
            if (c0987a != null) {
                Object[] objArr = c0987a.f11533b;
                long[] jArr = c0987a.f11532a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i5 = 0;
                    while (true) {
                        long j5 = jArr[i5];
                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i6 = 8 - ((~(i5 - length)) >>> 31);
                            for (int i7 = 0; i7 < i6; i7++) {
                                if ((255 & j5) < 128) {
                                    ((C0839b) objArr[(i5 << 3) + i7]).d();
                                }
                                j5 >>= 8;
                            }
                            if (i6 != 8) {
                                break;
                            }
                        }
                        if (i5 == length) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                }
                c0987a.b();
            }
            this.f10223a.h();
        }
    }

    public final I c() {
        I g5;
        I i5 = this.f10233k;
        J j5 = this.f10234l;
        if (i5 != null) {
            return i5;
        }
        if (j5 != null) {
            F f5 = new F(j5);
            this.f10233k = f5;
            return f5;
        }
        long U4 = q0.c.U(this.f10242t);
        long j6 = this.f10230h;
        long j7 = this.f10231i;
        if (j7 != 9205357640488583168L) {
            U4 = j7;
        }
        float d5 = C0699c.d(j6);
        float e5 = C0699c.e(j6);
        float d6 = C0702f.d(U4) + d5;
        float b5 = C0702f.b(U4) + e5;
        float f6 = this.f10232j;
        if (f6 > 0.0f) {
            long b6 = AbstractC0672c.b(f6, f6);
            long b7 = AbstractC0672c.b(AbstractC0697a.b(b6), AbstractC0697a.c(b6));
            g5 = new H(new C0701e(d5, e5, d6, b5, b7, b7, b7, b7));
        } else {
            g5 = new G(new C0700d(d5, e5, d6, b5));
        }
        this.f10233k = g5;
        return g5;
    }

    public final void d() {
        this.f10238p--;
        b();
    }

    public final void e() {
        E e5 = this.f10239q;
        e5.f3254c = (C0839b) e5.f3253b;
        C0987A c0987a = (C0987A) e5.f3255d;
        if (c0987a != null && c0987a.h()) {
            C0987A c0987a2 = (C0987A) e5.f3256e;
            if (c0987a2 == null) {
                int i5 = AbstractC0992F.f11541a;
                c0987a2 = new C0987A();
                e5.f3256e = c0987a2;
            }
            c0987a2.i(c0987a);
            c0987a.b();
        }
        e5.f3252a = true;
        this.f10223a.x(this.f10224b, this.f10225c, this, this.f10227e);
        e5.f3252a = false;
        C0839b c0839b = (C0839b) e5.f3254c;
        if (c0839b != null) {
            c0839b.d();
        }
        C0987A c0987a3 = (C0987A) e5.f3256e;
        if (c0987a3 == null || !c0987a3.h()) {
            return;
        }
        Object[] objArr = c0987a3.f11533b;
        long[] jArr = c0987a3.f11532a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i6 = 0;
            while (true) {
                long j5 = jArr[i6];
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i7 = 8 - ((~(i6 - length)) >>> 31);
                    for (int i8 = 0; i8 < i7; i8++) {
                        if ((255 & j5) < 128) {
                            ((C0839b) objArr[(i6 << 3) + i8]).d();
                        }
                        j5 >>= 8;
                    }
                    if (i7 != 8) {
                        break;
                    }
                }
                if (i6 == length) {
                    break;
                } else {
                    i6++;
                }
            }
        }
        c0987a3.b();
    }

    public final void f(float f5) {
        InterfaceC0841d interfaceC0841d = this.f10223a;
        if (interfaceC0841d.a() == f5) {
            return;
        }
        interfaceC0841d.c(f5);
    }

    public final void g(long j5, long j6, float f5) {
        if (C0699c.b(this.f10230h, j5) && C0702f.a(this.f10231i, j6) && this.f10232j == f5 && this.f10234l == null) {
            return;
        }
        this.f10233k = null;
        this.f10234l = null;
        this.f10229g = true;
        this.f10236n = false;
        this.f10230h = j5;
        this.f10231i = j6;
        this.f10232j = f5;
        a();
    }
}

package x1;

import A1.InterfaceC0006g;
import A1.InterfaceC0007h;
import A2.q0;
import F1.C0156j;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import g0.AbstractC0731h;
import g0.C0735l;
import g0.L;
import g0.Y;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class q implements InterfaceC0006g {

    /* renamed from: r, reason: collision with root package name */
    public static q f16698r;

    /* renamed from: n, reason: collision with root package name */
    public int f16699n;

    /* renamed from: o, reason: collision with root package name */
    public Object f16700o;

    /* renamed from: p, reason: collision with root package name */
    public Object f16701p;

    /* renamed from: q, reason: collision with root package name */
    public Object f16702q;

    public q(Paint paint) {
        this.f16700o = paint;
        this.f16699n = 3;
    }

    public static void a(q qVar, int i5) {
        synchronized (qVar.f16702q) {
            try {
                if (qVar.f16699n == i5) {
                    return;
                }
                qVar.f16699n = i5;
                Iterator it = ((CopyOnWriteArrayList) qVar.f16701p).iterator();
                while (it.hasNext()) {
                    WeakReference weakReference = (WeakReference) it.next();
                    N1.f fVar = (N1.f) weakReference.get();
                    if (fVar != null) {
                        fVar.a(i5);
                    } else {
                        ((CopyOnWriteArrayList) qVar.f16701p).remove(weakReference);
                    }
                }
            } finally {
            }
        }
    }

    public static synchronized q d(Context context) {
        q qVar;
        synchronized (q.class) {
            try {
                if (f16698r == null) {
                    f16698r = new q(context);
                }
                qVar = f16698r;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qVar;
    }

    public q0 b() {
        return new q0((String) this.f16700o, (CharSequence) this.f16701p, this.f16699n, (Bundle) this.f16702q);
    }

    @Override // A1.InterfaceC0006g
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public B1.e l() {
        InterfaceC0006g interfaceC0006g = (InterfaceC0006g) this.f16702q;
        InterfaceC0007h l5 = interfaceC0006g != null ? interfaceC0006g.l() : null;
        int i5 = this.f16699n;
        B1.b bVar = (B1.b) this.f16700o;
        bVar.getClass();
        return new B1.e(bVar, l5, ((A1.v) this.f16701p).l(), l5 != null ? new B1.d(bVar) : null, i5);
    }

    public int e() {
        int i5;
        synchronized (this.f16702q) {
            i5 = this.f16699n;
        }
        return i5;
    }

    public int f() {
        Paint.Cap strokeCap = ((Paint) this.f16700o).getStrokeCap();
        int i5 = strokeCap == null ? -1 : AbstractC0731h.f9665a[strokeCap.ordinal()];
        if (i5 == 1) {
            return 0;
        }
        if (i5 != 2) {
            return i5 != 3 ? 0 : 2;
        }
        return 1;
    }

    public int g() {
        Paint.Join strokeJoin = ((Paint) this.f16700o).getStrokeJoin();
        int i5 = strokeJoin == null ? -1 : AbstractC0731h.f9666b[strokeJoin.ordinal()];
        if (i5 == 1) {
            return 0;
        }
        if (i5 != 2) {
            return i5 != 3 ? 0 : 1;
        }
        return 2;
    }

    public void h(float f5) {
        ((Paint) this.f16700o).setAlpha((int) Math.rint(f5 * 255.0f));
    }

    public void i(int i5) {
        if (L.p(this.f16699n, i5)) {
            return;
        }
        this.f16699n = i5;
        int i6 = Build.VERSION.SDK_INT;
        Paint paint = (Paint) this.f16700o;
        if (i6 >= 29) {
            Y.f9654a.a(paint, i5);
        } else {
            paint.setXfermode(new PorterDuffXfermode(L.J(i5)));
        }
    }

    public void j(long j5) {
        ((Paint) this.f16700o).setColor(L.G(j5));
    }

    public void k(C0735l c0735l) {
        this.f16702q = c0735l;
        ((Paint) this.f16700o).setColorFilter(c0735l != null ? c0735l.f9671a : null);
    }

    public void m(Bundle bundle) {
        this.f16702q = bundle;
    }

    public void n(int i5) {
        ((Paint) this.f16700o).setFilterBitmap(!L.r(i5, 0));
    }

    public void o(Shader shader) {
        this.f16701p = shader;
        ((Paint) this.f16700o).setShader(shader);
    }

    public void p(int i5) {
        ((Paint) this.f16700o).setStrokeCap(L.s(i5, 2) ? Paint.Cap.SQUARE : L.s(i5, 1) ? Paint.Cap.ROUND : L.s(i5, 0) ? Paint.Cap.BUTT : Paint.Cap.BUTT);
    }

    public void q(int i5) {
        ((Paint) this.f16700o).setStrokeJoin(L.t(i5, 0) ? Paint.Join.MITER : L.t(i5, 2) ? Paint.Join.BEVEL : L.t(i5, 1) ? Paint.Join.ROUND : Paint.Join.MITER);
    }

    public void r(float f5) {
        ((Paint) this.f16700o).setStrokeWidth(f5);
    }

    public void s(int i5) {
        ((Paint) this.f16700o).setStyle(i5 == 1 ? Paint.Style.STROKE : Paint.Style.FILL);
    }

    public q(Context context) {
        this.f16700o = new Handler(Looper.getMainLooper());
        this.f16701p = new CopyOnWriteArrayList();
        this.f16702q = new Object();
        this.f16699n = 0;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new C0156j(3, this), intentFilter);
    }
}

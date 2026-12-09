package y0;

import android.os.Handler;
import java.util.ArrayList;
import java.util.Iterator;
import m.C0993G;
import m.C1000e;
import z2.u1;

/* loaded from: classes.dex */
public final class T {

    /* renamed from: a, reason: collision with root package name */
    public int f17083a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f17084b;

    /* renamed from: c, reason: collision with root package name */
    public Object f17085c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public Object f17086d = new C0993G(0);

    /* renamed from: e, reason: collision with root package name */
    public Object f17087e;

    /* renamed from: f, reason: collision with root package name */
    public Object f17088f;

    public boolean a(int i5, int i6) {
        P.d dVar = (P.d) this.f17086d;
        int i7 = this.f17083a;
        Z.m mVar = (Z.m) dVar.f6365n[i5 + i7];
        Z.m mVar2 = (Z.m) ((P.d) this.f17087e).f6365n[i7 + i6];
        U u4 = V.f17089a;
        return C3.l.a(mVar, mVar2) || Z.a.a(mVar, mVar2);
    }

    public int b() {
        int i5;
        synchronized (this.f17085c) {
            i5 = this.f17083a;
            this.f17083a = i5 + 1;
        }
        return i5;
    }

    public void c() {
        ArrayList arrayList;
        synchronized (this.f17085c) {
            try {
                this.f17084b = true;
                arrayList = new ArrayList(((C1000e) this.f17086d).values());
                ((C1000e) this.f17086d).clear();
                if (((Runnable) this.f17087e) != null) {
                    Handler handler = (Handler) this.f17088f;
                    handler.getClass();
                    handler.post((Runnable) this.f17087e);
                    this.f17087e = null;
                    this.f17088f = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((u1) it.next()).n();
        }
    }

    public void d(int i5, Object obj) {
        synchronized (this.f17085c) {
            try {
                u1 u1Var = (u1) ((C1000e) this.f17086d).remove(Integer.valueOf(i5));
                if (u1Var != null) {
                    if (u1Var.f18262v.getClass() == obj.getClass()) {
                        u1Var.l(obj);
                    } else {
                        x1.c.x("SequencedFutureManager", "Type mismatch, expected " + u1Var.f18262v.getClass() + ", but was " + obj.getClass());
                    }
                }
                if (((Runnable) this.f17087e) != null && ((C1000e) this.f17086d).isEmpty()) {
                    c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

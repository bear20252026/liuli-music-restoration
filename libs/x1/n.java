package x1;

import D1.h0;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import u1.C1527n;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final t f16688a;

    /* renamed from: b, reason: collision with root package name */
    public final v f16689b;

    /* renamed from: c, reason: collision with root package name */
    public final l f16690c;

    /* renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArraySet f16691d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayDeque f16692e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayDeque f16693f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f16694g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f16695h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f16696i;

    public n(Looper looper, t tVar, l lVar) {
        this(new CopyOnWriteArraySet(), looper, tVar, lVar, true);
    }

    public final void a(Object obj) {
        obj.getClass();
        synchronized (this.f16694g) {
            try {
                if (this.f16695h) {
                    return;
                }
                this.f16691d.add(new m(obj));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        g();
        ArrayDeque arrayDeque = this.f16693f;
        if (arrayDeque.isEmpty()) {
            return;
        }
        v vVar = this.f16689b;
        if (!vVar.f16715a.hasMessages(1)) {
            vVar.getClass();
            u b5 = v.b();
            b5.f16713a = vVar.f16715a.obtainMessage(1);
            vVar.getClass();
            Message message = b5.f16713a;
            message.getClass();
            vVar.f16715a.sendMessageAtFrontOfQueue(message);
            b5.a();
        }
        ArrayDeque arrayDeque2 = this.f16692e;
        boolean z4 = !arrayDeque2.isEmpty();
        arrayDeque2.addAll(arrayDeque);
        arrayDeque.clear();
        if (z4) {
            return;
        }
        while (!arrayDeque2.isEmpty()) {
            ((Runnable) arrayDeque2.peekFirst()).run();
            arrayDeque2.removeFirst();
        }
    }

    public final void c(int i5, k kVar) {
        g();
        this.f16693f.add(new h0(new CopyOnWriteArraySet(this.f16691d), i5, kVar, 5));
    }

    public final void d() {
        g();
        synchronized (this.f16694g) {
            this.f16695h = true;
        }
        Iterator it = this.f16691d.iterator();
        while (it.hasNext()) {
            m mVar = (m) it.next();
            l lVar = this.f16690c;
            mVar.f16687d = true;
            if (mVar.f16686c) {
                mVar.f16686c = false;
                lVar.k(mVar.f16684a, mVar.f16685b.d());
            }
        }
        this.f16691d.clear();
    }

    public final void e(Object obj) {
        g();
        CopyOnWriteArraySet copyOnWriteArraySet = this.f16691d;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            m mVar = (m) it.next();
            if (mVar.f16684a.equals(obj)) {
                mVar.f16687d = true;
                if (mVar.f16686c) {
                    mVar.f16686c = false;
                    C1527n d5 = mVar.f16685b.d();
                    this.f16690c.k(mVar.f16684a, d5);
                }
                copyOnWriteArraySet.remove(mVar);
            }
        }
    }

    public final void f(int i5, k kVar) {
        c(i5, kVar);
        b();
    }

    public final void g() {
        if (this.f16696i) {
            c.i(Thread.currentThread() == this.f16689b.f16715a.getLooper().getThread());
        }
    }

    public n(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, t tVar, l lVar, boolean z4) {
        this.f16688a = tVar;
        this.f16691d = copyOnWriteArraySet;
        this.f16690c = lVar;
        this.f16694g = new Object();
        this.f16692e = new ArrayDeque();
        this.f16693f = new ArrayDeque();
        this.f16689b = tVar.a(looper, new j(0, this));
        this.f16696i = z4;
    }
}

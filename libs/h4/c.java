package h4;

import C3.l;
import d.F;
import e3.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final d f9953a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9954b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f9955c;

    /* renamed from: d, reason: collision with root package name */
    public a f9956d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f9957e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f9958f;

    public c(d dVar, String str) {
        l.f(dVar, "taskRunner");
        l.f(str, "name");
        this.f9953a = dVar;
        this.f9954b = str;
        this.f9957e = new ArrayList();
    }

    public final void a() {
        byte[] bArr = f4.b.f9556a;
        synchronized (this.f9953a) {
            if (b()) {
                this.f9953a.e(this);
            }
        }
    }

    public final boolean b() {
        a aVar = this.f9956d;
        if (aVar != null && aVar.f9948b) {
            this.f9958f = true;
        }
        ArrayList arrayList = this.f9957e;
        boolean z4 = false;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            if (((a) arrayList.get(size)).f9948b) {
                a aVar2 = (a) arrayList.get(size);
                F f5 = d.f9959h;
                if (d.f9961j.isLoggable(Level.FINE)) {
                    g.o(aVar2, this, "canceled");
                }
                arrayList.remove(size);
                z4 = true;
            }
        }
        return z4;
    }

    public final void c(a aVar, long j5) {
        l.f(aVar, "task");
        synchronized (this.f9953a) {
            if (!this.f9955c) {
                if (d(aVar, j5, false)) {
                    this.f9953a.e(this);
                }
            } else if (aVar.f9948b) {
                d.f9959h.getClass();
                if (d.f9961j.isLoggable(Level.FINE)) {
                    g.o(aVar, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                d.f9959h.getClass();
                if (d.f9961j.isLoggable(Level.FINE)) {
                    g.o(aVar, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    public final boolean d(a aVar, long j5, boolean z4) {
        l.f(aVar, "task");
        c cVar = aVar.f9949c;
        if (cVar != this) {
            if (cVar != null) {
                throw new IllegalStateException("task is in multiple queues".toString());
            }
            aVar.f9949c = this;
        }
        this.f9953a.f9962a.getClass();
        long nanoTime = System.nanoTime();
        long j6 = nanoTime + j5;
        ArrayList arrayList = this.f9957e;
        int indexOf = arrayList.indexOf(aVar);
        if (indexOf != -1) {
            if (aVar.f9950d <= j6) {
                F f5 = d.f9959h;
                if (d.f9961j.isLoggable(Level.FINE)) {
                    g.o(aVar, this, "already scheduled");
                }
                return false;
            }
            arrayList.remove(indexOf);
        }
        aVar.f9950d = j6;
        F f6 = d.f9959h;
        if (d.f9961j.isLoggable(Level.FINE)) {
            g.o(aVar, this, z4 ? "run again after ".concat(g.z(j6 - nanoTime)) : "scheduled after ".concat(g.z(j6 - nanoTime)));
        }
        Iterator it = arrayList.iterator();
        int i5 = 0;
        while (true) {
            if (!it.hasNext()) {
                i5 = -1;
                break;
            }
            if (((a) it.next()).f9950d - nanoTime > j5) {
                break;
            }
            i5++;
        }
        if (i5 == -1) {
            i5 = arrayList.size();
        }
        arrayList.add(i5, aVar);
        return i5 == 0;
    }

    public final void e() {
        byte[] bArr = f4.b.f9556a;
        synchronized (this.f9953a) {
            this.f9955c = true;
            if (b()) {
                this.f9953a.e(this);
            }
        }
    }

    public final String toString() {
        return this.f9954b;
    }
}

package S3;

import N3.AbstractC0413s;
import N3.AbstractC0419y;
import N3.C0411p;
import N3.C0412q;
import N3.C0414t;
import N3.InterfaceC0415u;
import N3.P;
import N3.Y;
import N3.o0;
import N3.p0;
import N3.v0;
import e1.AbstractC0672c;
import f1.AbstractC0703a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import s3.InterfaceC1488d;
import s3.InterfaceC1493i;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: b, reason: collision with root package name */
    public static final Q1.n f7133b;

    /* renamed from: c, reason: collision with root package name */
    public static final Q1.n f7134c;

    /* renamed from: a, reason: collision with root package name */
    public static final Q1.n f7132a = new Q1.n("CLOSED", 1);

    /* renamed from: d, reason: collision with root package name */
    public static final Q1.n f7135d = new Q1.n("NO_THREAD_ELEMENTS", 1);

    /* renamed from: e, reason: collision with root package name */
    public static final C0412q f7136e = new C0412q(5);

    /* renamed from: f, reason: collision with root package name */
    public static final C0412q f7137f = new C0412q(6);

    /* renamed from: g, reason: collision with root package name */
    public static final C0412q f7138g = new C0412q(7);

    static {
        int i5 = 1;
        f7133b = new Q1.n("UNDEFINED", i5);
        f7134c = new Q1.n("REUSABLE_CLAIMED", i5);
    }

    public static final void a(B3.c cVar, Object obj, InterfaceC1493i interfaceC1493i) {
        D0.e b5 = b(cVar, obj, null);
        if (b5 != null) {
            AbstractC0419y.n(b5, interfaceC1493i);
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.RuntimeException, D0.e] */
    public static final D0.e b(B3.c cVar, Object obj, D0.e eVar) {
        try {
            cVar.invoke(obj);
        } catch (Throwable th) {
            if (eVar == null || eVar.getCause() == th) {
                return new RuntimeException("Exception in undelivered element handler for " + obj, th);
            }
            AbstractC0672c.k(eVar, th);
        }
        return eVar;
    }

    public static final void c(int i5) {
        if (i5 < 1) {
            throw new IllegalArgumentException(AbstractC0703a.g("Expected positive parallelism level, but got ", i5).toString());
        }
    }

    public static final Object d(r rVar, long j5, B3.e eVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        while (true) {
            if (rVar.f7176c >= j5 && !rVar.c()) {
                return rVar;
            }
            Object obj = b.f7139a.get(rVar);
            Q1.n nVar = f7132a;
            if (obj == nVar) {
                return nVar;
            }
            r rVar2 = (r) ((b) obj);
            if (rVar2 == null) {
                rVar2 = (r) eVar.invoke(Long.valueOf(rVar.f7176c + 1), rVar);
                do {
                    atomicReferenceFieldUpdater = b.f7139a;
                    if (atomicReferenceFieldUpdater.compareAndSet(rVar, null, rVar2)) {
                        if (rVar.c()) {
                            rVar.d();
                        }
                    }
                } while (atomicReferenceFieldUpdater.get(rVar) == null);
            }
            rVar = rVar2;
        }
    }

    public static final r e(Object obj) {
        if (obj != f7132a) {
            return (r) obj;
        }
        throw new IllegalStateException("Does not contain segment".toString());
    }

    public static final void f(Throwable th, InterfaceC1493i interfaceC1493i) {
        Throwable runtimeException;
        Iterator it = d.f7142a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC0415u) it.next()).z(th, interfaceC1493i);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    AbstractC0672c.k(runtimeException, th);
                }
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, runtimeException);
            }
        }
        try {
            AbstractC0672c.k(th, new e(interfaceC1493i));
        } catch (Throwable unused) {
        }
        Thread currentThread2 = Thread.currentThread();
        currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
    }

    public static final boolean g(Object obj) {
        return obj == f7132a;
    }

    public static final Object h(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final void i(InterfaceC1493i interfaceC1493i, Object obj) {
        if (obj == f7135d) {
            return;
        }
        if (!(obj instanceof v)) {
            Object f5 = interfaceC1493i.f(null, f7137f);
            C3.l.d(f5, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            AbstractC0703a.p(f5);
            throw null;
        }
        v vVar = (v) obj;
        o0[] o0VarArr = vVar.f7182b;
        int length = o0VarArr.length - 1;
        if (length < 0) {
            return;
        }
        o0 o0Var = o0VarArr[length];
        C3.l.c(null);
        Object obj2 = vVar.f7181a[length];
        throw null;
    }

    public static final void j(Object obj, InterfaceC1488d interfaceC1488d) {
        if (!(interfaceC1488d instanceof f)) {
            interfaceC1488d.resumeWith(obj);
            return;
        }
        f fVar = (f) interfaceC1488d;
        Throwable a5 = o3.m.a(obj);
        Object c0411p = a5 == null ? obj : new C0411p(a5, false);
        InterfaceC1488d interfaceC1488d2 = fVar.f7146r;
        InterfaceC1493i context = interfaceC1488d2.getContext();
        AbstractC0413s abstractC0413s = fVar.f7145q;
        if (abstractC0413s.U(context)) {
            fVar.f7147s = c0411p;
            fVar.f6019p = 1;
            abstractC0413s.S(interfaceC1488d2.getContext(), fVar);
            return;
        }
        P a6 = p0.a();
        if (a6.a0()) {
            fVar.f7147s = c0411p;
            fVar.f6019p = 1;
            a6.X(fVar);
            return;
        }
        a6.Z(true);
        try {
            Y y2 = (Y) interfaceC1488d2.getContext().i(C0414t.f6098o);
            if (y2 == null || y2.b()) {
                Object obj2 = fVar.f7148t;
                InterfaceC1493i context2 = interfaceC1488d2.getContext();
                Object n5 = n(context2, obj2);
                v0 A4 = n5 != f7135d ? AbstractC0419y.A(interfaceC1488d2, context2, n5) : null;
                try {
                    interfaceC1488d2.resumeWith(obj);
                } finally {
                    if (A4 == null || A4.l0()) {
                        i(context2, n5);
                    }
                }
            } else {
                fVar.resumeWith(e3.d.J(y2.C()));
            }
            do {
            } while (a6.c0());
        } finally {
            try {
            } finally {
            }
        }
    }

    public static final long k(String str, long j5, long j6, long j7) {
        String str2;
        int i5 = t.f7178a;
        try {
            str2 = System.getProperty(str);
        } catch (SecurityException unused) {
            str2 = null;
        }
        if (str2 == null) {
            return j5;
        }
        Long j02 = K3.v.j0(str2);
        if (j02 == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + str2 + '\'').toString());
        }
        long longValue = j02.longValue();
        if (j6 <= longValue && longValue <= j7) {
            return longValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j6 + ".." + j7 + ", but is '" + longValue + '\'').toString());
    }

    public static int l(String str, int i5, int i6, int i7, int i8) {
        if ((i8 & 4) != 0) {
            i6 = 1;
        }
        if ((i8 & 8) != 0) {
            i7 = Integer.MAX_VALUE;
        }
        return (int) k(str, i5, i6, i7);
    }

    public static final Object m(InterfaceC1493i interfaceC1493i) {
        Object f5 = interfaceC1493i.f(0, f7136e);
        C3.l.c(f5);
        return f5;
    }

    public static final Object n(InterfaceC1493i interfaceC1493i, Object obj) {
        if (obj == null) {
            obj = m(interfaceC1493i);
        }
        if (obj == 0) {
            return f7135d;
        }
        if (obj instanceof Integer) {
            return interfaceC1493i.f(new v(((Number) obj).intValue(), interfaceC1493i), f7138g);
        }
        AbstractC0703a.p(obj);
        throw null;
    }
}

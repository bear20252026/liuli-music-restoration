package androidx.lifecycle;

import Q3.AbstractC0448i;
import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import k.C0873a;
import l.C0937a;
import l.C0939c;

/* renamed from: androidx.lifecycle.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0526v extends J {

    /* renamed from: e, reason: collision with root package name */
    public final boolean f8586e;

    /* renamed from: f, reason: collision with root package name */
    public C0937a f8587f;

    /* renamed from: g, reason: collision with root package name */
    public EnumC0520o f8588g;

    /* renamed from: h, reason: collision with root package name */
    public final WeakReference f8589h;

    /* renamed from: i, reason: collision with root package name */
    public int f8590i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f8591j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f8592k;

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f8593l;

    /* renamed from: m, reason: collision with root package name */
    public final Q3.T f8594m;

    public C0526v(InterfaceC0524t interfaceC0524t) {
        C3.l.f(interfaceC0524t, "provider");
        this.f8586e = true;
        this.f8587f = new C0937a();
        EnumC0520o enumC0520o = EnumC0520o.f8578o;
        this.f8588g = enumC0520o;
        this.f8593l = new ArrayList();
        this.f8589h = new WeakReference(interfaceC0524t);
        this.f8594m = AbstractC0448i.b(enumC0520o);
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [androidx.lifecycle.u, java.lang.Object] */
    @Override // androidx.lifecycle.J
    public final void a(InterfaceC0523s interfaceC0523s) {
        r c0512g;
        InterfaceC0524t interfaceC0524t;
        ArrayList arrayList = this.f8593l;
        int i5 = 1;
        C3.l.f(interfaceC0523s, "observer");
        s("addObserver");
        EnumC0520o enumC0520o = this.f8588g;
        EnumC0520o enumC0520o2 = EnumC0520o.f8577n;
        if (enumC0520o != enumC0520o2) {
            enumC0520o2 = EnumC0520o.f8578o;
        }
        ?? obj = new Object();
        HashMap hashMap = AbstractC0527w.f8595a;
        boolean z4 = interfaceC0523s instanceof r;
        boolean z5 = interfaceC0523s instanceof InterfaceC0510e;
        Object obj2 = null;
        if (z4 && z5) {
            c0512g = new C0512g((InterfaceC0510e) interfaceC0523s, (r) interfaceC0523s);
        } else if (z5) {
            c0512g = new C0512g((InterfaceC0510e) interfaceC0523s, (r) null);
        } else if (z4) {
            c0512g = (r) interfaceC0523s;
        } else {
            Class<?> cls = interfaceC0523s.getClass();
            if (AbstractC0527w.b(cls) == 2) {
                Object obj3 = AbstractC0527w.f8596b.get(cls);
                C3.l.c(obj3);
                List list = (List) obj3;
                if (list.size() == 1) {
                    AbstractC0527w.a((Constructor) list.get(0), interfaceC0523s);
                    throw null;
                }
                int size = list.size();
                InterfaceC0514i[] interfaceC0514iArr = new InterfaceC0514i[size];
                if (size > 0) {
                    AbstractC0527w.a((Constructor) list.get(0), interfaceC0523s);
                    throw null;
                }
                c0512g = new F2.b(i5, interfaceC0514iArr);
            } else {
                c0512g = new C0512g(interfaceC0523s);
            }
        }
        obj.f8585b = c0512g;
        obj.f8584a = enumC0520o2;
        C0937a c0937a = this.f8587f;
        C0939c a5 = c0937a.a(interfaceC0523s);
        if (a5 != null) {
            obj2 = a5.f11004o;
        } else {
            HashMap hashMap2 = c0937a.f10999r;
            C0939c c0939c = new C0939c(interfaceC0523s, obj);
            c0937a.f11013q++;
            C0939c c0939c2 = c0937a.f11011o;
            if (c0939c2 == null) {
                c0937a.f11010n = c0939c;
                c0937a.f11011o = c0939c;
            } else {
                c0939c2.f11005p = c0939c;
                c0939c.f11006q = c0939c2;
                c0937a.f11011o = c0939c;
            }
            hashMap2.put(interfaceC0523s, c0939c);
        }
        if (((C0525u) obj2) == null && (interfaceC0524t = (InterfaceC0524t) this.f8589h.get()) != null) {
            boolean z6 = this.f8590i != 0 || this.f8591j;
            EnumC0520o r5 = r(interfaceC0523s);
            this.f8590i++;
            while (obj.f8584a.compareTo(r5) < 0 && this.f8587f.f10999r.containsKey(interfaceC0523s)) {
                arrayList.add(obj.f8584a);
                C0517l c0517l = EnumC0519n.Companion;
                EnumC0520o enumC0520o3 = obj.f8584a;
                c0517l.getClass();
                EnumC0519n a6 = C0517l.a(enumC0520o3);
                if (a6 == null) {
                    throw new IllegalStateException("no event up from " + obj.f8584a);
                }
                obj.a(interfaceC0524t, a6);
                arrayList.remove(arrayList.size() - 1);
                r5 = r(interfaceC0523s);
            }
            if (!z6) {
                w();
            }
            this.f8590i--;
        }
    }

    @Override // androidx.lifecycle.J
    public final EnumC0520o j() {
        return this.f8588g;
    }

    @Override // androidx.lifecycle.J
    public final void n(InterfaceC0523s interfaceC0523s) {
        C3.l.f(interfaceC0523s, "observer");
        s("removeObserver");
        this.f8587f.c(interfaceC0523s);
    }

    public final EnumC0520o r(InterfaceC0523s interfaceC0523s) {
        C0525u c0525u;
        HashMap hashMap = this.f8587f.f10999r;
        C0939c c0939c = hashMap.containsKey(interfaceC0523s) ? ((C0939c) hashMap.get(interfaceC0523s)).f11006q : null;
        EnumC0520o enumC0520o = (c0939c == null || (c0525u = (C0525u) c0939c.f11004o) == null) ? null : c0525u.f8584a;
        ArrayList arrayList = this.f8593l;
        EnumC0520o enumC0520o2 = arrayList.isEmpty() ^ true ? (EnumC0520o) arrayList.get(arrayList.size() - 1) : null;
        EnumC0520o enumC0520o3 = this.f8588g;
        C3.l.f(enumC0520o3, "state1");
        if (enumC0520o == null || enumC0520o.compareTo(enumC0520o3) >= 0) {
            enumC0520o = enumC0520o3;
        }
        return (enumC0520o2 == null || enumC0520o2.compareTo(enumC0520o) >= 0) ? enumC0520o : enumC0520o2;
    }

    public final void s(String str) {
        C0873a c0873a;
        if (this.f8586e) {
            if (C0873a.f10537b != null) {
                c0873a = C0873a.f10537b;
            } else {
                synchronized (C0873a.class) {
                    try {
                        if (C0873a.f10537b == null) {
                            C0873a.f10537b = new C0873a(0);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                c0873a = C0873a.f10537b;
            }
            ((C0873a) c0873a.f10538a).getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(B1.s.i("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    public final void t(EnumC0519n enumC0519n) {
        C3.l.f(enumC0519n, "event");
        s("handleLifecycleEvent");
        u(enumC0519n.a());
    }

    public final void u(EnumC0520o enumC0520o) {
        EnumC0520o enumC0520o2 = this.f8588g;
        if (enumC0520o2 == enumC0520o) {
            return;
        }
        EnumC0520o enumC0520o3 = EnumC0520o.f8578o;
        EnumC0520o enumC0520o4 = EnumC0520o.f8577n;
        if (enumC0520o2 == enumC0520o3 && enumC0520o == enumC0520o4) {
            throw new IllegalStateException(("State must be at least CREATED to move to " + enumC0520o + ", but was " + this.f8588g + " in component " + this.f8589h.get()).toString());
        }
        this.f8588g = enumC0520o;
        if (this.f8591j || this.f8590i != 0) {
            this.f8592k = true;
            return;
        }
        this.f8591j = true;
        w();
        this.f8591j = false;
        if (this.f8588g == enumC0520o4) {
            this.f8587f = new C0937a();
        }
    }

    public final void v(EnumC0520o enumC0520o) {
        C3.l.f(enumC0520o, "state");
        s("setCurrentState");
        u(enumC0520o);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0030, code lost:
    
        r7.f8592k = false;
        r7.f8594m.l(r7.f8588g);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void w() {
        /*
            Method dump skipped, instructions count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.C0526v.w():void");
    }
}

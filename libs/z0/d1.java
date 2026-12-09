package z0;

import N.C0361k0;
import N.C0388y0;
import N3.AbstractC0419y;
import N3.EnumC0418x;
import N3.InterfaceC0401f;
import N3.InterfaceC0417w;
import android.view.View;
import androidx.lifecycle.EnumC0519n;
import androidx.lifecycle.InterfaceC0524t;
import java.util.List;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public final class d1 implements androidx.lifecycle.r {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0417w f17512n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0361k0 f17513o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C0388y0 f17514p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C3.w f17515q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ View f17516r;

    public d1(S3.c cVar, C0361k0 c0361k0, C0388y0 c0388y0, C3.w wVar, View view) {
        this.f17512n = cVar;
        this.f17513o = c0361k0;
        this.f17514p = c0388y0;
        this.f17515q = wVar;
        this.f17516r = view;
    }

    @Override // androidx.lifecycle.r
    public final void f(InterfaceC0524t interfaceC0524t, EnumC0519n enumC0519n) {
        boolean z4;
        int i5 = a1.f17485a[enumC0519n.ordinal()];
        InterfaceC0401f interfaceC0401f = null;
        if (i5 == 1) {
            AbstractC0419y.s(this.f17512n, null, EnumC0418x.f6109q, new c1(this.f17515q, this.f17514p, interfaceC0524t, this, this.f17516r, null), 1);
            return;
        }
        if (i5 != 2) {
            if (i5 != 3) {
                if (i5 != 4) {
                    return;
                }
                this.f17514p.t();
                return;
            } else {
                C0388y0 c0388y0 = this.f17514p;
                synchronized (c0388y0.f5794b) {
                    c0388y0.f5809q = true;
                }
                return;
            }
        }
        C0361k0 c0361k0 = this.f17513o;
        if (c0361k0 != null) {
            G1.A a5 = (G1.A) c0361k0.f5643p;
            synchronized (a5.f2691b) {
                try {
                    synchronized (a5.f2691b) {
                        z4 = a5.f2690a;
                    }
                    if (!z4) {
                        List list = (List) a5.f2692c;
                        a5.f2692c = (List) a5.f2693d;
                        a5.f2693d = list;
                        a5.f2690a = true;
                        int size = list.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            ((InterfaceC1488d) list.get(i6)).resumeWith(o3.z.f13166a);
                        }
                        list.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        C0388y0 c0388y02 = this.f17514p;
        synchronized (c0388y02.f5794b) {
            if (c0388y02.f5809q) {
                c0388y02.f5809q = false;
                interfaceC0401f = c0388y02.u();
            }
        }
        if (interfaceC0401f != null) {
            interfaceC0401f.resumeWith(o3.z.f13166a);
        }
    }
}

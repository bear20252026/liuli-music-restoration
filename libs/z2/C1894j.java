package z2;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import c3.AbstractC0582K;
import c3.C0579H;
import c3.C0580I;
import java.util.ArrayList;
import u1.C1528o;

/* renamed from: z2.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1894j {

    /* renamed from: l, reason: collision with root package name */
    public static final String f18084l;

    /* renamed from: m, reason: collision with root package name */
    public static final String f18085m;

    /* renamed from: n, reason: collision with root package name */
    public static final String f18086n;

    /* renamed from: o, reason: collision with root package name */
    public static final String f18087o;

    /* renamed from: p, reason: collision with root package name */
    public static final String f18088p;

    /* renamed from: q, reason: collision with root package name */
    public static final String f18089q;

    /* renamed from: r, reason: collision with root package name */
    public static final String f18090r;

    /* renamed from: s, reason: collision with root package name */
    public static final String f18091s;

    /* renamed from: t, reason: collision with root package name */
    public static final String f18092t;

    /* renamed from: u, reason: collision with root package name */
    public static final String f18093u;

    /* renamed from: v, reason: collision with root package name */
    public static final String f18094v;

    /* renamed from: w, reason: collision with root package name */
    public static final String f18095w;

    /* renamed from: a, reason: collision with root package name */
    public final int f18096a;

    /* renamed from: b, reason: collision with root package name */
    public final int f18097b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1906p f18098c;

    /* renamed from: d, reason: collision with root package name */
    public final PendingIntent f18099d;

    /* renamed from: e, reason: collision with root package name */
    public final w1 f18100e;

    /* renamed from: f, reason: collision with root package name */
    public final u1.T f18101f;

    /* renamed from: g, reason: collision with root package name */
    public final u1.T f18102g;

    /* renamed from: h, reason: collision with root package name */
    public final Bundle f18103h;

    /* renamed from: i, reason: collision with root package name */
    public final Bundle f18104i;

    /* renamed from: j, reason: collision with root package name */
    public final n1 f18105j;

    /* renamed from: k, reason: collision with root package name */
    public final AbstractC0582K f18106k;

    static {
        int i5 = x1.y.f16720a;
        f18084l = Integer.toString(0, 36);
        f18085m = Integer.toString(1, 36);
        f18086n = Integer.toString(2, 36);
        f18087o = Integer.toString(9, 36);
        f18088p = Integer.toString(3, 36);
        f18089q = Integer.toString(4, 36);
        f18090r = Integer.toString(5, 36);
        f18091s = Integer.toString(6, 36);
        f18092t = Integer.toString(11, 36);
        f18093u = Integer.toString(7, 36);
        f18094v = Integer.toString(8, 36);
        f18095w = Integer.toString(10, 36);
    }

    public C1894j(int i5, int i6, InterfaceC1906p interfaceC1906p, PendingIntent pendingIntent, AbstractC0582K abstractC0582K, w1 w1Var, u1.T t4, u1.T t5, Bundle bundle, Bundle bundle2, n1 n1Var) {
        this.f18096a = i5;
        this.f18097b = i6;
        this.f18098c = interfaceC1906p;
        this.f18099d = pendingIntent;
        this.f18106k = abstractC0582K;
        this.f18100e = w1Var;
        this.f18101f = t4;
        this.f18102g = t5;
        this.f18103h = bundle;
        this.f18104i = bundle2;
        this.f18105j = n1Var;
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [z2.o, java.lang.Object] */
    public static C1894j a(Bundle bundle) {
        c3.f0 f0Var;
        InterfaceC1906p interfaceC1906p;
        IBinder binder = bundle.getBinder(f18095w);
        if (binder instanceof BinderC1892i) {
            return ((BinderC1892i) binder).f18070c;
        }
        int i5 = bundle.getInt(f18084l, 0);
        int i6 = bundle.getInt(f18094v, 0);
        IBinder binder2 = bundle.getBinder(f18085m);
        binder2.getClass();
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable(f18086n);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f18087o);
        if (parcelableArrayList != null) {
            C0579H j5 = AbstractC0582K.j();
            for (int i7 = 0; i7 < parcelableArrayList.size(); i7++) {
                Bundle bundle2 = (Bundle) parcelableArrayList.get(i7);
                bundle2.getClass();
                j5.a(C1875b.b(i6, bundle2));
            }
            f0Var = j5.h();
        } else {
            C0580I c0580i = AbstractC0582K.f8806o;
            f0Var = c3.f0.f8859r;
        }
        c3.f0 f0Var2 = f0Var;
        Bundle bundle3 = bundle.getBundle(f18088p);
        w1 b5 = bundle3 == null ? w1.f18280b : w1.b(bundle3);
        Bundle bundle4 = bundle.getBundle(f18090r);
        u1.T c5 = bundle4 == null ? u1.T.f15097b : u1.T.c(bundle4);
        Bundle bundle5 = bundle.getBundle(f18089q);
        u1.T c6 = bundle5 == null ? u1.T.f15097b : u1.T.c(bundle5);
        Bundle bundle6 = bundle.getBundle(f18091s);
        Bundle bundle7 = bundle.getBundle(f18092t);
        Bundle bundle8 = bundle.getBundle(f18093u);
        n1 r5 = bundle8 == null ? n1.f18137F : n1.r(i6, bundle8);
        int i8 = i1.f18077i;
        IInterface queryLocalInterface = binder2.queryLocalInterface("androidx.media3.session.IMediaSession");
        if (queryLocalInterface == null || !(queryLocalInterface instanceof InterfaceC1906p)) {
            ?? obj = new Object();
            obj.f18199c = binder2;
            interfaceC1906p = obj;
        } else {
            interfaceC1906p = (InterfaceC1906p) queryLocalInterface;
        }
        return new C1894j(i5, i6, interfaceC1906p, pendingIntent, f0Var2, b5, c6, c5, bundle6 == null ? Bundle.EMPTY : bundle6, bundle7 == null ? Bundle.EMPTY : bundle7, r5);
    }

    public final Bundle b(int i5) {
        Bundle bundle = new Bundle();
        bundle.putInt(f18084l, this.f18096a);
        bundle.putBinder(f18085m, this.f18098c.asBinder());
        bundle.putParcelable(f18086n, this.f18099d);
        AbstractC0582K abstractC0582K = this.f18106k;
        if (!abstractC0582K.isEmpty()) {
            bundle.putParcelableArrayList(f18087o, x1.c.w(abstractC0582K, new C1528o(17)));
        }
        w1 w1Var = this.f18100e;
        w1Var.getClass();
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        c3.u0 it = w1Var.f18282a.iterator();
        while (it.hasNext()) {
            arrayList.add(((v1) it.next()).b());
        }
        bundle2.putParcelableArrayList(w1.f18281c, arrayList);
        bundle.putBundle(f18088p, bundle2);
        u1.T t4 = this.f18101f;
        bundle.putBundle(f18089q, t4.f());
        u1.T t5 = this.f18102g;
        bundle.putBundle(f18090r, t5.f());
        bundle.putBundle(f18091s, this.f18103h);
        bundle.putBundle(f18092t, this.f18104i);
        bundle.putBundle(f18093u, this.f18105j.q(k1.h(t4, t5), false, false).t(i5));
        bundle.putInt(f18094v, this.f18097b);
        return bundle;
    }
}

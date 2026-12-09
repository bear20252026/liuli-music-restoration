package A2;

import G1.C0198c;
import android.media.MediaCodec;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import c.C0556d;
import c3.AbstractC0582K;
import c3.C0580I;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import v.AbstractC1557c;
import z2.C1912s0;
import z2.InterfaceC1910r0;

/* loaded from: classes.dex */
public final class B extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f136a;

    /* renamed from: b, reason: collision with root package name */
    public Object f137b;

    public /* synthetic */ B() {
        this.f136a = 0;
    }

    private final void a(Message message) {
        I1.e eVar = (I1.e) this.f137b;
        eVar.getClass();
        int i5 = message.what;
        I1.d dVar = null;
        if (i5 == 1) {
            I1.d dVar2 = (I1.d) message.obj;
            try {
                eVar.f3123n.queueInputBuffer(dVar2.f3115a, dVar2.f3116b, dVar2.f3117c, dVar2.f3119e, dVar2.f3120f);
            } catch (RuntimeException e5) {
                AtomicReference atomicReference = eVar.f3126q;
                while (!atomicReference.compareAndSet(null, e5) && atomicReference.get() == null) {
                }
            }
            dVar = dVar2;
        } else if (i5 == 2) {
            I1.d dVar3 = (I1.d) message.obj;
            int i6 = dVar3.f3115a;
            int i7 = dVar3.f3116b;
            MediaCodec.CryptoInfo cryptoInfo = dVar3.f3118d;
            long j5 = dVar3.f3119e;
            int i8 = dVar3.f3120f;
            try {
                synchronized (I1.e.f3122u) {
                    eVar.f3123n.queueSecureInputBuffer(i6, i7, cryptoInfo, j5, i8);
                }
            } catch (RuntimeException e6) {
                AtomicReference atomicReference2 = eVar.f3126q;
                while (!atomicReference2.compareAndSet(null, e6) && atomicReference2.get() == null) {
                }
            }
            dVar = dVar3;
        } else if (i5 == 3) {
            eVar.f3127r.e();
        } else if (i5 != 4) {
            AtomicReference atomicReference3 = eVar.f3126q;
            IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(message.what));
            while (!atomicReference3.compareAndSet(null, illegalStateException) && atomicReference3.get() == null) {
            }
        } else {
            try {
                eVar.f3123n.setParameters((Bundle) message.obj);
            } catch (RuntimeException e7) {
                AtomicReference atomicReference4 = eVar.f3126q;
                while (!atomicReference4.compareAndSet(null, e7) && atomicReference4.get() == null) {
                }
            }
        }
        if (dVar != null) {
            ArrayDeque arrayDeque = I1.e.f3121t;
            synchronized (arrayDeque) {
                arrayDeque.add(dVar);
            }
        }
    }

    public void b(Runnable runnable) {
        if (Thread.currentThread() == getLooper().getThread()) {
            runnable.run();
        } else {
            post(runnable);
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        X x4;
        V v4;
        B b5;
        Set set;
        Set set2;
        int i5 = 1;
        int i6 = 0;
        switch (this.f136a) {
            case 0:
                C c5 = (C) this.f137b;
                if (c5 == null) {
                    removeCallbacksAndMessages(null);
                    return;
                }
                c5.getClass();
                Bundle data = message.getData();
                int i7 = message.what;
                C0032v c0032v = c5.f140o;
                switch (i7) {
                    case 1:
                        Bundle bundle = data.getBundle("data_root_hints");
                        e0.a(bundle);
                        String string = data.getString("data_package_name");
                        int i8 = data.getInt("data_calling_pid");
                        int i9 = data.getInt("data_calling_uid");
                        C0032v c0032v2 = new C0032v(message.replyTo);
                        C c6 = (C) c0032v.f311n;
                        if (string != null) {
                            String[] packagesForUid = c6.getPackageManager().getPackagesForUid(i9);
                            if (packagesForUid != null) {
                                int length = packagesForUid.length;
                                while (i6 < length) {
                                    if (packagesForUid[i6].equals(string)) {
                                        c6.f145t.b(new RunnableC0033w(i8, i9, c0032v, c0032v2, bundle, string));
                                        return;
                                    }
                                    i6++;
                                }
                            }
                        } else {
                            c6.getClass();
                        }
                        throw new IllegalArgumentException("Package/uid mismatch: uid=" + i9 + " package=" + string);
                    case 2:
                        ((C) c0032v.f311n).f145t.b(new RunnableC0034x(c0032v, new C0032v(message.replyTo), i6));
                        return;
                    case 3:
                        Bundle bundle2 = data.getBundle("data_options");
                        e0.a(bundle2);
                        ((C) c0032v.f311n).f145t.b(new RunnableC0035y(c0032v, new C0032v(message.replyTo), data.getString("data_media_item_id"), data.getBinder("data_callback_token"), bundle2));
                        return;
                    case 4:
                        ((C) c0032v.f311n).f145t.b(new RunnableC0036z(c0032v, new C0032v(message.replyTo), data.getString("data_media_item_id"), data.getBinder("data_callback_token"), 2));
                        return;
                    case AbstractC1557c.f15657f /* 5 */:
                        String string2 = data.getString("data_media_item_id");
                        C0556d c0556d = (C0556d) data.getParcelable("data_result_receiver");
                        C0032v c0032v3 = new C0032v(message.replyTo);
                        c0032v.getClass();
                        if (TextUtils.isEmpty(string2) || c0556d == null) {
                            return;
                        }
                        ((C) c0032v.f311n).f145t.b(new RunnableC0036z(c0032v, c0032v3, string2, c0556d, 0));
                        return;
                    case AbstractC1557c.f15655d /* 6 */:
                        Bundle bundle3 = data.getBundle("data_root_hints");
                        e0.a(bundle3);
                        C0032v c0032v4 = new C0032v(message.replyTo);
                        String string3 = data.getString("data_package_name");
                        ((C) c0032v.f311n).f145t.b(new A(data.getInt("data_calling_uid"), data.getInt("data_calling_pid"), c0032v, c0032v4, bundle3, string3));
                        return;
                    case 7:
                        ((C) c0032v.f311n).f145t.b(new RunnableC0034x(c0032v, new C0032v(message.replyTo), i5));
                        return;
                    case 8:
                        Bundle bundle4 = data.getBundle("data_search_extras");
                        e0.a(bundle4);
                        String string4 = data.getString("data_search_query");
                        C0556d c0556d2 = (C0556d) data.getParcelable("data_result_receiver");
                        C0032v c0032v5 = new C0032v(message.replyTo);
                        c0032v.getClass();
                        if (TextUtils.isEmpty(string4) || c0556d2 == null) {
                            return;
                        }
                        ((C) c0032v.f311n).f145t.b(new RunnableC0036z(c0032v, c0032v5, string4, bundle4, c0556d2));
                        return;
                    case AbstractC1557c.f15654c /* 9 */:
                        Bundle bundle5 = data.getBundle("data_custom_action_extras");
                        e0.a(bundle5);
                        String string5 = data.getString("data_custom_action");
                        C0556d c0556d3 = (C0556d) data.getParcelable("data_result_receiver");
                        C0032v c0032v6 = new C0032v(message.replyTo);
                        c0032v.getClass();
                        if (TextUtils.isEmpty(string5) || c0556d3 == null) {
                            return;
                        }
                        ((C) c0032v.f311n).f145t.b(new RunnableC0035y(c0032v, c0032v6, string5, bundle5, c0556d3));
                        return;
                    default:
                        Log.w("MBServiceCompat", "Unhandled message: " + message + "\n  Service version: 2\n  Client version: " + message.arg1);
                        return;
                }
            case 1:
                if (message.what == 1) {
                    synchronized (((V) this.f137b).f181a) {
                        x4 = (X) ((V) this.f137b).f184d.get();
                        v4 = (V) this.f137b;
                        b5 = v4.f185e;
                    }
                    if (x4 == null || v4 != x4.b() || b5 == null) {
                        return;
                    }
                    x4.g((k0) message.obj);
                    ((V) this.f137b).a(x4, b5);
                    x4.g(null);
                    return;
                }
                return;
            case 2:
                Pair pair = (Pair) message.obj;
                Object obj = pair.first;
                Object obj2 = pair.second;
                int i10 = message.what;
                if (i10 == 1) {
                    C0198c c0198c = (C0198c) this.f137b;
                    if (obj == c0198c.f2722y) {
                        if (c0198c.f2713p == 2 || c0198c.j()) {
                            c0198c.f2722y = null;
                            boolean z4 = obj2 instanceof Exception;
                            E.v vVar = c0198c.f2700c;
                            if (z4) {
                                vVar.C((Exception) obj2, false);
                                return;
                            }
                            try {
                                c0198c.f2699b.t((byte[]) obj2);
                                vVar.f1835p = null;
                                HashSet hashSet = (HashSet) vVar.f1834o;
                                AbstractC0582K k5 = AbstractC0582K.k(hashSet);
                                hashSet.clear();
                                C0580I listIterator = k5.listIterator(0);
                                while (listIterator.hasNext()) {
                                    C0198c c0198c2 = (C0198c) listIterator.next();
                                    if (c0198c2.m()) {
                                        c0198c2.i(true);
                                    }
                                }
                                return;
                            } catch (Exception e5) {
                                vVar.C(e5, true);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                if (i10 != 2) {
                    return;
                }
                C0198c c0198c3 = (C0198c) this.f137b;
                if (obj == c0198c3.f2721x && c0198c3.j()) {
                    c0198c3.f2721x = null;
                    if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                        c0198c3.l((Throwable) obj2, false);
                        return;
                    }
                    try {
                        byte[] bArr = (byte[]) obj2;
                        if (c0198c3.f2702e == 3) {
                            G1.v vVar2 = c0198c3.f2699b;
                            byte[] bArr2 = c0198c3.f2720w;
                            int i11 = x1.y.f16720a;
                            vVar2.o(bArr2, bArr);
                            x1.f fVar = c0198c3.f2706i;
                            synchronized (fVar.f16671n) {
                                set2 = fVar.f16673p;
                            }
                            Iterator it = set2.iterator();
                            while (it.hasNext()) {
                                ((G1.l) it.next()).b();
                            }
                            return;
                        }
                        byte[] o5 = c0198c3.f2699b.o(c0198c3.f2719v, bArr);
                        int i12 = c0198c3.f2702e;
                        if ((i12 == 2 || (i12 == 0 && c0198c3.f2720w != null)) && o5 != null && o5.length != 0) {
                            c0198c3.f2720w = o5;
                        }
                        c0198c3.f2713p = 4;
                        x1.f fVar2 = c0198c3.f2706i;
                        synchronized (fVar2.f16671n) {
                            set = fVar2.f16673p;
                        }
                        Iterator it2 = set.iterator();
                        while (it2.hasNext()) {
                            ((G1.l) it2.next()).a();
                        }
                        return;
                    } catch (Exception e6) {
                        e = e6;
                        c0198c3.l(e, true);
                        return;
                    } catch (NoSuchMethodError e7) {
                        e = e7;
                        c0198c3.l(e, true);
                        return;
                    }
                }
                return;
            case 3:
                byte[] bArr3 = (byte[]) message.obj;
                if (bArr3 == null) {
                    return;
                }
                Iterator it3 = ((G1.g) this.f137b).f2739m.iterator();
                while (it3.hasNext()) {
                    C0198c c0198c4 = (C0198c) it3.next();
                    c0198c4.q();
                    if (Arrays.equals(c0198c4.f2719v, bArr3)) {
                        if (message.what == 2 && c0198c4.f2702e == 0 && c0198c4.f2713p == 4) {
                            int i13 = x1.y.f16720a;
                            c0198c4.i(false);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 4:
                a(message);
                return;
            default:
                C1912s0 c1912s0 = (C1912s0) message.obj;
                D2.a aVar = (D2.a) this.f137b;
                if (aVar.A(c1912s0)) {
                    try {
                        InterfaceC1910r0 interfaceC1910r0 = c1912s0.f18233d;
                        x1.c.j(interfaceC1910r0);
                        interfaceC1910r0.b();
                    } catch (RemoteException unused) {
                    }
                    aVar.K(c1912s0);
                    return;
                }
                return;
        }
    }

    @Override // android.os.Handler
    public boolean sendMessageAtTime(Message message, long j5) {
        switch (this.f136a) {
            case 0:
                Bundle data = message.getData();
                ClassLoader classLoader = C0023l.class.getClassLoader();
                classLoader.getClass();
                data.setClassLoader(classLoader);
                data.putInt("data_calling_uid", Binder.getCallingUid());
                int callingPid = Binder.getCallingPid();
                if (callingPid > 0) {
                    data.putInt("data_calling_pid", callingPid);
                } else if (!data.containsKey("data_calling_pid")) {
                    data.putInt("data_calling_pid", -1);
                }
                return super.sendMessageAtTime(message, j5);
            default:
                return super.sendMessageAtTime(message, j5);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ B(Object obj, Looper looper, int i5) {
        super(looper);
        this.f136a = i5;
        this.f137b = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(Looper looper, D2.a aVar) {
        super(looper);
        this.f136a = 5;
        this.f137b = aVar;
    }
}

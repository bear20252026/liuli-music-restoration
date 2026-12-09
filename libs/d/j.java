package d;

import D1.h0;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import g.C0713a;
import g.C0716d;
import g.C0717e;
import g.C0718f;
import g.C0721i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f9088a = new LinkedHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f9089b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f9090c = new LinkedHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f9091d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final transient LinkedHashMap f9092e = new LinkedHashMap();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f9093f = new LinkedHashMap();

    /* renamed from: g, reason: collision with root package name */
    public final Bundle f9094g = new Bundle();

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ l f9095h;

    public j(l lVar) {
        this.f9095h = lVar;
    }

    public final boolean a(int i5, int i6, Intent intent) {
        String str = (String) this.f9088a.get(Integer.valueOf(i5));
        if (str == null) {
            return false;
        }
        C0716d c0716d = (C0716d) this.f9092e.get(str);
        if ((c0716d != null ? c0716d.f9569a : null) != null) {
            ArrayList arrayList = this.f9091d;
            if (arrayList.contains(str)) {
                c0716d.f9569a.d(c0716d.f9570b.K(intent, i6));
                arrayList.remove(str);
                return true;
            }
        }
        this.f9093f.remove(str);
        this.f9094g.putParcelable(str, new C0713a(intent, i6));
        return true;
    }

    public final void b(int i5, e4.l lVar, Object obj) {
        Bundle bundle;
        C3.l.f(lVar, "contract");
        l lVar2 = this.f9095h;
        F E4 = lVar.E(lVar2, obj);
        if (E4 != null) {
            new Handler(Looper.getMainLooper()).post(new h0(this, i5, E4, 3));
            return;
        }
        Intent w4 = lVar.w(lVar2, obj);
        if (w4.getExtras() != null) {
            Bundle extras = w4.getExtras();
            C3.l.c(extras);
            if (extras.getClassLoader() == null) {
                w4.setExtrasClassLoader(lVar2.getClassLoader());
            }
        }
        if (w4.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            Bundle bundleExtra = w4.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            w4.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            bundle = bundleExtra;
        } else {
            bundle = null;
        }
        if (!"androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(w4.getAction())) {
            if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(w4.getAction())) {
                lVar2.startActivityForResult(w4, i5, bundle);
                return;
            }
            C0721i c0721i = (C0721i) w4.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                C3.l.c(c0721i);
                lVar2.startIntentSenderForResult(c0721i.f9578n, i5, c0721i.f9579o, c0721i.f9580p, c0721i.f9581q, 0, bundle);
                return;
            } catch (IntentSender.SendIntentException e5) {
                new Handler(Looper.getMainLooper()).post(new h0(this, i5, e5, 4));
                return;
            }
        }
        String[] stringArrayExtra = w4.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        if (stringArrayExtra == null) {
            stringArrayExtra = new String[0];
        }
        HashSet hashSet = new HashSet();
        for (int i6 = 0; i6 < stringArrayExtra.length; i6++) {
            if (TextUtils.isEmpty(stringArrayExtra[i6])) {
                throw new IllegalArgumentException(B1.s.l(new StringBuilder("Permission request for permissions "), Arrays.toString(stringArrayExtra), " must not contain null or empty values"));
            }
            if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(stringArrayExtra[i6], "android.permission.POST_NOTIFICATIONS")) {
                hashSet.add(Integer.valueOf(i6));
            }
        }
        int size = hashSet.size();
        String[] strArr = size > 0 ? new String[stringArrayExtra.length - size] : stringArrayExtra;
        if (size > 0) {
            if (size == stringArrayExtra.length) {
                return;
            }
            int i7 = 0;
            for (int i8 = 0; i8 < stringArrayExtra.length; i8++) {
                if (!hashSet.contains(Integer.valueOf(i8))) {
                    strArr[i7] = stringArrayExtra[i8];
                    i7++;
                }
            }
        }
        Z0.a.b(lVar2, stringArrayExtra, i5);
    }

    public final void c(String str) {
        LinkedHashMap linkedHashMap = this.f9089b;
        if (((Integer) linkedHashMap.get(str)) != null) {
            return;
        }
        Iterator it = new J3.a(new J3.j(C0718f.f9573o, new F0.r())).iterator();
        while (it.hasNext()) {
            Number number = (Number) it.next();
            int intValue = number.intValue();
            LinkedHashMap linkedHashMap2 = this.f9088a;
            if (!linkedHashMap2.containsKey(Integer.valueOf(intValue))) {
                int intValue2 = number.intValue();
                linkedHashMap2.put(Integer.valueOf(intValue2), str);
                linkedHashMap.put(str, Integer.valueOf(intValue2));
                return;
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    public final void d(String str) {
        Integer num;
        C3.l.f(str, "key");
        if (!this.f9091d.contains(str) && (num = (Integer) this.f9089b.remove(str)) != null) {
            this.f9088a.remove(num);
        }
        this.f9092e.remove(str);
        LinkedHashMap linkedHashMap = this.f9093f;
        if (linkedHashMap.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + linkedHashMap.get(str));
            linkedHashMap.remove(str);
        }
        Bundle bundle = this.f9094g;
        if (bundle.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + ((C0713a) q0.c.F(str, bundle)));
            bundle.remove(str);
        }
        LinkedHashMap linkedHashMap2 = this.f9090c;
        C0717e c0717e = (C0717e) linkedHashMap2.get(str);
        if (c0717e != null) {
            ArrayList arrayList = c0717e.f9572b;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                c0717e.f9571a.n((androidx.lifecycle.r) it.next());
            }
            arrayList.clear();
            linkedHashMap2.remove(str);
        }
    }
}

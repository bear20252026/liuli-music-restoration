package C2;

import B2.C0049m;
import B2.C0050n;
import B2.M;
import B2.c0;
import android.os.Bundle;
import android.os.Parcelable;
import f1.AbstractC0703a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p3.AbstractC1288B;
import p3.AbstractC1307o;
import p3.C1303k;

/* loaded from: classes.dex */
public final class s extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public static final s f1235o = new C3.m(2);

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        Bundle bundle;
        M m2 = (M) obj2;
        m2.getClass();
        ArrayList<String> arrayList = new ArrayList<>();
        Bundle bundle2 = new Bundle();
        for (Map.Entry entry : AbstractC1288B.L(m2.f515v.f576a).entrySet()) {
            ((c0) entry.getValue()).getClass();
        }
        if (!arrayList.isEmpty()) {
            bundle = new Bundle();
            bundle2.putStringArrayList("android-support-nav:controller:navigatorState:names", arrayList);
            bundle.putBundle("android-support-nav:controller:navigatorState", bundle2);
        } else {
            bundle = null;
        }
        C1303k c1303k = m2.f500g;
        if (!c1303k.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            Parcelable[] parcelableArr = new Parcelable[c1303k.f13643p];
            Iterator<E> it = c1303k.iterator();
            int i5 = 0;
            while (it.hasNext()) {
                parcelableArr[i5] = new C0050n((C0049m) it.next());
                i5++;
            }
            bundle.putParcelableArray("android-support-nav:controller:backStack", parcelableArr);
        }
        LinkedHashMap linkedHashMap = m2.f506m;
        if (!linkedHashMap.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            int[] iArr = new int[linkedHashMap.size()];
            ArrayList<String> arrayList2 = new ArrayList<>();
            int i6 = 0;
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                int intValue = ((Number) entry2.getKey()).intValue();
                String str = (String) entry2.getValue();
                iArr[i6] = intValue;
                arrayList2.add(str);
                i6++;
            }
            bundle.putIntArray("android-support-nav:controller:backStackDestIds", iArr);
            bundle.putStringArrayList("android-support-nav:controller:backStackIds", arrayList2);
        }
        LinkedHashMap linkedHashMap2 = m2.f507n;
        if (!linkedHashMap2.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            ArrayList<String> arrayList3 = new ArrayList<>();
            for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                String str2 = (String) entry3.getKey();
                C1303k c1303k2 = (C1303k) entry3.getValue();
                arrayList3.add(str2);
                Parcelable[] parcelableArr2 = new Parcelable[c1303k2.f13643p];
                Iterator it2 = c1303k2.iterator();
                int i7 = 0;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    int i8 = i7 + 1;
                    if (i7 < 0) {
                        AbstractC1307o.b0();
                        throw null;
                    }
                    parcelableArr2[i7] = (C0050n) next;
                    i7 = i8;
                }
                bundle.putParcelableArray(AbstractC0703a.h("android-support-nav:controller:backStackStates:", str2), parcelableArr2);
            }
            bundle.putStringArrayList("android-support-nav:controller:backStackStates", arrayList3);
        }
        if (m2.f499f) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android-support-nav:controller:deepLinkHandled", m2.f499f);
        }
        return bundle;
    }
}

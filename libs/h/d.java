package h;

import a.AbstractC0474a;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import d.F;
import e4.l;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import p3.AbstractC1306n;
import p3.C1314v;

/* loaded from: classes.dex */
public final class d extends l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9789a;

    public /* synthetic */ d(int i5) {
        this.f9789a = i5;
    }

    @Override // e4.l
    public final F E(Context context, Object obj) {
        switch (this.f9789a) {
            case 0:
                C3.l.f(context, "context");
                return null;
            default:
                C3.l.f(context, "context");
                if (AbstractC0474a.m(context, (String) obj) == 0) {
                    return new F(4);
                }
                return null;
        }
    }

    @Override // e4.l
    public final Object K(Intent intent, int i5) {
        List arrayList;
        switch (this.f9789a) {
            case 0:
                if (i5 != -1) {
                    intent = null;
                }
                if (intent == null) {
                    return null;
                }
                Uri data = intent.getData();
                if (data != null) {
                    return data;
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Uri data2 = intent.getData();
                if (data2 != null) {
                    linkedHashSet.add(data2);
                }
                ClipData clipData = intent.getClipData();
                if (clipData == null && linkedHashSet.isEmpty()) {
                    arrayList = C1314v.f13647n;
                } else {
                    if (clipData != null) {
                        int itemCount = clipData.getItemCount();
                        for (int i6 = 0; i6 < itemCount; i6++) {
                            Uri uri = clipData.getItemAt(i6).getUri();
                            if (uri != null) {
                                linkedHashSet.add(uri);
                            }
                        }
                    }
                    arrayList = new ArrayList(linkedHashSet);
                }
                return (Uri) AbstractC1306n.n0(arrayList);
            default:
                if (intent == null || i5 != -1) {
                    return Boolean.FALSE;
                }
                int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                boolean z4 = false;
                if (intArrayExtra != null) {
                    int length = intArrayExtra.length;
                    int i7 = 0;
                    while (true) {
                        if (i7 < length) {
                            if (intArrayExtra[i7] == 0) {
                                z4 = true;
                            } else {
                                i7++;
                            }
                        }
                    }
                }
                return Boolean.valueOf(z4);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003a, code lost:
    
        if (r0 >= 2) goto L13;
     */
    @Override // e4.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.content.Intent w(android.content.Context r6, java.lang.Object r7) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h.d.w(android.content.Context, java.lang.Object):android.content.Intent");
    }
}

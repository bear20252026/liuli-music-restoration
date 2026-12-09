package Z0;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final Bundle f7954a;

    /* renamed from: b, reason: collision with root package name */
    public IconCompat f7955b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f7956c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f7957d;

    /* renamed from: e, reason: collision with root package name */
    public final int f7958e;

    /* renamed from: f, reason: collision with root package name */
    public final CharSequence f7959f;

    /* renamed from: g, reason: collision with root package name */
    public final PendingIntent f7960g;

    /* JADX WARN: Removed duplicated region for block: B:18:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public d(androidx.core.graphics.drawable.IconCompat r10, java.lang.CharSequence r11, android.app.PendingIntent r12) {
        /*
            r9 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            r9.<init>()
            r1 = 1
            r9.f7957d = r1
            r9.f7955b = r10
            int r2 = r10.f8506a
            r3 = -1
            if (r2 != r3) goto L70
            int r2 = android.os.Build.VERSION.SDK_INT
            java.lang.Object r4 = r10.f8507b
            java.lang.String r5 = "Unable to get icon type "
            java.lang.String r6 = "IconCompat"
            r7 = 28
            if (r2 < r7) goto L23
            int r2 = d1.AbstractC0642c.c(r4)
            goto L70
        L23:
            java.lang.Class r2 = r4.getClass()     // Catch: java.lang.NoSuchMethodException -> L39 java.lang.reflect.InvocationTargetException -> L3b java.lang.IllegalAccessException -> L3d
            java.lang.String r7 = "getType"
            r8 = 0
            java.lang.reflect.Method r2 = r2.getMethod(r7, r8)     // Catch: java.lang.NoSuchMethodException -> L39 java.lang.reflect.InvocationTargetException -> L3b java.lang.IllegalAccessException -> L3d
            java.lang.Object r2 = r2.invoke(r4, r8)     // Catch: java.lang.NoSuchMethodException -> L39 java.lang.reflect.InvocationTargetException -> L3b java.lang.IllegalAccessException -> L3d
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch: java.lang.NoSuchMethodException -> L39 java.lang.reflect.InvocationTargetException -> L3b java.lang.IllegalAccessException -> L3d
            int r2 = r2.intValue()     // Catch: java.lang.NoSuchMethodException -> L39 java.lang.reflect.InvocationTargetException -> L3b java.lang.IllegalAccessException -> L3d
            goto L70
        L39:
            r2 = move-exception
            goto L3f
        L3b:
            r2 = move-exception
            goto L50
        L3d:
            r2 = move-exception
            goto L60
        L3f:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r5)
            r7.append(r4)
            java.lang.String r4 = r7.toString()
            android.util.Log.e(r6, r4, r2)
        L4e:
            r2 = r3
            goto L70
        L50:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r5)
            r7.append(r4)
            java.lang.String r4 = r7.toString()
            android.util.Log.e(r6, r4, r2)
            goto L4e
        L60:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r5)
            r7.append(r4)
            java.lang.String r4 = r7.toString()
            android.util.Log.e(r6, r4, r2)
            goto L4e
        L70:
            r3 = 2
            if (r2 != r3) goto L79
            int r10 = r10.c()
            r9.f7958e = r10
        L79:
            if (r11 != 0) goto L7c
            goto L89
        L7c:
            int r10 = r11.length()
            r2 = 5120(0x1400, float:7.175E-42)
            if (r10 <= r2) goto L89
            r10 = 0
            java.lang.CharSequence r11 = r11.subSequence(r10, r2)
        L89:
            r9.f7959f = r11
            r9.f7960g = r12
            r9.f7954a = r0
            r9.f7956c = r1
            r9.f7957d = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Z0.d.<init>(androidx.core.graphics.drawable.IconCompat, java.lang.CharSequence, android.app.PendingIntent):void");
    }

    public final IconCompat a() {
        int i5;
        if (this.f7955b == null && (i5 = this.f7958e) != 0) {
            this.f7955b = IconCompat.b(null, "", i5);
        }
        return this.f7955b;
    }
}

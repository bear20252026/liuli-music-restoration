package n3;

import C3.l;
import N.AbstractC0371p0;
import N.V0;
import android.app.Activity;
import m3.C1104n1;

/* renamed from: n3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1157b {

    /* renamed from: a, reason: collision with root package name */
    public static final V0 f12762a = new AbstractC0371p0(new C1104n1(4));

    public static final void a(Activity activity) {
        l.f(activity, "<this>");
        activity.setRequestedOrientation(activity.getResources().getConfiguration().smallestScreenWidthDp >= 600 ? 13 : 1);
    }
}

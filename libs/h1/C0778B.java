package h1;

import android.graphics.Insets;
import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import c1.C0563c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import v.RunnableC1551C;
import v.Y;

/* renamed from: h1.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0778B extends WindowInsetsAnimation$Callback {

    /* renamed from: a, reason: collision with root package name */
    public final RunnableC1551C f9874a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayList f9875b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f9876c;

    public C0778B(RunnableC1551C runnableC1551C) {
        super(runnableC1551C.f15571o);
        this.f9876c = new HashMap();
        this.f9874a = runnableC1551C;
    }

    public final C0781E a(WindowInsetsAnimation windowInsetsAnimation) {
        C0781E c0781e = (C0781E) this.f9876c.get(windowInsetsAnimation);
        if (c0781e == null) {
            c0781e = new C0781E(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                c0781e.f9881a = new C0779C(windowInsetsAnimation);
            }
            this.f9876c.put(windowInsetsAnimation, c0781e);
        }
        return c0781e;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.f9874a.b(a(windowInsetsAnimation));
        this.f9876c.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        RunnableC1551C runnableC1551C = this.f9874a;
        a(windowInsetsAnimation);
        runnableC1551C.f15573q = true;
        runnableC1551C.f15574r = true;
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        float fraction;
        ArrayList arrayList = this.f9875b;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.f9875b = arrayList2;
            Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation i5 = I0.h.i(list.get(size));
            C0781E a5 = a(i5);
            fraction = i5.getFraction();
            a5.f9881a.c(fraction);
            this.f9875b.add(a5);
        }
        RunnableC1551C runnableC1551C = this.f9874a;
        U b5 = U.b(null, windowInsets);
        Y y2 = runnableC1551C.f15572p;
        Y.a(y2, b5);
        if (y2.f15641s) {
            b5 = U.f9912b;
        }
        return b5.a();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        Insets lowerBound;
        Insets upperBound;
        RunnableC1551C runnableC1551C = this.f9874a;
        a(windowInsetsAnimation);
        lowerBound = bounds.getLowerBound();
        C0563c c5 = C0563c.c(lowerBound);
        upperBound = bounds.getUpperBound();
        C0563c c6 = C0563c.c(upperBound);
        runnableC1551C.f15573q = false;
        I0.h.k();
        return I0.h.g(c5.d(), c6.d());
    }
}

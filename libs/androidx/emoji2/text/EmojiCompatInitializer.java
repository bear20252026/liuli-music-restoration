package androidx.emoji2.text;

import G2.a;
import G2.b;
import I1.h;
import android.content.Context;
import androidx.lifecycle.InterfaceC0524t;
import androidx.lifecycle.J;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import m1.C1049j;
import m1.C1050k;
import m1.C1057r;

/* loaded from: classes.dex */
public class EmojiCompatInitializer implements b {
    @Override // G2.b
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // G2.b
    public final /* bridge */ /* synthetic */ Object b(Context context) {
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object obj;
        C1057r c1057r = new C1057r(new h(context, 1));
        c1057r.f11878b = 1;
        if (C1049j.f11843k == null) {
            synchronized (C1049j.f11842j) {
                try {
                    if (C1049j.f11843k == null) {
                        C1049j.f11843k = new C1049j(c1057r);
                    }
                } finally {
                }
            }
        }
        a c5 = a.c(context);
        c5.getClass();
        synchronized (a.f2778e) {
            try {
                obj = c5.f2779a.get(ProcessLifecycleInitializer.class);
                if (obj == null) {
                    obj = c5.b(ProcessLifecycleInitializer.class, new HashSet());
                }
            } finally {
            }
        }
        J f5 = ((InterfaceC0524t) obj).f();
        f5.a(new C1050k(this, f5));
    }
}

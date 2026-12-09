package m1;

import java.util.ArrayList;
import java.util.List;

/* renamed from: m1.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1047h implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f11840n;

    /* renamed from: o, reason: collision with root package name */
    public final int f11841o;

    public RunnableC1047h(List list, int i5, Throwable th) {
        e3.f.o(list, "initCallbacks cannot be null");
        this.f11840n = new ArrayList(list);
        this.f11841o = i5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f11840n;
        int size = arrayList.size();
        int i5 = 0;
        if (this.f11841o != 1) {
            while (i5 < size) {
                ((P0.h) arrayList.get(i5)).f6407b.f311n = P0.k.f6410a;
                i5++;
            }
            return;
        }
        while (i5 < size) {
            P0.h hVar = (P0.h) arrayList.get(i5);
            hVar.f6406a.setValue(Boolean.TRUE);
            hVar.f6407b.f311n = new P0.l(true);
            i5++;
        }
    }
}

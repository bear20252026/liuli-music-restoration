package s0;

import android.view.MotionEvent;
import j3.C0853D;
import java.util.List;
import v.AbstractC1557c;

/* renamed from: s0.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1473h {

    /* renamed from: a, reason: collision with root package name */
    public final List f14623a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14624b;

    /* renamed from: c, reason: collision with root package name */
    public int f14625c;

    public C1473h(List list, C0853D c0853d) {
        this.f14623a = list;
        MotionEvent motionEvent = c0853d != null ? (MotionEvent) ((C0853D) c0853d.f10394o).f10394o : null;
        int i5 = 0;
        this.f14624b = motionEvent != null ? motionEvent.getButtonState() : 0;
        MotionEvent motionEvent2 = c0853d != null ? (MotionEvent) ((C0853D) c0853d.f10394o).f10394o : null;
        if (motionEvent2 != null) {
            motionEvent2.getMetaState();
        }
        MotionEvent motionEvent3 = c0853d != null ? (MotionEvent) ((C0853D) c0853d.f10394o).f10394o : null;
        int i6 = 1;
        if (motionEvent3 == null) {
            int size = list.size();
            while (true) {
                if (i5 >= size) {
                    i6 = 3;
                    break;
                }
                q qVar = (q) list.get(i5);
                if (AbstractC1480o.c(qVar)) {
                    i6 = 2;
                    break;
                } else if (AbstractC1480o.a(qVar)) {
                    break;
                } else {
                    i5++;
                }
            }
        } else {
            int actionMasked = motionEvent3.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        switch (actionMasked) {
                            case 8:
                                i5 = 6;
                                break;
                            case AbstractC1557c.f15654c /* 9 */:
                                i5 = 4;
                                break;
                            case AbstractC1557c.f15656e /* 10 */:
                                i5 = 5;
                                break;
                        }
                        i6 = i5;
                    }
                    i5 = 3;
                    i6 = i5;
                }
                i5 = 2;
                i6 = i5;
            }
            i5 = 1;
            i6 = i5;
        }
        this.f14625c = i6;
    }
}

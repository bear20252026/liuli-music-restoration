package I0;

import android.graphics.Canvas;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;

/* loaded from: classes.dex */
public abstract class A {

    /* renamed from: a, reason: collision with root package name */
    public static final y f3032a = new Canvas();

    /* renamed from: b, reason: collision with root package name */
    public static final long f3033b;

    /* JADX WARN: Type inference failed for: r0v0, types: [I0.y, android.graphics.Canvas] */
    static {
        long j5 = 0;
        f3033b = (j5 & 4294967295L) | (j5 << 32);
    }

    public static final TextDirectionHeuristic a(int i5) {
        return i5 != 0 ? i5 != 1 ? i5 != 2 ? i5 != 3 ? i5 != 4 ? i5 != 5 ? TextDirectionHeuristics.FIRSTSTRONG_LTR : TextDirectionHeuristics.LOCALE : TextDirectionHeuristics.ANYRTL_LTR : TextDirectionHeuristics.FIRSTSTRONG_RTL : TextDirectionHeuristics.FIRSTSTRONG_LTR : TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
    }
}

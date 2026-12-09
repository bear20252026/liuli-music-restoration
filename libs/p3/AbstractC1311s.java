package p3;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* renamed from: p3.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1311s extends AbstractC1310r {
    public static void d0(List list, Comparator comparator) {
        C3.l.f(list, "<this>");
        if (list.size() > 1) {
            Collections.sort(list, comparator);
        }
    }
}

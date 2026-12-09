package p3;

import java.util.Collection;

/* renamed from: p3.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1308p extends AbstractC1307o {
    public static int c0(Iterable iterable, int i5) {
        C3.l.f(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).size() : i5;
    }
}

package c3;

import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: c3.Y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0595Y extends AbstractC0614r {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Comparator f8830o;

    public C0595Y(Comparator comparator) {
        super(7);
        this.f8830o = comparator;
    }

    @Override // c3.AbstractC0614r
    public final Map g() {
        return new TreeMap(this.f8830o);
    }
}

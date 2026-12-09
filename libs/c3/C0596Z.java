package c3;

import java.io.Serializable;
import java.util.ArrayList;

/* renamed from: c3.Z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0596Z implements b3.i, Serializable {

    /* renamed from: n, reason: collision with root package name */
    public final int f8831n;

    public C0596Z(int i5) {
        AbstractC0614r.e(i5, "expectedValuesPerKey");
        this.f8831n = i5;
    }

    @Override // b3.i
    public final Object get() {
        return new ArrayList(this.f8831n);
    }
}

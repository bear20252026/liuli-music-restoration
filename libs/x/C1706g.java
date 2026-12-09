package x;

import f1.AbstractC0703a;

/* renamed from: x.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1706g {

    /* renamed from: a, reason: collision with root package name */
    public final int f16591a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16592b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f16593c;

    public C1706g(int i5, int i6, InterfaceC1718s interfaceC1718s) {
        this.f16591a = i5;
        this.f16592b = i6;
        this.f16593c = interfaceC1718s;
        if (i5 < 0) {
            throw new IllegalArgumentException(AbstractC0703a.g("startIndex should be >= 0, but was ", i5).toString());
        }
        if (i6 <= 0) {
            throw new IllegalArgumentException(AbstractC0703a.g("size should be >0, but was ", i6).toString());
        }
    }
}

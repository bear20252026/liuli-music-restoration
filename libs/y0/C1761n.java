package y0;

import java.util.LinkedHashMap;

/* renamed from: y0.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1761n extends C3.m implements B3.a {

    /* renamed from: p, reason: collision with root package name */
    public static final C1761n f17182p = new C1761n(0, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final C1761n f17183q = new C1761n(0, 1);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f17184o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1761n(int i5, int i6) {
        super(i5);
        this.f17184o = i6;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f17184o) {
            case 0:
                return new LinkedHashMap();
            default:
                return new D(3, 0, false);
        }
    }
}

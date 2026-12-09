package D1;

import K1.InterfaceC0319z;

/* renamed from: D1.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0129n implements b3.i {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f1653n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f1654o;

    public /* synthetic */ C0129n(int i5, Object obj) {
        this.f1653n = i5;
        this.f1654o = obj;
    }

    @Override // b3.i
    public final Object get() {
        switch (this.f1653n) {
            case 0:
                return (InterfaceC0319z) this.f1654o;
            case 1:
                return (j3.y) this.f1654o;
            default:
                try {
                    return (InterfaceC0319z) ((Class) this.f1654o).getConstructor(null).newInstance(null);
                } catch (Exception e5) {
                    throw new IllegalStateException(e5);
                }
        }
    }
}

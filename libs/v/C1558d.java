package v;

/* renamed from: v.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1558d implements InterfaceC1562h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15663a;

    @Override // v.InterfaceC1562h
    public final void c(T0.b bVar, int i5, int[] iArr, int[] iArr2) {
        switch (this.f15663a) {
            case 0:
                AbstractC1564j.c(i5, iArr, iArr2, false);
                return;
            default:
                AbstractC1564j.b(iArr, iArr2, false);
                return;
        }
    }

    public final String toString() {
        switch (this.f15663a) {
            case 0:
                return "Arrangement#Bottom";
            default:
                return "Arrangement#Top";
        }
    }
}

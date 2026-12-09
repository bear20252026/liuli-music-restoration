package C;

/* loaded from: classes.dex */
public final class T0 implements N0.s {

    /* renamed from: a, reason: collision with root package name */
    public final int f813a;

    /* renamed from: b, reason: collision with root package name */
    public final int f814b;

    public /* synthetic */ T0(int i5, int i6) {
        this.f813a = i5;
        this.f814b = i6;
    }

    @Override // N0.s
    public int a(int i5) {
        if (i5 >= 0 && i5 <= this.f814b) {
            AbstractC0073f0.u(i5, this.f813a, i5);
        }
        return i5;
    }

    @Override // N0.s
    public int b(int i5) {
        if (i5 >= 0 && i5 <= this.f813a) {
            AbstractC0073f0.t(i5, this.f814b, i5);
        }
        return i5;
    }
}

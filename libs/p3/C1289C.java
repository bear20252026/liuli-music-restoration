package p3;

/* renamed from: p3.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1289C extends AbstractC1294b {

    /* renamed from: p, reason: collision with root package name */
    public int f13613p;

    /* renamed from: q, reason: collision with root package name */
    public int f13614q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C1290D f13615r;

    public C1289C(C1290D c1290d) {
        this.f13615r = c1290d;
        this.f13613p = c1290d.a();
        this.f13614q = c1290d.f13618p;
    }

    @Override // p3.AbstractC1294b
    public final void a() {
        int i5 = this.f13613p;
        if (i5 == 0) {
            this.f13632n = 2;
            return;
        }
        C1290D c1290d = this.f13615r;
        Object[] objArr = c1290d.f13616n;
        int i6 = this.f13614q;
        this.f13633o = objArr[i6];
        this.f13632n = 1;
        this.f13614q = (i6 + 1) % c1290d.f13617o;
        this.f13613p = i5 - 1;
    }
}

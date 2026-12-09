package e4;

/* loaded from: classes.dex */
public final class B extends AbstractC0691c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f9300a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f9301b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ byte[] f9302c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f9303d;

    public B(v vVar, int i5, byte[] bArr, int i6) {
        this.f9300a = vVar;
        this.f9301b = i5;
        this.f9302c = bArr;
        this.f9303d = i6;
    }

    @Override // e4.AbstractC0691c
    public final void B(r4.A a5) {
        a5.c(this.f9302c, this.f9303d, this.f9301b);
    }

    @Override // e4.AbstractC0691c
    public final long p() {
        return this.f9301b;
    }

    @Override // e4.AbstractC0691c
    public final v q() {
        return this.f9300a;
    }
}

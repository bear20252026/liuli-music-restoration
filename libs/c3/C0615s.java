package c3;

/* renamed from: c3.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0615s extends AbstractC0617u {

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f8908r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ C0619w f8909s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0615s(C0619w c0619w, int i5) {
        super(c0619w);
        this.f8908r = i5;
        this.f8909s = c0619w;
    }

    @Override // c3.AbstractC0617u
    public final Object a(int i5) {
        switch (this.f8908r) {
            case 0:
                return this.f8909s.k()[i5];
            case 1:
                return new C0618v(this.f8909s, i5);
            default:
                return this.f8909s.l()[i5];
        }
    }
}

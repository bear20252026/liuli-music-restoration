package K;

/* renamed from: K.a0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0224a0 extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f3859o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ DialogC0227b0 f3860p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0224a0(DialogC0227b0 dialogC0227b0, int i5) {
        super(1);
        this.f3859o = i5;
        this.f3860p = dialogC0227b0;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f3859o) {
            case 0:
                DialogC0227b0 dialogC0227b0 = this.f3860p;
                if (dialogC0227b0.f3869r.f4222a) {
                    dialogC0227b0.f3868q.a();
                }
                return o3.z.f13166a;
            default:
                DialogC0227b0 dialogC0227b02 = this.f3860p;
                dialogC0227b02.show();
                return new C.r(1, dialogC0227b02);
        }
    }
}

package I1;

/* loaded from: classes.dex */
public final /* synthetic */ class v implements B {

    /* renamed from: o, reason: collision with root package name */
    public static final v f3234o = new v(0);

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f3235n;

    public /* synthetic */ v(int i5) {
        this.f3235n = i5;
    }

    @Override // I1.B
    public int c(Object obj) {
        n nVar = (n) obj;
        switch (this.f3235n) {
            case 1:
                String str = nVar.f3154a;
                if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
                    return 1;
                }
                return (x1.y.f16720a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
            default:
                return nVar.f3154a.startsWith("OMX.google") ? 1 : 0;
        }
    }
}

package C1;

/* loaded from: classes.dex */
public final class i extends Thread {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ H1.b f1150n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(H1.b bVar) {
        super("ExoPlayer:SimpleDecoder");
        this.f1150n = bVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        H1.b bVar = this.f1150n;
        bVar.getClass();
        do {
            try {
            } catch (InterruptedException e5) {
                throw new IllegalStateException(e5);
            }
        } while (bVar.k());
    }
}

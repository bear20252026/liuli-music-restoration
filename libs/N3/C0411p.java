package N3;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: N3.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0411p {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f6085b = AtomicIntegerFieldUpdater.newUpdater(C0411p.class, "_handled$volatile");
    private volatile /* synthetic */ int _handled$volatile;

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f6086a;

    public C0411p(Throwable th, boolean z4) {
        this.f6086a = th;
        this._handled$volatile = z4 ? 1 : 0;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.f6086a + ']';
    }
}

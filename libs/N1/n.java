package N1;

import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import m1.ThreadFactoryC1040a;
import x1.y;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: d, reason: collision with root package name */
    public static final i f5955d = new i(-9223372036854775807L, 2);

    /* renamed from: e, reason: collision with root package name */
    public static final i f5956e = new i(-9223372036854775807L, 3);

    /* renamed from: a, reason: collision with root package name */
    public final ExecutorService f5957a;

    /* renamed from: b, reason: collision with root package name */
    public j f5958b;

    /* renamed from: c, reason: collision with root package name */
    public IOException f5959c;

    public n(String str) {
        String concat = "ExoPlayer:Loader:".concat(str);
        int i5 = y.f16720a;
        this.f5957a = Executors.newSingleThreadExecutor(new ThreadFactoryC1040a(concat, 1));
    }

    public final boolean a() {
        return this.f5958b != null;
    }
}

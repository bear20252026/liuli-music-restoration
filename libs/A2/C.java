package A2;

import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import m.C0993G;
import m.C1000e;

/* loaded from: classes.dex */
public abstract class C extends Service {

    /* renamed from: v, reason: collision with root package name */
    public static final boolean f138v = Log.isLoggable("MBServiceCompat", 3);

    /* renamed from: n, reason: collision with root package name */
    public C0029s f139n;

    /* renamed from: o, reason: collision with root package name */
    public final C0032v f140o = new C0032v(this);

    /* renamed from: p, reason: collision with root package name */
    public final C0026o f141p = new C0026o(this, "android.media.session.MediaController", -1, -1, null);

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f142q = new ArrayList();

    /* renamed from: r, reason: collision with root package name */
    public final C1000e f143r = new C0993G(0);

    /* renamed from: s, reason: collision with root package name */
    public C0026o f144s;

    /* renamed from: t, reason: collision with root package name */
    public final B f145t;

    /* renamed from: u, reason: collision with root package name */
    public d0 f146u;

    /* JADX WARN: Type inference failed for: r0v3, types: [m.e, m.G] */
    public C() {
        B b5 = new B();
        b5.f137b = this;
        this.f145t = b5;
    }

    public abstract E.v a(Bundle bundle);

    @Override // android.app.Service
    public final void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        C0029s c0029s = this.f139n;
        c0029s.getClass();
        r rVar = c0029s.f269b;
        rVar.getClass();
        return rVar.onBind(intent);
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 28) {
            this.f139n = new C0031u(this);
        } else {
            this.f139n = new C0029s(this);
        }
        this.f139n.b();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        this.f145t.f137b = null;
    }
}

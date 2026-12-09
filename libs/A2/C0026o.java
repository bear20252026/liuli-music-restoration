package A2;

import android.os.IBinder;
import java.util.HashMap;

/* renamed from: A2.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0026o implements IBinder.DeathRecipient {

    /* renamed from: a, reason: collision with root package name */
    public final String f261a;

    /* renamed from: b, reason: collision with root package name */
    public final int f262b;

    /* renamed from: c, reason: collision with root package name */
    public final int f263c;

    /* renamed from: d, reason: collision with root package name */
    public final k0 f264d;

    /* renamed from: e, reason: collision with root package name */
    public final C0032v f265e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f266f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C f267g;

    public C0026o(C c5, String str, int i5, int i6, C0032v c0032v) {
        this.f267g = c5;
        this.f261a = str;
        this.f262b = i5;
        this.f263c = i6;
        this.f264d = new k0(i5, i6, str);
        this.f265e = c0032v;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        this.f267g.f145t.post(new RunnableC0025n(0, this));
    }
}

package j3;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.io.File;

/* renamed from: j3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0854a {

    /* renamed from: a, reason: collision with root package name */
    public final C0866m f10395a;

    /* renamed from: b, reason: collision with root package name */
    public final B1.u f10396b;

    /* JADX WARN: Type inference failed for: r1v1, types: [z1.b, android.database.sqlite.SQLiteOpenHelper] */
    public C0854a(Context context, long j5) {
        C3.l.f(context, "context");
        C0866m c0866m = new C0866m(j5);
        this.f10395a = c0866m;
        this.f10396b = new B1.u(new File(context.getCacheDir(), "audio_cache"), c0866m, new SQLiteOpenHelper(context.getApplicationContext(), "exoplayer_internal.db", (SQLiteDatabase.CursorFactory) null, 1));
    }

    public final void a(long j5) {
        this.f10395a.f10451a = j5;
        synchronized (this.f10396b) {
            this.f10395a.a(this.f10396b, 0L);
        }
    }
}

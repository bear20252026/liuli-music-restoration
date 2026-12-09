package m1;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.inputmethod.EditorInfo;
import d.F;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import m.C1001f;
import n1.C1144b;

/* renamed from: m1.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1049j {

    /* renamed from: j, reason: collision with root package name */
    public static final Object f11842j = new Object();

    /* renamed from: k, reason: collision with root package name */
    public static volatile C1049j f11843k;

    /* renamed from: a, reason: collision with root package name */
    public final ReentrantReadWriteLock f11844a;

    /* renamed from: b, reason: collision with root package name */
    public final C1001f f11845b;

    /* renamed from: c, reason: collision with root package name */
    public volatile int f11846c;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f11847d;

    /* renamed from: e, reason: collision with root package name */
    public final C1045f f11848e;

    /* renamed from: f, reason: collision with root package name */
    public final InterfaceC1048i f11849f;

    /* renamed from: g, reason: collision with root package name */
    public final F f11850g;

    /* renamed from: h, reason: collision with root package name */
    public final int f11851h;

    /* renamed from: i, reason: collision with root package name */
    public final C1043d f11852i;

    public C1049j(C1057r c1057r) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f11844a = reentrantReadWriteLock;
        this.f11846c = 3;
        InterfaceC1048i interfaceC1048i = c1057r.f11877a;
        this.f11849f = interfaceC1048i;
        int i5 = c1057r.f11878b;
        this.f11851h = i5;
        this.f11852i = c1057r.f11879c;
        this.f11847d = new Handler(Looper.getMainLooper());
        this.f11845b = new C1001f(0);
        this.f11850g = new F(9);
        C1045f c1045f = new C1045f(this);
        this.f11848e = c1045f;
        reentrantReadWriteLock.writeLock().lock();
        if (i5 == 0) {
            try {
                this.f11846c = 0;
            } catch (Throwable th) {
                this.f11844a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            try {
                interfaceC1048i.a(new C1044e(c1045f));
            } catch (Throwable th2) {
                e(th2);
            }
        }
    }

    public static C1049j a() {
        C1049j c1049j;
        synchronized (f11842j) {
            try {
                c1049j = f11843k;
                if (!(c1049j != null)) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } finally {
            }
        }
        return c1049j;
    }

    public static boolean c() {
        return f11843k != null;
    }

    public final int b() {
        this.f11844a.readLock().lock();
        try {
            return this.f11846c;
        } finally {
            this.f11844a.readLock().unlock();
        }
    }

    public final void d() {
        if (!(this.f11851h == 1)) {
            throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        }
        if (b() == 1) {
            return;
        }
        this.f11844a.writeLock().lock();
        try {
            if (this.f11846c == 0) {
                return;
            }
            this.f11846c = 0;
            this.f11844a.writeLock().unlock();
            C1045f c1045f = this.f11848e;
            C1049j c1049j = c1045f.f11837a;
            try {
                c1049j.f11849f.a(new C1044e(c1045f));
            } catch (Throwable th) {
                c1049j.e(th);
            }
        } finally {
            this.f11844a.writeLock().unlock();
        }
    }

    public final void e(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f11844a.writeLock().lock();
        try {
            this.f11846c = 2;
            arrayList.addAll(this.f11845b);
            this.f11845b.clear();
            this.f11844a.writeLock().unlock();
            this.f11847d.post(new RunnableC1047h(arrayList, this.f11846c, th));
        } catch (Throwable th2) {
            this.f11844a.writeLock().unlock();
            throw th2;
        }
    }

    public final void f() {
        ArrayList arrayList = new ArrayList();
        this.f11844a.writeLock().lock();
        try {
            this.f11846c = 1;
            arrayList.addAll(this.f11845b);
            this.f11845b.clear();
            this.f11844a.writeLock().unlock();
            this.f11847d.post(new RunnableC1047h(arrayList, this.f11846c, null));
        } catch (Throwable th) {
            this.f11844a.writeLock().unlock();
            throw th;
        }
    }

    public final void g(EditorInfo editorInfo) {
        if (b() != 1 || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        C1045f c1045f = this.f11848e;
        c1045f.getClass();
        Bundle bundle = editorInfo.extras;
        C1144b c1144b = (C1144b) c1045f.f11839c.f1760o;
        int a5 = c1144b.a(4);
        bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", a5 != 0 ? ((ByteBuffer) c1144b.f12717q).getInt(a5 + c1144b.f12714n) : 0);
        Bundle bundle2 = editorInfo.extras;
        c1045f.f11837a.getClass();
        bundle2.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
    }
}

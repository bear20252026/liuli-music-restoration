package m1;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.lifecycle.InterfaceC0510e;
import androidx.lifecycle.InterfaceC0524t;
import androidx.lifecycle.J;

/* renamed from: m1.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1050k implements InterfaceC0510e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ J f11853n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ EmojiCompatInitializer f11854o;

    public C1050k(EmojiCompatInitializer emojiCompatInitializer, J j5) {
        this.f11854o = emojiCompatInitializer;
        this.f11853n = j5;
    }

    @Override // androidx.lifecycle.InterfaceC0510e
    public final void b(InterfaceC0524t interfaceC0524t) {
        this.f11854o.getClass();
        (Build.VERSION.SDK_INT >= 28 ? AbstractC1041b.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new g3.v(1), 500L);
        this.f11853n.n(this);
    }
}

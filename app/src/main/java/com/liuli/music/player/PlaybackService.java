/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】Media3 前台播放服务
 * 【原始类名】com.liuli.music.player.PlaybackService
 */
package com.liuli.music.player;

import A1.C0010k;
import C3.l;
import D1.M;
import F1.PlaybackBroadcastReceiver;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import c3.AbstractC0582K;
import c3.C0580I;
import c3.f0;
import com.liuli.music.ui.MainActivity;
import d.F;
import e3.d;
import i3.ServiceLocator;
import j3.PlaybackQueue;
import j3.C0853D;
import j3.C0867n;
import u1.X;
import x1.c;
import x1.y;
import z2.AbstractC1905o0;
import z2.C1916u0;
import z2.O0;

/* loaded from: classes.dex */
public final class PlaybackService extends O0 {

    /* renamed from: z, reason: collision with root package name */
    public static final /* synthetic */ int f9042z = 0;

    /* renamed from: u, reason: collision with root package name */
    public C1916u0 f9043u;

    /* renamed from: v, reason: collision with root package name */
    public PowerManager.WakeLock f9044v;

    /* renamed from: w, reason: collision with root package name */
    public WifiManager.WifiLock f9045w;

    /* renamed from: x, reason: collision with root package name */
    public PlaybackBroadcastReceiver f9046x;

    /* renamed from: y, reason: collision with root package name */
    public final C0867n f9047y = new C0867n(this);

    public final void h() {
        WifiManager.WifiLock wifiLock;
        PowerManager.WakeLock wakeLock;
        try {
            PowerManager.WakeLock wakeLock2 = this.f9044v;
            if (wakeLock2 != null && wakeLock2.isHeld() && (wakeLock = this.f9044v) != null) {
                wakeLock.release();
            }
        } catch (Throwable th) {
            d.J(th);
        }
        try {
            WifiManager.WifiLock wifiLock2 = this.f9045w;
            if (wifiLock2 == null || !wifiLock2.isHeld() || (wifiLock = this.f9045w) == null) {
                return;
            }
            wifiLock.release();
        } catch (Throwable th2) {
            d.J(th2);
        }
    }

    public final void i(boolean z4) {
        WifiManager.WifiLock wifiLock;
        PowerManager.WakeLock wakeLock;
        boolean keepAliveEnabled = ServiceLocator.i().getValue().getKeepAliveEnabled();
        if (!z4 || !keepAliveEnabled) {
            h();
            return;
        }
        try {
            PowerManager.WakeLock wakeLock2 = this.f9044v;
            if (wakeLock2 != null && !wakeLock2.isHeld() && (wakeLock = this.f9044v) != null) {
                wakeLock.acquire();
            }
        } catch (Throwable th) {
            d.J(th);
        }
        try {
            WifiManager.WifiLock wifiLock2 = this.f9045w;
            if (wifiLock2 == null || wifiLock2.isHeld() || (wifiLock = this.f9045w) == null) {
                return;
            }
            wifiLock.acquire();
        } catch (Throwable th2) {
            d.J(th2);
        }
    }

    @Override // z2.O0, android.app.Service
    public final void onCreate() {
        WifiManager.WifiLock createWifiLock;
        PowerManager.WakeLock wakeLock;
        super.onCreate();
        int i5 = 1;
        Intent putExtra = new Intent(this, (Class<?>) MainActivity.class).addFlags(536870912).putExtra("open_player", true);
        l.e(putExtra, "putExtra(...)");
        PendingIntent activity = PendingIntent.getActivity(this, 0, putExtra, 201326592);
        PlaybackQueue c0850a = ServiceLocator.f10139k;
        WifiManager.WifiLock wifiLock = null;
        if (c0850a == null) {
            l.j("engine");
            throw null;
        }
        C0867n c0867n = this.f9047y;
        M m2 = c0850a.f10389f;
        m2.A0(c0867n);
        F f5 = new F(28);
        Bundle bundle = Bundle.EMPTY;
        C0580I c0580i = AbstractC0582K.f8806o;
        f0 f0Var = f0.f8859r;
        if (y.f16720a >= 31) {
            c.d(AbstractC1905o0.a(activity));
        }
        activity.getClass();
        this.f9043u = new C1916u0(this, m2, activity, f0Var, f5, bundle, bundle, new C0853D(new C0010k(this)));
        try {
            Object systemService = getSystemService("power");
            PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
            if (powerManager == null || (wakeLock = powerManager.newWakeLock(1, "liuli:PlaybackKeepAlive")) == null) {
                wakeLock = null;
            } else {
                wakeLock.setReferenceCounted(false);
            }
            this.f9044v = wakeLock;
        } catch (Throwable th) {
            d.J(th);
        }
        try {
            Object systemService2 = getApplicationContext().getSystemService("wifi");
            WifiManager wifiManager = systemService2 instanceof WifiManager ? (WifiManager) systemService2 : null;
            int i6 = Build.VERSION.SDK_INT >= 29 ? 4 : 3;
            if (wifiManager != null && (createWifiLock = wifiManager.createWifiLock(i6, "liuli:WifiKeepAlive")) != null) {
                createWifiLock.setReferenceCounted(false);
                wifiLock = createWifiLock;
            }
            this.f9045w = wifiLock;
        } catch (Throwable th2) {
            d.J(th2);
        }
        i(m2.O());
        if (this.f9046x != null) {
            return;
        }
        PlaybackBroadcastReceiver c0156j = new PlaybackBroadcastReceiver(i5, this);
        IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_OFF");
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                registerReceiver(c0156j, intentFilter, 4);
            } else {
                registerReceiver(c0156j, intentFilter);
            }
            this.f9046x = c0156j;
        } catch (Throwable th3) {
            d.J(th3);
        }
    }

    @Override // z2.O0, android.app.Service
    public final void onDestroy() {
        X c5;
        C1916u0 c1916u0 = this.f9043u;
        if (c1916u0 != null && (c5 = c1916u0.c()) != null) {
            c5.c0(this.f9047y);
        }
        PlaybackBroadcastReceiver c0156j = this.f9046x;
        if (c0156j != null) {
            try {
                unregisterReceiver(c0156j);
            } catch (Throwable th) {
                d.J(th);
            }
        }
        this.f9046x = null;
        h();
        C1916u0 c1916u02 = this.f9043u;
        if (c1916u02 != null) {
            try {
                synchronized (C1916u0.f18258b) {
                    C1916u0.f18259c.remove(c1916u02.f18260a.f17749i);
                }
                c1916u02.f18260a.r();
            } catch (Exception unused) {
            }
        }
        this.f9043u = null;
        super.onDestroy();
    }

    @Override // z2.O0, android.app.Service
    public final int onStartCommand(Intent intent, int i5, int i6) {
        super.onStartCommand(intent, i5, i6);
        return ServiceLocator.i().getValue().getKeepAliveEnabled() ? 1 : 2;
    }

    @Override // android.app.Service
    public final void onTaskRemoved(Intent intent) {
        C1916u0 c1916u0 = this.f9043u;
        X c5 = c1916u0 != null ? c1916u0.c() : null;
        boolean keepAliveEnabled = ServiceLocator.i().getValue().getKeepAliveEnabled();
        if (c5 == null || !c5.D() || c5.P0() == 0 || !keepAliveEnabled) {
            h();
            stopSelf();
        }
    }
}

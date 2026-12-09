/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】锁屏/桌面歌词 Activity
 * 【判断依据】界面文案 "灵动插画" "黑胶歌词" "杂志诗笺"
 * 【原始类名】com.liuli.music.ui.LockScreenActivity
 */
package com.liuli.music.ui;

import F1.PlaybackBroadcastReceiver;
import N.C0346d;
import N.C0351f0;
import android.content.Intent;
import d.l;
import e3.d;
import java.util.List;
import p3.AbstractC1307o;

/* loaded from: classes.dex */
public final class LockScreenActivity extends l {

    /* renamed from: J, reason: collision with root package name */
    public static final List f9048J = AbstractC1307o.W("灵动插画", "黑胶歌词", "杂志诗笺", "竖图景深");
    public PlaybackBroadcastReceiver H;
    public final C0351f0 I = C0346d.O(0);

    /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
    @Override // d.l, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r7) {
        /*
            r6 = this;
            n3.AbstractC1157b.a(r6)
            super.onCreate(r7)
            int r7 = android.os.Build.VERSION.SDK_INT
            r0 = 27
            if (r7 < r0) goto L10
            k3.AbstractC0895F.a(r6)
            goto L19
        L10:
            android.view.Window r0 = r6.getWindow()
            r1 = 524288(0x80000, float:7.34684E-40)
            r0.addFlags(r1)
        L19:
            d.n.a(r6)
            android.content.Intent r0 = r6.getIntent()
            r1 = 4
            if (r0 == 0) goto L3b
            java.lang.String r2 = "style_override"
            r3 = -1
            int r0 = r0.getIntExtra(r2, r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            if (r0 < 0) goto L33
            if (r0 >= r1) goto L33
            goto L34
        L33:
            r2 = 0
        L34:
            if (r2 == 0) goto L3b
            int r0 = r2.intValue()
            goto L45
        L3b:
            long r2 = java.lang.System.currentTimeMillis()
            r4 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 / r4
            int r0 = (int) r2
            r0 = r0 & 32767(0x7fff, float:4.5916E-41)
        L45:
            N.f0 r2 = r6.I
            r2.k(r0)
            android.content.Intent r0 = r6.getIntent()
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L5b
            java.lang.String r4 = "preview"
            boolean r0 = r0.getBooleanExtra(r4, r3)
            if (r0 != r2) goto L5b
            r3 = r2
        L5b:
            if (r3 != 0) goto L7d
            F1.j r0 = new F1.j
            r4 = 2
            r0.<init>(r4, r6)
            android.content.IntentFilter r4 = new android.content.IntentFilter     // Catch: java.lang.Throwable -> L72
            java.lang.String r5 = "android.intent.action.USER_PRESENT"
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L72
            r5 = 33
            if (r7 < r5) goto L74
            r6.registerReceiver(r0, r4, r1)     // Catch: java.lang.Throwable -> L72
            goto L77
        L72:
            r7 = move-exception
            goto L7a
        L74:
            r6.registerReceiver(r0, r4)     // Catch: java.lang.Throwable -> L72
        L77:
            r6.H = r0     // Catch: java.lang.Throwable -> L72
            goto L7d
        L7a:
            e3.d.J(r7)
        L7d:
            k3.G r7 = new k3.G
            r0 = 1
            r7.<init>(r6, r3, r0)
            V.a r0 = new V.a
            r1 = -998754113(0xffffffffc47838bf, float:-992.88666)
            r0.<init>(r1, r7, r2)
            e.AbstractC0651d.a(r6, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.ui.LockScreenActivity.onCreate(android.os.Bundle):void");
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        PlaybackBroadcastReceiver c0156j = this.H;
        if (c0156j != null) {
            try {
                unregisterReceiver(c0156j);
            } catch (Throwable th) {
                d.J(th);
            }
        }
        this.H = null;
        super.onDestroy();
    }

    @Override // d.l, android.app.Activity
    public final void onNewIntent(Intent intent) {
        C3.l.f(intent, "intent");
        super.onNewIntent(intent);
        C0351f0 c0351f0 = this.I;
        c0351f0.k(c0351f0.j() + 1);
    }
}

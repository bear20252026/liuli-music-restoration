/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】播放/锁屏相关广播接收器
 * 【重命名】F1.C0156j → F1.PlaybackBroadcastReceiver（语义推断，非原始命名）
 */
package F1;

import android.R;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.telephony.TelephonyManager;
import android.view.KeyEvent;
import com.liuli.music.data.AppSettings;
import com.liuli.music.player.PlaybackService;
import com.liuli.music.ui.LockScreenActivity;
import i3.ServiceLocator;
import java.util.List;
import java.util.concurrent.Executor;
import v.AbstractC1557c;
import z2.C1916u0;
import z2.L0;

/* renamed from: F1.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class PlaybackBroadcastReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2432a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2433b;

    public /* synthetic */ PlaybackBroadcastReceiver(int i5, Object obj) {
        this.f2432a = i5;
        this.f2433b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        u1.X c5;
        Executor mainExecutor;
        KeyEvent keyEvent;
        int i5 = 0;
        Object obj = this.f2433b;
        switch (this.f2432a) {
            case 0:
                if (isInitialStickyBroadcast()) {
                    return;
                }
                C0157k c0157k = (C0157k) obj;
                c0157k.a(C0152f.b(context, intent, c0157k.f2442i, c0157k.f2441h));
                return;
            case 1:
                if (C3.l.a(intent != null ? intent.getAction() : null, "android.intent.action.SCREEN_OFF")) {
                    AppSettings value = ServiceLocator.i().getValue();
                    PlaybackService playbackService = (PlaybackService) obj;
                    C1916u0 c1916u0 = playbackService.f9043u;
                    if (c1916u0 == null || (c5 = c1916u0.c()) == null || !value.getLockScreenLyrics()) {
                        return;
                    }
                    if ((c5.O() || c5.D()) && c5.L0() != null) {
                        try {
                            Intent intent2 = new Intent(playbackService, (Class<?>) LockScreenActivity.class);
                            intent2.addFlags(805371904);
                            playbackService.startActivity(intent2);
                            return;
                        } catch (Throwable th) {
                            e3.d.J(th);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 2:
                if (C3.l.a(intent != null ? intent.getAction() : null, "android.intent.action.USER_PRESENT")) {
                    List list = LockScreenActivity.f9048J;
                    LockScreenActivity lockScreenActivity = (LockScreenActivity) obj;
                    lockScreenActivity.finish();
                    lockScreenActivity.overridePendingTransition(0, R.anim.fade_out);
                    return;
                }
                return;
            case 3:
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager != null) {
                    try {
                        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                            int type = activeNetworkInfo.getType();
                            if (type != 0) {
                                if (type != 1) {
                                    if (type != 4 && type != 5) {
                                        if (type != 6) {
                                            i5 = type != 9 ? 8 : 7;
                                        }
                                        i5 = 5;
                                    }
                                }
                                i5 = 2;
                            }
                            switch (activeNetworkInfo.getSubtype()) {
                                case 1:
                                case 2:
                                    i5 = 3;
                                    break;
                                case 3:
                                case 4:
                                case AbstractC1557c.f15657f /* 5 */:
                                case AbstractC1557c.f15655d /* 6 */:
                                case 7:
                                case 8:
                                case AbstractC1557c.f15654c /* 9 */:
                                case AbstractC1557c.f15656e /* 10 */:
                                case 11:
                                case 12:
                                case 14:
                                case 15:
                                case 17:
                                    i5 = 4;
                                    break;
                                case 13:
                                    i5 = 5;
                                    break;
                                case 16:
                                case 19:
                                default:
                                    i5 = 6;
                                    break;
                                case 18:
                                    i5 = 2;
                                    break;
                                case 20:
                                    if (x1.y.f16720a >= 29) {
                                        i5 = 9;
                                        break;
                                    }
                                    break;
                            }
                        } else {
                            i5 = 1;
                        }
                    } catch (SecurityException unused) {
                    }
                }
                x1.q qVar = (x1.q) obj;
                if (x1.y.f16720a < 31 || i5 != 5) {
                    x1.q.a(qVar, i5);
                    return;
                }
                try {
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                    telephonyManager.getClass();
                    x1.p pVar = new x1.p(qVar);
                    mainExecutor = context.getMainExecutor();
                    telephonyManager.registerTelephonyCallback(mainExecutor, pVar);
                    telephonyManager.unregisterTelephonyCallback(pVar);
                    return;
                } catch (RuntimeException unused2) {
                    x1.q.a(qVar, 5);
                    return;
                }
            default:
                if (x1.y.a(intent.getAction(), "android.intent.action.MEDIA_BUTTON")) {
                    Uri data = intent.getData();
                    if (x1.y.a(data, data) && (keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) != null) {
                        ((A2.I) ((L0) obj).f17856k.f216b.f1834o).f156a.dispatchMediaButtonEvent(keyEvent);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

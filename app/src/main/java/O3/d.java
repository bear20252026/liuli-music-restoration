/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】悬浮窗权限申请与桌面歌词
 * 【判断依据】界面文案 "请允许“显示在其他应用上层”，返回后再打开开关" "高清原图" " · 原图"
 * 【原始类名】O3.d
 */
package O3;

import B2.C;
import C2.D;
import C3.l;
import G.J;
import L2.h;
import N.C0351f0;
import N.InterfaceC0341a0;
import N.U0;
import V2.p;
import X.v;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.net.Uri;
import android.provider.Settings;
import b4.y;
import com.liuli.music.data.AccountRepo;
import com.liuli.music.data.CookieAccount;
import com.liuli.music.data.PlatformAccounts;
import com.liuli.music.data.PlayerShortcut;
import com.liuli.music.data.Song;
import com.liuli.music.data.source.NeteaseSource;
import d.F;
import e4.PlaylistImportScreen;
import f0.C0699c;
import f0.C0702f;
import f1.AbstractC0703a;
import g0.C0743u;
import g0.L;
import h1.C0792h;
import i0.C0814g;
import i0.InterfaceC0811d;
import i3.ServiceLocator;
import j3.C0860g;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import k3.t0;
import k3.w0;
import l3.S;
import m3.NowPlayingScreen;
import n3.C1159d;
import o3.j;
import o3.z;
import p3.AbstractC1307o;
import s0.C1465B;
import v.AbstractC1557c;
import w.C1602i;
import w0.AbstractC1623Q;
import w0.AbstractC1624S;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements B3.c {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f6351n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f6352o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f6353p;

    public /* synthetic */ d(Object obj, int i5, Object obj2) {
        this.f6351n = i5;
        this.f6352o = obj;
        this.f6353p = obj2;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        long j5;
        int i5 = 3;
        int i6 = 0;
        z zVar = z.f13166a;
        Object obj2 = this.f6353p;
        Object obj3 = this.f6352o;
        switch (this.f6351n) {
            case 0:
                ((e) obj3).f6354p.removeCallbacks((Runnable) obj2);
                return zVar;
            case 1:
                ((V3.c) obj3).f(((V3.b) obj2).f7496o);
                return zVar;
            case 2:
                return AccountRepo.g((String) obj3, (CookieAccount) obj2, (PlatformAccounts) obj);
            case 3:
                return NeteaseSource.c((Song) obj3, (String) obj2, (y) obj);
            case 4:
                String str = (String) obj;
                l.f(str, "it");
                ((v) obj3).put((String) obj2, str);
                return zVar;
            case AbstractC1557c.f15657f /* 5 */:
                w0 w0Var = (w0) obj3;
                if (l.a((t0) w0Var.f10949b.getValue(), (t0) obj2)) {
                    w0Var.d(null);
                }
                return zVar;
            case AbstractC1557c.f15655d /* 6 */:
                C0351f0 c0351f0 = (C0351f0) obj2;
                c0351f0.k(E3.a.g0(((Float) obj).floatValue()));
                ((AudioManager) obj3).setStreamVolume(3, c0351f0.j(), 0);
                return zVar;
            case 7:
                C1602i c1602i = (C1602i) obj;
                l.f(c1602i, "$this$LazyRow");
                List W4 = AbstractC1307o.W(10, 15, 20, 30, 45, 60, 90, 120);
                c1602i.U(W4.size(), null, new J(6, W4), new V.a(-632812321, new D(W4, (B3.a) obj3, (InterfaceC0341a0) obj2), true));
                return zVar;
            case 8:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                if (booleanValue) {
                    List list = C0860g.f10414l;
                    Context context = (Context) obj3;
                    l.f(context, "context");
                    if (!Settings.canDrawOverlays(context)) {
                        ((w0) obj2).e("请允许“显示在其他应用上层”，返回后再打开开关");
                        Intent addFlags = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + context.getPackageName())).addFlags(268435456);
                        l.e(addFlags, "addFlags(...)");
                        context.startActivity(addFlags);
                        return zVar;
                    }
                }
                ServiceLocator.i().update(new S(i5, booleanValue));
                return zVar;
            case AbstractC1557c.f15654c /* 9 */:
                AbstractC1623Q abstractC1623Q = (AbstractC1623Q) obj;
                l.f(abstractC1623Q, "$this$layout");
                for (Object obj4 : (List) obj3) {
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        AbstractC1307o.b0();
                        throw null;
                    }
                    ArrayList arrayList = (ArrayList) obj2;
                    AbstractC1623Q.d(abstractC1623Q, (AbstractC1624S) obj4, ((Number) ((j) arrayList.get(i6)).f13145n).intValue(), ((Number) ((j) arrayList.get(i6)).f13146o).intValue());
                    i6 = i7;
                }
                return zVar;
            case AbstractC1557c.f15656e /* 10 */:
                float floatValue = ((Float) obj).floatValue();
                ((InterfaceC0341a0) obj3).setValue(null);
                if (((Number) ((InterfaceC0341a0) ((U0) obj2)).getValue()).longValue() > 0) {
                    ServiceLocator.h().f10490b.f10389f.V0(floatValue * ((float) ((Number) r11.getValue()).longValue()), 5);
                }
                return zVar;
            case 11:
                h hVar = (h) obj;
                l.f(hVar, "st");
                List list2 = NowPlayingScreen.f12327a;
                ((InterfaceC0341a0) obj3).setValue(Boolean.FALSE);
                p pVar = hVar.f4932b;
                int intrinsicWidth = pVar.f7486a.getIntrinsicWidth();
                int intrinsicHeight = pVar.f7486a.getIntrinsicHeight();
                ((InterfaceC0341a0) obj2).setValue((intrinsicWidth <= 0 || intrinsicHeight <= 0) ? "高清原图" : intrinsicWidth + " × " + intrinsicHeight + " · 原图");
                return zVar;
            case 12:
                PlayerShortcut playerShortcut = (PlayerShortcut) obj;
                l.f(playerShortcut, "it");
                NowPlayingScreen.o((w0) obj3, (InterfaceC0341a0) ((U0) obj2), playerShortcut);
                return zVar;
            case 13:
                List list3 = NowPlayingScreen.f12327a;
                ((B3.c) ((U0) obj2).getValue()).invoke(Float.valueOf(m4.d.p(C0699c.d(((C0699c) obj).f9515a) / ((int) (((C1465B) obj3).f14600J >> 32)), 0.0f, 1.0f)));
                return zVar;
            case 14:
                Float valueOf = Float.valueOf(m4.d.p(C0699c.d(((C0699c) obj).f9515a) / ((int) (((C1465B) obj3).f14600J >> 32)), 0.0f, 1.0f));
                List list4 = NowPlayingScreen.f12327a;
                ((InterfaceC0341a0) obj2).setValue(valueOf);
                return zVar;
            case 15:
                Context context2 = (Context) obj3;
                InterfaceC0341a0 interfaceC0341a0 = (InterfaceC0341a0) obj2;
                Uri uri = (Uri) obj;
                if (uri != null) {
                    try {
                        File file = new File(context2.getFilesDir(), "avatar_" + System.currentTimeMillis() + ".jpg");
                        InputStream openInputStream = context2.getContentResolver().openInputStream(uri);
                        if (openInputStream != null) {
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(file);
                                try {
                                    byte[] bArr = new byte[8192];
                                    for (int read = openInputStream.read(bArr); read >= 0; read = openInputStream.read(bArr)) {
                                        fileOutputStream.write(bArr, 0, read);
                                    }
                                    e4.l.s(fileOutputStream, null);
                                    e4.l.s(openInputStream, null);
                                } finally {
                                }
                            } finally {
                            }
                        }
                        String str2 = (String) interfaceC0341a0.getValue();
                        if (str2 != null) {
                            File file2 = new File(str2);
                            String name = file2.getName();
                            l.e(name, "getName(...)");
                            File file3 = K3.v.g0(false, name, "avatar_") ? file2 : null;
                            if (file3 != null) {
                                file3.delete();
                            }
                        }
                        interfaceC0341a0.setValue(file.getAbsolutePath());
                    } catch (Throwable th) {
                        e3.d.J(th);
                    }
                }
                return zVar;
            case 16:
                C1159d c1159d = (C1159d) obj2;
                InterfaceC0811d interfaceC0811d = (InterfaceC0811d) obj;
                l.f(interfaceC0811d, "$this$Canvas");
                float floatValue2 = ((Number) ((U0) obj3).getValue()).floatValue();
                long Y4 = interfaceC0811d.Y();
                C H = interfaceC0811d.H();
                long P4 = H.P();
                H.I().n();
                try {
                    ((C0792h) H.f450o).u(floatValue2, Y4);
                    InterfaceC0811d.f0(interfaceC0811d, F.F(AbstractC1307o.W(new C0743u(L.d(4284277222L)), new C0743u(c1159d.f12769b), new C0743u(L.d(4294955366L)), new C0743u(L.d(4289956095L)), new C0743u(L.d(4284277222L)))), 0.0f, 0L, 126);
                    return zVar;
                } finally {
                    AbstractC0703a.o(H, P4);
                }
            default:
                InterfaceC0811d interfaceC0811d2 = (InterfaceC0811d) obj;
                l.f(interfaceC0811d2, "$this$Canvas");
                for (o3.p pVar2 : (List) obj3) {
                    float floatValue3 = ((Number) pVar2.f13154n).floatValue();
                    float floatValue4 = ((Number) pVar2.f13155o).floatValue();
                    float floatValue5 = ((Number) pVar2.f13156p).floatValue();
                    float floatValue6 = (((Number) ((U0) obj2).getValue()).floatValue() + floatValue4) % 1.0f;
                    float sin = (((float) Math.sin(6.28f * floatValue6 * 1.5f)) * 18.0f) + (C0702f.d(interfaceC0811d2.d()) * floatValue3);
                    float b5 = ((C0702f.b(interfaceC0811d2.d()) + 40.0f) * floatValue6) - 20.0f;
                    float f5 = 7.0f * floatValue5;
                    float f6 = floatValue6 * 360.0f * floatValue5;
                    long r5 = e3.d.r(sin, b5);
                    C H2 = interfaceC0811d2.H();
                    long P5 = H2.P();
                    H2.I().n();
                    try {
                        ((C0792h) H2.f450o).u(f6, r5);
                        long d5 = L.d(3439313108L);
                        long r6 = e3.d.r(sin - f5, b5 - (0.55f * f5));
                        j5 = P5;
                        try {
                            interfaceC0811d2.m0(d5, r6, PlaylistImportScreen.i(2 * f5, f5 * 1.1f), 1.0f, C0814g.f9978a, null, 3);
                            AbstractC0703a.o(H2, j5);
                        } catch (Throwable th2) {
                            th = th2;
                            AbstractC0703a.o(H2, j5);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        j5 = P5;
                    }
                }
                return zVar;
        }
    }
}

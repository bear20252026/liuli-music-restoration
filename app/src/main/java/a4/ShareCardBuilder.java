/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】分享：生成分享文案与卡片
 * 【判断依据】界面文案 "功能图标：「" "分享歌曲：" "（来自琉璃音乐 · "
 * 【重命名】a4.C0501v → a4.ShareCardBuilder（语义推断，非原始命名）
 */
package a4;

import H0.C0205f;
import N.C0351f0;
import N.InterfaceC0341a0;
import N.U0;
import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.net.Uri;
import b4.AbstractC0551c;
import com.liuli.music.data.DownloadRepo;
import com.liuli.music.data.IconPack;
import com.liuli.music.data.PlayerStyle;
import com.liuli.music.data.PlaylistInfo;
import com.liuli.music.data.Quality;
import com.liuli.music.data.Song;
import com.liuli.music.data.StyleDef;
import com.liuli.music.player.PlaybackService;
import com.liuli.music.ui.WebLoginActivity;
import e0.InterfaceC0664g;
import i3.ServiceLocator;
import j3.C0863j;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import k3.w0;
import m3.NowPlayingScreen;
import m3.T1;
import n3.C1158c;
import p3.AbstractC1291E;
import p3.C1315w;
import u3.AbstractC1548i;
import v.AbstractC1557c;
import z0.C1820h;
import z0.InterfaceC1811c0;

/* renamed from: a4.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class ShareCardBuilder implements B3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f8175n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f8176o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f8177p;

    public /* synthetic */ ShareCardBuilder(Q q5) {
        this.f8175n = 1;
        this.f8176o = "kotlin.Unit";
        this.f8177p = q5;
    }

    /* JADX WARN: Type inference failed for: r0v53, types: [B3.e, u3.i] */
    @Override // B3.a
    public final Object a() {
        String str;
        String[] names;
        o3.z openOutput$lambda$18;
        String str2;
        Object J4;
        int i5 = 3;
        int i6 = 0;
        Object obj = o3.z.f13166a;
        Object obj2 = this.f8176o;
        Object obj3 = this.f8177p;
        switch (this.f8175n) {
            case 0:
                C0502w c0502w = (C0502w) obj3;
                c0502w.getClass();
                Enum[] enumArr = c0502w.f8178a;
                C0500u c0500u = new C0500u((String) obj2, enumArr.length);
                for (Enum r02 : enumArr) {
                    c0500u.m(r02.name(), false);
                }
                return c0500u;
            case 1:
                return m4.d.h((String) obj2, Y3.k.f7901p, new Y3.g[0], new N2.b(i5, (Q) obj3));
            case 2:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                AbstractC0551c abstractC0551c = (AbstractC0551c) obj2;
                Y3.g gVar = (Y3.g) obj3;
                boolean z4 = abstractC0551c.f8697a.f8736m && C3.l.a(gVar.c(), Y3.j.f7897n);
                c4.m.k(gVar, abstractC0551c);
                int e5 = gVar.e();
                for (int i7 = 0; i7 < e5; i7++) {
                    List j5 = gVar.j(i7);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : j5) {
                        if (obj4 instanceof b4.t) {
                            arrayList.add(obj4);
                        }
                    }
                    b4.t tVar = (b4.t) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (tVar != null && (names = tVar.names()) != null) {
                        for (String str3 : names) {
                            if (z4) {
                                str3 = str3.toLowerCase(Locale.ROOT);
                                C3.l.e(str3, "toLowerCase(...)");
                            }
                            c4.m.c(linkedHashMap, gVar, str3, i7);
                        }
                    }
                    if (z4) {
                        str = gVar.f(i7).toLowerCase(Locale.ROOT);
                        C3.l.e(str, "toLowerCase(...)");
                    } else {
                        str = null;
                    }
                    if (str != null) {
                        c4.m.c(linkedHashMap, gVar, str, i7);
                    }
                }
                return linkedHashMap.isEmpty() ? C1315w.f13648n : linkedHashMap;
            case 3:
                openOutput$lambda$18 = DownloadRepo.openOutput$lambda$18((ContentResolver) obj3, (Uri) obj2);
                return openOutput$lambda$18;
            case 4:
                Context context = (Context) obj3;
                context.startActivity(new Intent(context, (Class<?>) WebLoginActivity.class).putExtra("platform", (String) obj2));
                return obj;
            case AbstractC1557c.f15657f /* 5 */:
                ServiceLocator.i().update(new l3.Q((Quality) obj2, i6));
                ((B3.a) obj3).a();
                return obj;
            case AbstractC1557c.f15655d /* 6 */:
                ServiceLocator.i().update(new l3.O((PlayerStyle) obj2, i6));
                ((B3.a) obj3).a();
                return obj;
            case 7:
                ((C0351f0) obj2).k(0);
                ((AudioManager) obj3).setStreamVolume(3, 0, 0);
                return obj;
            case 8:
                ((B3.c) obj3).invoke((C0863j) obj2);
                return obj;
            case AbstractC1557c.f15654c /* 9 */:
                IconPack iconPack = (IconPack) obj2;
                ServiceLocator.i().update(new l3.t0(iconPack, i6));
                ((w0) obj3).e(B1.s.i("功能图标：「", iconPack.getLabel(), "」"));
                return obj;
            case AbstractC1557c.f15656e /* 10 */:
                ((B3.c) obj3).invoke(obj2);
                return obj;
            case 11:
                String id = ((StyleDef) obj2).getId();
                C3.l.f(id, "id");
                ((w0) obj3).c("playlist/style/" + Uri.encode(id));
                return obj;
            case 12:
                String str4 = (String) obj2;
                C3.l.f(str4, "cat");
                ((w0) obj3).c("catlist/" + Uri.encode(str4));
                return obj;
            case 13:
                ((B3.c) obj3).invoke((PlaylistInfo) obj2);
                return obj;
            case 14:
                String str5 = (String) ((InterfaceC0341a0) obj2).getValue();
                C3.l.f(str5, "cat");
                ((w0) obj3).c("catlist/" + Uri.encode(str5));
                return obj;
            case 15:
                C0205f a5 = ((C1820h) ((InterfaceC1811c0) obj3)).a();
                if (a5 != null && (str2 = a5.f2873a) != null) {
                    ((InterfaceC0341a0) obj2).setValue(str2);
                }
                return obj;
            case 16:
                Song song = (Song) obj3;
                Intent putExtra = new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", "分享歌曲：" + song.getTitle() + " - " + song.getArtist() + "（来自琉璃音乐 · " + song.getSource().getLabel() + "）");
                C3.l.e(putExtra, "putExtra(...)");
                ((Context) obj2).startActivity(Intent.createChooser(putExtra, "分享到").addFlags(268435456));
                return obj;
            case 17:
                List list = NowPlayingScreen.f12327a;
                InterfaceC0341a0 interfaceC0341a0 = (InterfaceC0341a0) obj3;
                Float f5 = (Float) interfaceC0341a0.getValue();
                if (f5 != null) {
                    ((B3.c) ((U0) obj2).getValue()).invoke(Float.valueOf(f5.floatValue()));
                }
                interfaceC0341a0.setValue(null);
                return obj;
            case 18:
                InterfaceC0664g.a((InterfaceC0664g) obj3);
                T1 t12 = (T1) obj2;
                t12.j((String) t12.f12173b.getValue());
                return obj;
            case 19:
                ((B3.c) obj3).invoke((String) obj2);
                return obj;
            case 20:
                e0.o oVar = (e0.o) obj2;
                T1 t13 = (T1) obj3;
                t13.getClass();
                t13.f12173b.setValue("");
                t13.f12174c.setValue("");
                t13.f12177f.setValue(null);
                t13.f12179h.setValue(null);
                try {
                    oVar.b();
                } catch (Throwable th) {
                    e3.d.J(th);
                }
                return obj;
            case 21:
                ((w0) obj3).e("已自动适配：" + ((C1158c) obj2).a());
                return obj;
            case 22:
                int i8 = PlaybackService.f9042z;
                Context context2 = (Context) obj3;
                C3.l.f(context2, "ctx");
                try {
                    Intent intent = new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
                    intent.setData(Uri.parse("package:" + context2.getPackageName()));
                    intent.addFlags(268435456);
                    context2.startActivity(intent);
                    J4 = obj;
                } catch (Throwable th2) {
                    J4 = e3.d.J(th2);
                }
                if (!(!(J4 instanceof o3.l))) {
                    AbstractC1291E.w(context2);
                }
                C0351f0 c0351f0 = (C0351f0) obj2;
                c0351f0.k(c0351f0.j() + 1);
                return obj;
            default:
                AbstractC0419y.s((InterfaceC0417w) obj3, null, null, new AbstractC1548i(2, null), 3);
                ((w0) obj2).e("正在后台重新挑选…");
                return obj;
        }
    }

    public /* synthetic */ ShareCardBuilder(Object obj, int i5, Object obj2) {
        this.f8175n = i5;
        this.f8177p = obj;
        this.f8176o = obj2;
    }
}

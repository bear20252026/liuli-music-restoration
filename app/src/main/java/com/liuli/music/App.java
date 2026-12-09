/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】应用入口 Application：初始化全局单例（ServiceLocator 的各仓储）
 * 【原始类名】com.liuli.music.App
 */
package com.liuli.music;

import C3.l;
import K2.f;
import L2.CookieProvider;
import N3.AbstractC0419y;
import S3.c;
import android.app.Application;
import com.liuli.music.data.AccountRepo;
import com.liuli.music.data.CacheRepo;
import com.liuli.music.data.DownloadRepo;
import com.liuli.music.data.HomeRepo;
import com.liuli.music.data.Http;
import com.liuli.music.data.LauncherIcon;
import com.liuli.music.data.LibraryRepo;
import com.liuli.music.data.LyricRepo;
import com.liuli.music.data.RecommendEngine;
import com.liuli.music.data.SettingsRepo;
import com.liuli.music.data.source.SourceManager;
import e3.d;
import i3.ServiceLocator;
import j3.PlaybackQueue;
import j3.C0854a;
import j3.C0860g;
import j3.x;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class App extends Application implements f {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f9004n = 0;

    /* JADX WARN: Type inference failed for: r0v17, types: [B3.e, u3.i] */
    @Override // android.app.Application
    public final void onCreate() {
        super.onCreate();
        ServiceLocator.f10129a = this;
        ServiceLocator.f10132d = new AccountRepo(this);
        ServiceLocator.f10131c = new Http();
        ServiceLocator.e().setCookieProvider(new CookieProvider(15));
        ServiceLocator.f10133e = new SettingsRepo(this);
        c cVar = ServiceLocator.f10130b;
        ServiceLocator.f10134f = new LibraryRepo(this, cVar);
        ServiceLocator.f10135g = new SourceManager(ServiceLocator.e(), ServiceLocator.a(), ServiceLocator.i());
        ServiceLocator.f10136h = new RecommendEngine(ServiceLocator.j(), ServiceLocator.f(), ServiceLocator.a(), ServiceLocator.i());
        SourceManager j5 = ServiceLocator.j();
        RecommendEngine recommendEngine = ServiceLocator.f10136h;
        if (recommendEngine == null) {
            l.j("recommend");
            throw null;
        }
        ServiceLocator.f10137i = new HomeRepo(this, j5, recommendEngine);
        ServiceLocator.f10138j = new C0854a(this, ((ServiceLocator.i().getValue().getCacheLimitMb() * CacheRepo.MB) * 8) / 10);
        SourceManager j6 = ServiceLocator.j();
        LibraryRepo f5 = ServiceLocator.f();
        C0854a c0854a = ServiceLocator.f10138j;
        if (c0854a == null) {
            l.j("audioCache");
            throw null;
        }
        ServiceLocator.f10139k = new PlaybackQueue(this, j6, f5, c0854a);
        ServiceLocator.f10140l = new LyricRepo(ServiceLocator.j(), ServiceLocator.f(), cVar);
        PlaybackQueue c0850a = ServiceLocator.f10139k;
        if (c0850a == null) {
            l.j("engine");
            throw null;
        }
        ServiceLocator.f10141m = new x(this, c0850a, ServiceLocator.f(), ServiceLocator.i(), ServiceLocator.g(), ServiceLocator.j(), cVar);
        ServiceLocator.f10142n = new DownloadRepo(this, ServiceLocator.e().getClient(), ServiceLocator.j(), ServiceLocator.f(), ServiceLocator.i(), cVar);
        C0854a c0854a2 = ServiceLocator.f10138j;
        if (c0854a2 == null) {
            l.j("audioCache");
            throw null;
        }
        ServiceLocator.f10143o = new CacheRepo(this, c0854a2, ServiceLocator.d(), ServiceLocator.i());
        ServiceLocator.f10144p = new C0860g(this, ServiceLocator.h(), ServiceLocator.g(), ServiceLocator.i(), cVar);
        AbstractC0419y.s(cVar, null, null, new AbstractC1548i(2, null), 3);
        try {
            LauncherIcon.INSTANCE.apply(this, ServiceLocator.i().getValue().getAppIcon());
        } catch (Throwable th) {
            d.J(th);
        }
    }
}

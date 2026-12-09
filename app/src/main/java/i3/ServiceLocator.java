/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】全局依赖容器 ServiceLocator（AccountRepo/Http/SettingsRepo/LibraryRepo…）
 * 【重命名】i3.AbstractC0835d → i3.ServiceLocator（语义推断，非原始命名）
 */
package i3;

import C3.l;
import N3.AbstractC0419y;
import N3.G;
import N3.n0;
import S3.m;
import U3.e;
import android.app.Application;
import com.liuli.music.data.AccountRepo;
import com.liuli.music.data.CacheRepo;
import com.liuli.music.data.DownloadRepo;
import com.liuli.music.data.HomeRepo;
import com.liuli.music.data.Http;
import com.liuli.music.data.LibraryRepo;
import com.liuli.music.data.LyricRepo;
import com.liuli.music.data.RecommendEngine;
import com.liuli.music.data.SettingsRepo;
import com.liuli.music.data.source.SourceManager;
import e1.AvatarComponents;
import j3.PlaybackQueue;
import j3.C0854a;
import j3.C0860g;
import j3.x;

/* renamed from: i3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class ServiceLocator {

    /* renamed from: a, reason: collision with root package name */
    public static Application f10129a;

    /* renamed from: b, reason: collision with root package name */
    public static final S3.c f10130b;

    /* renamed from: c, reason: collision with root package name */
    public static Http f10131c;

    /* renamed from: d, reason: collision with root package name */
    public static AccountRepo f10132d;

    /* renamed from: e, reason: collision with root package name */
    public static SettingsRepo f10133e;

    /* renamed from: f, reason: collision with root package name */
    public static LibraryRepo f10134f;

    /* renamed from: g, reason: collision with root package name */
    public static SourceManager f10135g;

    /* renamed from: h, reason: collision with root package name */
    public static RecommendEngine f10136h;

    /* renamed from: i, reason: collision with root package name */
    public static HomeRepo f10137i;

    /* renamed from: j, reason: collision with root package name */
    public static C0854a f10138j;

    /* renamed from: k, reason: collision with root package name */
    public static PlaybackQueue f10139k;

    /* renamed from: l, reason: collision with root package name */
    public static LyricRepo f10140l;

    /* renamed from: m, reason: collision with root package name */
    public static x f10141m;

    /* renamed from: n, reason: collision with root package name */
    public static DownloadRepo f10142n;

    /* renamed from: o, reason: collision with root package name */
    public static CacheRepo f10143o;

    /* renamed from: p, reason: collision with root package name */
    public static C0860g f10144p;

    static {
        n0 b5 = AbstractC0419y.b();
        e eVar = G.f6020a;
        f10130b = AbstractC0419y.a(AvatarComponents.x(b5, m.f7169a.f6357s));
    }

    public static AccountRepo a() {
        AccountRepo accountRepo = f10132d;
        if (accountRepo != null) {
            return accountRepo;
        }
        l.j("accounts");
        throw null;
    }

    public static CacheRepo b() {
        CacheRepo cacheRepo = f10143o;
        if (cacheRepo != null) {
            return cacheRepo;
        }
        l.j("cache");
        throw null;
    }

    public static DownloadRepo c() {
        DownloadRepo downloadRepo = f10142n;
        if (downloadRepo != null) {
            return downloadRepo;
        }
        l.j("downloads");
        throw null;
    }

    public static HomeRepo d() {
        HomeRepo homeRepo = f10137i;
        if (homeRepo != null) {
            return homeRepo;
        }
        l.j("home");
        throw null;
    }

    public static Http e() {
        Http http = f10131c;
        if (http != null) {
            return http;
        }
        l.j("http");
        throw null;
    }

    public static LibraryRepo f() {
        LibraryRepo libraryRepo = f10134f;
        if (libraryRepo != null) {
            return libraryRepo;
        }
        l.j("library");
        throw null;
    }

    public static LyricRepo g() {
        LyricRepo lyricRepo = f10140l;
        if (lyricRepo != null) {
            return lyricRepo;
        }
        l.j("lyrics");
        throw null;
    }

    public static x h() {
        x xVar = f10141m;
        if (xVar != null) {
            return xVar;
        }
        l.j("player");
        throw null;
    }

    public static SettingsRepo i() {
        SettingsRepo settingsRepo = f10133e;
        if (settingsRepo != null) {
            return settingsRepo;
        }
        l.j("settings");
        throw null;
    }

    public static SourceManager j() {
        SourceManager sourceManager = f10135g;
        if (sourceManager != null) {
            return sourceManager;
        }
        l.j("sources");
        throw null;
    }
}

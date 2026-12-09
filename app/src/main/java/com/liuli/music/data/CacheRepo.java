/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】缓存统计与清理（歌曲/封面/整包）
 * 【原始类名】com.liuli.music.data.CacheRepo
 */
package com.liuli.music.data;

import C3.l;
import N3.AbstractC0419y;
import N3.G;
import android.content.Context;
import j3.C0854a;
import java.io.File;
import o3.z;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public final class CacheRepo {
    public static final long MB = 1048576;
    private final C0854a audioCache;
    private final Context context;
    private final HomeRepo home;
    private final SettingsRepo settings;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(C3.g gVar) {
            this();
        }
    }

    public CacheRepo(Context context, C0854a c0854a, HomeRepo homeRepo, SettingsRepo settingsRepo) {
        l.f(context, "context");
        l.f(c0854a, "audioCache");
        l.f(homeRepo, "home");
        l.f(settingsRepo, "settings");
        this.context = context;
        this.audioCache = c0854a;
        this.home = homeRepo;
        this.settings = settingsRepo;
    }

    public static /* synthetic */ Object clear$default(CacheRepo cacheRepo, boolean z4, boolean z5, boolean z6, String str, InterfaceC1488d interfaceC1488d, int i5, Object obj) {
        if ((i5 & 8) != 0) {
            str = null;
        }
        return cacheRepo.clear(z4, z5, z6, str, interfaceC1488d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long dirSize(File file) {
        long j5 = 0;
        if (file.exists()) {
            z3.g gVar = z3.g.f18345n;
            J3.g gVar2 = new J3.g(new J3.h(new J3.j(file), true, new d(0)));
            while (gVar2.hasNext()) {
                j5 += ((File) gVar2.next()).length();
            }
        }
        return j5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean dirSize$lambda$0(File file) {
        l.f(file, "it");
        return file.isFile();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File getImageDir() {
        return new File(this.context.getCacheDir(), "image_cache");
    }

    public final void applyLimit(int i5) {
        this.audioCache.a(((i5 * MB) * 8) / 10);
    }

    public final Object autoClean(InterfaceC1488d interfaceC1488d) {
        U3.e eVar = G.f6020a;
        return AbstractC0419y.B(U3.d.f7299p, new CacheRepo$autoClean$2(this, null), interfaceC1488d);
    }

    public final Object clear(boolean z4, boolean z5, boolean z6, String str, InterfaceC1488d interfaceC1488d) {
        U3.e eVar = G.f6020a;
        Object B4 = AbstractC0419y.B(U3.d.f7299p, new CacheRepo$clear$2(z4, this, str, z5, z6, null), interfaceC1488d);
        return B4 == t3.a.f14864n ? B4 : z.f13166a;
    }

    public final Object sizes(InterfaceC1488d interfaceC1488d) {
        U3.e eVar = G.f6020a;
        return AbstractC0419y.B(U3.d.f7299p, new CacheRepo$sizes$2(this, null), interfaceC1488d);
    }
}

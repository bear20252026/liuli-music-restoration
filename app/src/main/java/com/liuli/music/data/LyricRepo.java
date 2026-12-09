/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】歌词仓储：拉取 + 解析 + 缓存
 * 【原始类名】com.liuli.music.data.LyricRepo
 */
package com.liuli.music.data;

import C3.l;
import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import N3.Y;
import Q3.AbstractC0448i;
import Q3.B;
import Q3.Q;
import Q3.T;
import Q3.z;
import com.liuli.music.data.source.SourceManager;
import p3.C1314v;

/* loaded from: classes.dex */
public final class LyricRepo {
    public static final int $stable = 8;
    private final z _state;
    private Y job;
    private final LibraryRepo library;
    private final InterfaceC0417w scope;
    private final SourceManager sources;
    private final Q state;

    public LyricRepo(SourceManager sourceManager, LibraryRepo libraryRepo, InterfaceC0417w interfaceC0417w) {
        l.f(sourceManager, "sources");
        l.f(libraryRepo, "library");
        l.f(interfaceC0417w, "scope");
        this.sources = sourceManager;
        this.library = libraryRepo;
        this.scope = interfaceC0417w;
        T b5 = AbstractC0448i.b(new LyricState(null, null, false, false, 15, null));
        this._state = b5;
        this.state = new B(b5);
    }

    public final Q getState() {
        return this.state;
    }

    public final void load(Song song) {
        if (song == null) {
            Y y2 = this.job;
            if (y2 != null) {
                y2.c(null);
            }
            z zVar = this._state;
            LyricState lyricState = new LyricState(null, null, false, false, 15, null);
            T t4 = (T) zVar;
            t4.getClass();
            t4.m(null, lyricState);
            return;
        }
        if (l.a(((LyricState) ((T) this._state).getValue()).getSongKey(), song.getKey()) && !((LyricState) ((T) this._state).getValue()).getLoading() && (!((LyricState) ((T) this._state).getValue()).getLines().isEmpty())) {
            return;
        }
        Y y4 = this.job;
        if (y4 != null) {
            y4.c(null);
        }
        z zVar2 = this._state;
        LyricState lyricState2 = new LyricState(song.getKey(), C1314v.f13647n, true, false, 8, null);
        T t5 = (T) zVar2;
        t5.getClass();
        t5.m(null, lyricState2);
        this.job = AbstractC0419y.s(this.scope, null, null, new LyricRepo$load$1(this, song, null), 3);
    }
}

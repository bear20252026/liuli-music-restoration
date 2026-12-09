/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "我喜欢的音乐"
 * 【原始类名】com.liuli.music.data.LibraryRepo$load$2
 */
package com.liuli.music.data;

import N3.InterfaceC0417w;
import b4.AbstractC0551c;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import o3.l;
import o3.z;
import p3.AbstractC1306n;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;
import u3.InterfaceC1544e;

@InterfaceC1544e(c = "com.liuli.music.data.LibraryRepo$load$2", f = "LibraryRepo.kt", l = {}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class LibraryRepo$load$2 extends AbstractC1548i implements B3.e {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ LibraryRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LibraryRepo$load$2(LibraryRepo libraryRepo, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.this$0 = libraryRepo;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        LibraryRepo$load$2 libraryRepo$load$2 = new LibraryRepo$load$2(this.this$0, interfaceC1488d);
        libraryRepo$load$2.L$0 = obj;
        return libraryRepo$load$2;
    }

    @Override // B3.e
    public final Object invoke(InterfaceC0417w interfaceC0417w, InterfaceC1488d interfaceC1488d) {
        return ((LibraryRepo$load$2) create(interfaceC0417w, interfaceC1488d)).invokeSuspend(z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        File file;
        Object J4;
        File file2;
        t3.a aVar = t3.a.f14864n;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        e3.d.a0(obj);
        file = this.this$0.file;
        if (file.exists()) {
            LibraryRepo libraryRepo = this.this$0;
            try {
                AbstractC0551c appJson = JsonKt.getAppJson();
                W3.a serializer = LibraryData.Companion.serializer();
                file2 = libraryRepo.file;
                J4 = (LibraryData) appJson.a(z3.h.D(file2), serializer);
            } catch (Throwable th) {
                J4 = e3.d.J(th);
            }
            LibraryRepo libraryRepo2 = this.this$0;
            if (!(J4 instanceof l)) {
                LibraryData libraryData = (LibraryData) J4;
                List<UserPlaylist> playlists = libraryData.getPlaylists();
                if (!(playlists instanceof Collection) || !playlists.isEmpty()) {
                    Iterator<T> it = playlists.iterator();
                    while (it.hasNext()) {
                        if (C3.l.a(((UserPlaylist) it.next()).getId(), LibraryRepo.LIKED_ID)) {
                            break;
                        }
                    }
                }
                libraryData = libraryData.copy((r23 & 1) != 0 ? libraryData.playlists : AbstractC1306n.x0(e4.l.G(new UserPlaylist(LibraryRepo.LIKED_ID, "我喜欢的音乐", (String) null, (String) null, (List) null, 0L, (String) null, 124, (C3.g) null)), libraryData.getPlaylists()), (r23 & 2) != 0 ? libraryData.recent : null, (r23 & 4) != 0 ? libraryData.downloads : null, (r23 & 8) != 0 ? libraryData.listenMs : 0L, (r23 & 16) != 0 ? libraryData.playCount : null, (r23 & 32) != 0 ? libraryData.lastQueue : null, (r23 & 64) != 0 ? libraryData.lastIndex : 0, (r23 & 128) != 0 ? libraryData.lastPositionMs : 0L);
                libraryRepo2.set(libraryData, false);
            }
        }
        this.this$0.loaded = true;
        return z.f13166a;
    }
}

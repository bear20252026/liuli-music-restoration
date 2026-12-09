/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】L2.D
 */
package L2;

import com.liuli.music.data.AccountRepo;
import com.liuli.music.data.AppSettings;
import com.liuli.music.data.LibraryData;
import com.liuli.music.data.LibraryRepo;
import com.liuli.music.data.PlatformAccounts;
import com.liuli.music.data.SettingsRepo;
import com.liuli.music.data.source.NeteaseSource;
import m3.C1116s;
import v.AbstractC1557c;

/* loaded from: classes.dex */
public final /* synthetic */ class D implements B3.c {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f4899n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f4900o;

    public /* synthetic */ D(String str, int i5) {
        this.f4899n = i5;
        this.f4900o = str;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        PlatformAccounts clear$lambda$14;
        LibraryData deletePlaylist$lambda$11;
        LibraryData removeDownload$lambda$29;
        AppSettings addSearchHistory$lambda$3;
        o3.z simiSongs$lambda$21;
        o3.z playlistMeta$lambda$9;
        o3.z songDetails$lambda$12;
        switch (this.f4899n) {
            case 0:
                F0.i iVar = (F0.i) obj;
                F0.s.d(iVar, this.f4900o);
                F0.s.f(iVar, 5);
                return o3.z.f13166a;
            case 1:
                clear$lambda$14 = AccountRepo.clear$lambda$14(this.f4900o, (PlatformAccounts) obj);
                return clear$lambda$14;
            case 2:
                deletePlaylist$lambda$11 = LibraryRepo.deletePlaylist$lambda$11(this.f4900o, (LibraryData) obj);
                return deletePlaylist$lambda$11;
            case 3:
                removeDownload$lambda$29 = LibraryRepo.removeDownload$lambda$29(this.f4900o, (LibraryData) obj);
                return removeDownload$lambda$29;
            case 4:
                addSearchHistory$lambda$3 = SettingsRepo.addSearchHistory$lambda$3(this.f4900o, (AppSettings) obj);
                return addSearchHistory$lambda$3;
            case AbstractC1557c.f15657f /* 5 */:
                simiSongs$lambda$21 = NeteaseSource.simiSongs$lambda$21(this.f4900o, (b4.y) obj);
                return simiSongs$lambda$21;
            case AbstractC1557c.f15655d /* 6 */:
                playlistMeta$lambda$9 = NeteaseSource.playlistMeta$lambda$9(this.f4900o, (b4.y) obj);
                return playlistMeta$lambda$9;
            case 7:
                songDetails$lambda$12 = NeteaseSource.songDetails$lambda$12(this.f4900o, (b4.y) obj);
                return songDetails$lambda$12;
            default:
                C3.l.f((r1.b) obj, "$this$viewModel");
                return new C1116s(this.f4900o);
        }
    }
}

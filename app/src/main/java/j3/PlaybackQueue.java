/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】播放队列与当前曲目状态
 * 【重命名】j3.C0850A → j3.PlaybackQueue（语义推断，非原始命名）
 */
package j3;

import D1.C0129n;
import D1.C0132q;
import D1.G;
import D1.M;
import F1.L;
import K1.C0309o;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import c3.f0;
import com.liuli.music.data.Catalog;
import com.liuli.music.data.DownloadedSong;
import com.liuli.music.data.JsonKt;
import com.liuli.music.data.LibraryRepo;
import com.liuli.music.data.ModelsKt;
import com.liuli.music.data.Quality;
import com.liuli.music.data.Song;
import com.liuli.music.data.source.SourceManager;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import u1.C1513A;
import u1.C1518e;
import u1.C1534v;
import u1.C1535w;
import u1.C1537y;
import u1.C1538z;
import u1.J;

/* renamed from: j3.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class PlaybackQueue {

    /* renamed from: a, reason: collision with root package name */
    public final Context f10384a;

    /* renamed from: b, reason: collision with root package name */
    public final SourceManager f10385b;

    /* renamed from: c, reason: collision with root package name */
    public final LibraryRepo f10386c;

    /* renamed from: d, reason: collision with root package name */
    public final C0861h f10387d;

    /* renamed from: e, reason: collision with root package name */
    public final x1.q f10388e;

    /* renamed from: f, reason: collision with root package name */
    public final M f10389f;

    /* JADX WARN: Type inference failed for: r10v1, types: [j3.h, v1.e] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, x1.q] */
    public PlaybackQueue(Context context, SourceManager sourceManager, LibraryRepo libraryRepo, C0854a c0854a) {
        C3.l.f(context, "context");
        this.f10384a = context;
        this.f10385b = sourceManager;
        this.f10386c = libraryRepo;
        ?? eVar = new v1.e();
        eVar.f10427j = new float[10];
        eVar.f10429l = true;
        eVar.f10430m = new double[50];
        eVar.f10431n = new boolean[10];
        eVar.f10432o = new double[0];
        eVar.f10433p = 2;
        eVar.f10434q = 1.0d;
        this.f10387d = eVar;
        A1.q qVar = new A1.q(0);
        qVar.f108r = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36";
        qVar.f106p = true;
        qVar.f104n = 10000;
        qVar.f105o = 15000;
        G g5 = new G(15, this);
        ?? obj = new Object();
        obj.f16701p = new Object();
        obj.f16700o = c0854a.f10396b;
        obj.f16702q = new E.v(qVar, 3, g5);
        obj.f16699n = 2;
        this.f10388e = obj;
        C0853D c0853d = new C0853D(obj, new E.v(context, qVar));
        C0132q c0132q = new C0132q(context, new y(this, context));
        C0309o c0309o = new C0309o(c0853d, new Q1.l());
        x1.c.i(!c0132q.f1702x);
        c0132q.f1682d = new C0129n(0, c0309o);
        C1518e c1518e = new C1518e(2, 0, 1, 1, 0);
        x1.c.i(!c0132q.f1702x);
        c0132q.f1689k = c1518e;
        c0132q.f1690l = true;
        x1.c.i(!c0132q.f1702x);
        c0132q.f1692n = true;
        x1.c.i(!c0132q.f1702x);
        c0132q.f1691m = 2;
        x1.c.i(!c0132q.f1702x);
        c0132q.f1702x = true;
        this.f10389f = new M(c0132q);
    }

    /* JADX WARN: Type inference failed for: r11v1, types: [u1.w, u1.x] */
    /* JADX WARN: Type inference failed for: r2v1, types: [u1.I, java.lang.Object] */
    public final u1.G a(Song song, Quality quality) {
        Uri build;
        Uri parse;
        String uri;
        C3.l.f(song, "song");
        C3.l.f(quality, "quality");
        DownloadedSong download = this.f10386c.download(song.getKey());
        if (download == null || (uri = download.getUri()) == null || (build = Uri.parse(uri)) == null) {
            byte[] bytes = JsonKt.getAppJson().b(Song.Companion.serializer(), song).getBytes(K3.a.f4666a);
            C3.l.e(bytes, "getBytes(...)");
            build = new Uri.Builder().scheme("lmusic").authority("song").appendQueryParameter("q", quality.name()).appendQueryParameter("d", Base64.encodeToString(bytes, 11)).build();
            C3.l.e(build, "build(...)");
        }
        Uri uri2 = build;
        String sizedCover = ModelsKt.sizedCover(song.getCoverUrl(), 500);
        if (sizedCover == null || (parse = Uri.parse(sizedCover)) == null) {
            parse = Uri.parse("android.resource://" + this.f10384a.getPackageName() + "/" + Catalog.INSTANCE.fallbackCover(song.getKey()));
        }
        Bundle bundle = new Bundle();
        bundle.putString("song", JsonKt.getAppJson().b(Song.Companion.serializer(), song));
        ?? obj = new Object();
        obj.f14978a = song.getTitle();
        obj.f14979b = song.getArtist();
        obj.f14980c = song.getAlbum();
        obj.f14990m = parse;
        obj.H = bundle;
        J j5 = new J(obj);
        C1534v c1534v = new C1534v();
        L l5 = new L();
        List emptyList = Collections.emptyList();
        f0 f0Var = f0.f8859r;
        C1538z c1538z = new C1538z();
        u1.C c5 = u1.C.f14928d;
        String key = song.getKey();
        key.getClass();
        String t4 = download == null ? B1.s.t(song.getKey(), "|", quality.name()) : null;
        x1.c.i(((Uri) l5.f2283e) == null || ((UUID) l5.f2282d) != null);
        return new u1.G(key, new C1535w(c1534v), new u1.B(uri2, null, ((UUID) l5.f2282d) != null ? new C1537y(l5) : null, null, emptyList, t4, f0Var, null, -9223372036854775807L), new C1513A(c1538z), j5, c5);
    }
}

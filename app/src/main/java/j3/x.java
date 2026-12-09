/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】睡眠定时：N 分钟后停止播放
 * 【判断依据】界面文案 " 分钟后，播完当前歌曲停止" " 分钟后停止播放"
 * 【原始类名】j3.x
 */
package j3;

import A1.C0010k;
import D1.M;
import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import N3.m0;
import Q3.AbstractC0448i;
import Q3.F;
import Q3.T;
import android.content.ComponentName;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import c3.AbstractC0582K;
import com.liuli.music.data.AppSettings;
import com.liuli.music.data.LibraryRepo;
import com.liuli.music.data.LyricRepo;
import com.liuli.music.data.Quality;
import com.liuli.music.data.RepeatMode;
import com.liuli.music.data.SettingsRepo;
import com.liuli.music.data.Song;
import com.liuli.music.data.source.SourceManager;
import com.liuli.music.player.PlaybackService;
import f1.AbstractC0703a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p3.AbstractC1293a;
import p3.AbstractC1307o;
import p3.AbstractC1308p;
import p3.C1314v;
import u1.G;
import u1.Q;
import u1.f0;
import v3.C1592b;
import z2.B1;
import z2.C1859A;
import z2.C1925z;
import z2.RunnableC1917v;

/* loaded from: classes.dex */
public final class x {

    /* renamed from: A, reason: collision with root package name */
    public final F f10482A;

    /* renamed from: B, reason: collision with root package name */
    public final F f10483B;

    /* renamed from: C, reason: collision with root package name */
    public m0 f10484C;

    /* renamed from: D, reason: collision with root package name */
    public m0 f10485D;

    /* renamed from: E, reason: collision with root package name */
    public int f10486E;

    /* renamed from: F, reason: collision with root package name */
    public String f10487F;

    /* renamed from: G, reason: collision with root package name */
    public String f10488G;

    /* renamed from: a, reason: collision with root package name */
    public final Context f10489a;

    /* renamed from: b, reason: collision with root package name */
    public final PlaybackQueue f10490b;

    /* renamed from: c, reason: collision with root package name */
    public final LibraryRepo f10491c;

    /* renamed from: d, reason: collision with root package name */
    public final SettingsRepo f10492d;

    /* renamed from: e, reason: collision with root package name */
    public final LyricRepo f10493e;

    /* renamed from: f, reason: collision with root package name */
    public final SourceManager f10494f;

    /* renamed from: g, reason: collision with root package name */
    public final InterfaceC0417w f10495g;

    /* renamed from: h, reason: collision with root package name */
    public final T f10496h;

    /* renamed from: i, reason: collision with root package name */
    public final Q3.B f10497i;

    /* renamed from: j, reason: collision with root package name */
    public final T f10498j;

    /* renamed from: k, reason: collision with root package name */
    public final Q3.B f10499k;

    /* renamed from: l, reason: collision with root package name */
    public final T f10500l;

    /* renamed from: m, reason: collision with root package name */
    public final Q3.B f10501m;

    /* renamed from: n, reason: collision with root package name */
    public final T f10502n;

    /* renamed from: o, reason: collision with root package name */
    public final Q3.B f10503o;

    /* renamed from: p, reason: collision with root package name */
    public final T f10504p;

    /* renamed from: q, reason: collision with root package name */
    public final Q3.B f10505q;

    /* renamed from: r, reason: collision with root package name */
    public final T f10506r;

    /* renamed from: s, reason: collision with root package name */
    public final Q3.B f10507s;

    /* renamed from: t, reason: collision with root package name */
    public final T f10508t;

    /* renamed from: u, reason: collision with root package name */
    public final Q3.B f10509u;

    /* renamed from: v, reason: collision with root package name */
    public final T f10510v;

    /* renamed from: w, reason: collision with root package name */
    public final Q3.B f10511w;

    /* renamed from: x, reason: collision with root package name */
    public final T f10512x;

    /* renamed from: y, reason: collision with root package name */
    public final Q3.B f10513y;

    /* renamed from: z, reason: collision with root package name */
    public final T f10514z;

    public x(Context context, PlaybackQueue c0850a, LibraryRepo libraryRepo, SettingsRepo settingsRepo, LyricRepo lyricRepo, SourceManager sourceManager, S3.c cVar) {
        C3.l.f(context, "context");
        C3.l.f(cVar, "scope");
        this.f10489a = context;
        this.f10490b = c0850a;
        this.f10491c = libraryRepo;
        this.f10492d = settingsRepo;
        this.f10493e = lyricRepo;
        this.f10494f = sourceManager;
        this.f10495g = cVar;
        T b5 = AbstractC0448i.b(null);
        this.f10496h = b5;
        this.f10497i = new Q3.B(b5);
        T b6 = AbstractC0448i.b(C1314v.f13647n);
        this.f10498j = b6;
        this.f10499k = new Q3.B(b6);
        T b7 = AbstractC0448i.b(-1);
        this.f10500l = b7;
        this.f10501m = new Q3.B(b7);
        Boolean bool = Boolean.FALSE;
        T b8 = AbstractC0448i.b(bool);
        this.f10502n = b8;
        this.f10503o = new Q3.B(b8);
        T b9 = AbstractC0448i.b(bool);
        this.f10504p = b9;
        this.f10505q = new Q3.B(b9);
        T b10 = AbstractC0448i.b(0L);
        this.f10506r = b10;
        this.f10507s = new Q3.B(b10);
        T b11 = AbstractC0448i.b(settingsRepo.getValue().getRepeatMode());
        this.f10508t = b11;
        this.f10509u = new Q3.B(b11);
        T b12 = AbstractC0448i.b(Float.valueOf(1.0f));
        this.f10510v = b12;
        this.f10511w = new Q3.B(b12);
        T b13 = AbstractC0448i.b(null);
        this.f10512x = b13;
        this.f10513y = new Q3.B(b13);
        this.f10514z = AbstractC0448i.b(bool);
        F a5 = AbstractC0448i.a(0, 8, null, 5);
        this.f10482A = a5;
        this.f10483B = a5;
        PlaybackErrorHandler c0872s = new PlaybackErrorHandler(this);
        M m2 = c0850a.f10389f;
        m2.getClass();
        m2.f1386k.a(c0872s);
        d((RepeatMode) b11.getValue());
        if (settingsRepo.getValue().getRememberSpeed()) {
            n(settingsRepo.getValue().getSpeed());
        }
        boolean pauseOnUnplug = settingsRepo.getValue().getPauseOnUnplug();
        m2.y1();
        m2.f1399x.p(pauseOnUnplug);
        c();
        B1 b14 = new B1(context, new ComponentName(context, (Class<?>) PlaybackService.class));
        Bundle bundle = Bundle.EMPTY;
        d.F f5 = new d.F(27);
        Looper q5 = x1.y.q();
        C1859A c1859a = new C1859A(q5);
        x1.y.I(new Handler(q5), new RunnableC1917v(c1859a, new C1925z(context, b14, bundle, f5, q5, c1859a, b14.f17769a.c() ? new C0853D(new C0010k(context)) : null), 0));
        AbstractC0419y.s(cVar, null, null, new w(this, null), 3);
    }

    public static final void a(x xVar) {
        Song a5;
        G L02 = xVar.f10490b.f10389f.L0();
        if (L02 == null || (a5 = AbstractC0851B.a(L02)) == null || C3.l.a(a5.getKey(), xVar.f10488G)) {
            return;
        }
        xVar.f10488G = a5.getKey();
        xVar.f10491c.addRecent(a5);
    }

    public static final void b(x xVar) {
        PlaybackQueue c0850a = xVar.f10490b;
        if (c0850a.f10389f.P0() == 0) {
            return;
        }
        List<Song> list = (List) xVar.f10498j.getValue();
        M m2 = c0850a.f10389f;
        xVar.f10491c.saveQueue(list, m2.Y(), m2.I0());
    }

    public final void c() {
        AppSettings value = this.f10492d.getValue();
        C0861h c0861h = this.f10490b.f10387d;
        boolean eqEnabled = value.getEqEnabled();
        List<Float> eqGains = value.getEqGains();
        float eqPreamp = value.getEqPreamp();
        c0861h.getClass();
        C3.l.f(eqGains, "gains");
        float[] fArr = new float[10];
        int i5 = 0;
        while (i5 < 10) {
            fArr[i5] = ((i5 < 0 || i5 >= eqGains.size()) ? Float.valueOf(0.0f) : eqGains.get(i5)).floatValue();
            i5++;
        }
        c0861h.f10427j = fArr;
        c0861h.f10428k = eqPreamp;
        c0861h.f10426i = eqEnabled;
        c0861h.f10429l = true;
    }

    public final void d(RepeatMode repeatMode) {
        this.f10508t.l(repeatMode);
        int i5 = AbstractC0869p.f10457a[repeatMode.ordinal()];
        PlaybackQueue c0850a = this.f10490b;
        if (i5 == 1) {
            c0850a.f10389f.g(2);
            c0850a.f10389f.F(false);
        } else if (i5 == 2) {
            c0850a.f10389f.g(1);
            c0850a.f10389f.F(false);
        } else {
            if (i5 != 3) {
                throw new RuntimeException();
            }
            c0850a.f10389f.g(2);
            c0850a.f10389f.F(true);
        }
    }

    public final void e() {
        m0 m0Var = this.f10484C;
        if (m0Var != null) {
            m0Var.c(null);
        }
        this.f10484C = null;
        this.f10512x.l(null);
        Boolean bool = Boolean.FALSE;
        T t4 = this.f10514z;
        t4.getClass();
        t4.m(null, bool);
        M m2 = this.f10490b.f10389f;
        m2.y1();
        if (m2.I) {
            m2.I = false;
            x1.v vVar = m2.f1385j.f1462u;
            vVar.getClass();
            x1.u b5 = x1.v.b();
            b5.f16713a = vVar.f16715a.obtainMessage(23, 0, 0);
            b5.b();
        }
    }

    public final void f() {
        RepeatMode repeatMode = (RepeatMode) ((C1592b) RepeatMode.getEntries()).get((((RepeatMode) this.f10508t.getValue()).ordinal() + 1) % ((AbstractC1293a) RepeatMode.getEntries()).a());
        d(repeatMode);
        this.f10492d.update(new N2.b(9, repeatMode));
        this.f10482A.f(repeatMode.getLabel());
    }

    public final void g() {
        m0 m0Var = this.f10485D;
        if (m0Var != null) {
            m0Var.c(null);
        }
        if (!this.f10492d.getValue().getFadeInOut()) {
            this.f10490b.f10389f.h();
        } else {
            this.f10485D = AbstractC0419y.s(this.f10495g, null, null, new C0870q(this, null), 3);
        }
    }

    public final void h() {
        m0 m0Var = this.f10485D;
        if (m0Var != null) {
            m0Var.c(null);
        }
        boolean fadeInOut = this.f10492d.getValue().getFadeInOut();
        PlaybackQueue c0850a = this.f10490b;
        if (!fadeInOut) {
            c0850a.f10389f.E0(1.0f);
            c0850a.f10389f.f();
        } else {
            c0850a.f10389f.E0(0.0f);
            c0850a.f10389f.f();
            this.f10485D = AbstractC0419y.s(this.f10495g, null, null, new C0871r(this, null), 3);
        }
    }

    public final void i() {
        PlaybackQueue c0850a = this.f10490b;
        boolean M4 = c0850a.f10389f.M();
        M m2 = c0850a.f10389f;
        if (M4) {
            m2.G();
        } else if (m2.P0() > 0) {
            m2.U0(0, 0L, false);
        }
        if (m2.O()) {
            return;
        }
        h();
    }

    public final void j(int i5, List list) {
        C3.l.f(list, "songs");
        if (list.isEmpty()) {
            return;
        }
        int q5 = m4.d.q(i5, 0, AbstractC1307o.V(list));
        Song song = (Song) list.get(q5);
        U3.e eVar = N3.G.f6020a;
        AbstractC0419y.s(this.f10495g, U3.d.f7299p, null, new t(song, this, false, null), 2);
        Quality m2 = m();
        ArrayList arrayList = new ArrayList(AbstractC1308p.c0(list, 10));
        Iterator it = list.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            PlaybackQueue c0850a = this.f10490b;
            if (!hasNext) {
                c0850a.f10389f.m(arrayList, q5, 0L);
                c0850a.f10389f.b();
                h();
                return;
            }
            arrayList.add(c0850a.a((Song) it.next(), m2));
        }
    }

    public final void k(Song song) {
        U3.e eVar = N3.G.f6020a;
        AbstractC0419y.s(this.f10495g, U3.d.f7299p, null, new t(song, this, false, null), 2);
        Iterator it = ((List) this.f10498j.getValue()).iterator();
        int i5 = 0;
        while (true) {
            if (!it.hasNext()) {
                i5 = -1;
                break;
            } else if (C3.l.a(((Song) it.next()).getKey(), song.getKey())) {
                break;
            } else {
                i5++;
            }
        }
        PlaybackQueue c0850a = this.f10490b;
        if (i5 >= 0) {
            c0850a.f10389f.U0(i5, 0L, false);
        } else {
            int P02 = c0850a.f10389f.P0();
            M m2 = c0850a.f10389f;
            int Y4 = P02 == 0 ? 0 : m2.Y() + 1;
            G a5 = c0850a.a(song, m());
            m2.getClass();
            m2.y(Y4, AbstractC0582K.p(a5));
            m2.U0(Y4, 0L, false);
        }
        if (c0850a.f10389f.e() == 1) {
            c0850a.f10389f.b();
        }
        h();
    }

    public final void l() {
        PlaybackQueue c0850a = this.f10490b;
        long I02 = c0850a.f10389f.I0();
        M m2 = c0850a.f10389f;
        if (I02 > 5000 || !m2.f0()) {
            m2.V0(0L, 5);
        } else {
            m2.T();
        }
    }

    public final Quality m() {
        NetworkCapabilities networkCapabilities;
        AppSettings value = this.f10492d.getValue();
        if (value.getLowDataMode()) {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f10489a.getSystemService(ConnectivityManager.class);
            boolean z4 = false;
            if (connectivityManager != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) != null) {
                z4 = !networkCapabilities.hasCapability(11);
            }
            if (z4) {
                return Quality.STANDARD;
            }
        }
        return value.getPlayQuality();
    }

    public final void n(float f5) {
        Float valueOf = Float.valueOf(f5);
        T t4 = this.f10510v;
        t4.getClass();
        t4.m(null, valueOf);
        this.f10490b.f10389f.d(new Q(f5));
        SettingsRepo settingsRepo = this.f10492d;
        if (settingsRepo.getValue().getRememberSpeed()) {
            settingsRepo.update(new PlaybackController(f5, 0));
        }
    }

    public final void o(int i5, boolean z4) {
        m0 m0Var = this.f10484C;
        if (m0Var != null) {
            m0Var.c(null);
        }
        Boolean bool = Boolean.FALSE;
        T t4 = this.f10514z;
        t4.getClass();
        t4.m(null, bool);
        this.f10484C = AbstractC0419y.s(this.f10495g, null, null, new u((i5 * 60000) + System.currentTimeMillis(), this, z4, null), 3);
        this.f10482A.f(AbstractC0703a.e(i5, z4 ? " 分钟后，播完当前歌曲停止" : " 分钟后停止播放"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003f, code lost:
    
        r3 = r5.copy((r24 & 1) != 0 ? r5.source : null, (r24 & 2) != 0 ? r5.id : null, (r24 & 4) != 0 ? r5.title : null, (r24 & 8) != 0 ? r5.artist : null, (r24 & 16) != 0 ? r5.album : null, (r24 & 32) != 0 ? r5.durationMs : 0, (r24 & 64) != 0 ? r5.coverUrl : r13, (r24 & 128) != 0 ? r5.extra : null, (r24 & 256) != 0 ? r5.origin : null, (r24 & 512) != 0 ? r2.vip : false);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p() {
        /*
            r19 = this;
            r0 = r19
            j3.A r1 = r0.f10490b
            D1.M r2 = r1.f10389f
            int r2 = r2.Y()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            Q3.T r3 = r0.f10500l
            r3.getClass()
            r4 = 0
            r3.m(r4, r2)
            D1.M r1 = r1.f10389f
            u1.G r2 = r1.L0()
            if (r2 == 0) goto L24
            com.liuli.music.data.Song r2 = j3.AbstractC0851B.a(r2)
            goto L25
        L24:
            r2 = r4
        L25:
            if (r2 == 0) goto L57
            java.lang.String r3 = r2.getCoverUrl()
            if (r3 == 0) goto L33
            boolean r3 = K3.o.u0(r3)
            if (r3 == 0) goto L57
        L33:
            com.liuli.music.data.source.SourceManager r3 = r0.f10494f
            java.lang.String r5 = r2.getKey()
            java.lang.String r13 = r3.cachedCover(r5)
            if (r13 == 0) goto L57
            r15 = 0
            r16 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r14 = 0
            r17 = 959(0x3bf, float:1.344E-42)
            r18 = 0
            r5 = r2
            com.liuli.music.data.Song r3 = com.liuli.music.data.Song.copy$default(r5, r6, r7, r8, r9, r10, r11, r13, r14, r15, r16, r17, r18)
            if (r3 != 0) goto L56
            goto L57
        L56:
            r2 = r3
        L57:
            Q3.T r3 = r0.f10496h
            r3.l(r2)
            long r1 = r1.o0()
            long r1 = m4.d.l(r1)
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            Q3.T r2 = r0.f10506r
            r2.getClass()
            r2.m(r4, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: j3.x.p():void");
    }

    public final void q() {
        PlaybackQueue c0850a = this.f10490b;
        ArrayList arrayList = new ArrayList(c0850a.f10389f.P0());
        M m2 = c0850a.f10389f;
        int P02 = m2.P0();
        for (int i5 = 0; i5 < P02; i5++) {
            m2.getClass();
            G g5 = m2.p0().n(i5, (f0) m2.f7654a, 0L).f15208c;
            C3.l.e(g5, "getMediaItemAt(...)");
            Song a5 = AbstractC0851B.a(g5);
            if (a5 != null) {
                arrayList.add(a5);
            }
        }
        T t4 = this.f10498j;
        t4.getClass();
        t4.m(null, arrayList);
        p();
    }

    public final void r() {
        PlaybackQueue c0850a = this.f10490b;
        if (c0850a.f10389f.O()) {
            g();
            return;
        }
        M m2 = c0850a.f10389f;
        if (m2.e() == 1) {
            m2.b();
        }
        if (m2.e() == 4) {
            m2.V0(0L, 5);
        }
        h();
    }
}

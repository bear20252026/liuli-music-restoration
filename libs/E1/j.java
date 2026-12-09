package E1;

import D1.E;
import E.v;
import K1.A;
import android.content.Context;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.util.Pair;
import java.util.HashMap;
import u1.B;
import u1.C1530q;
import u1.P;
import u1.d0;
import u1.f0;
import u1.g0;
import x1.y;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: A, reason: collision with root package name */
    public boolean f1946A;

    /* renamed from: a, reason: collision with root package name */
    public final Context f1947a;

    /* renamed from: b, reason: collision with root package name */
    public final h f1948b;

    /* renamed from: c, reason: collision with root package name */
    public final PlaybackSession f1949c;

    /* renamed from: i, reason: collision with root package name */
    public String f1955i;

    /* renamed from: j, reason: collision with root package name */
    public PlaybackMetrics.Builder f1956j;

    /* renamed from: k, reason: collision with root package name */
    public int f1957k;

    /* renamed from: n, reason: collision with root package name */
    public P f1960n;

    /* renamed from: o, reason: collision with root package name */
    public v f1961o;

    /* renamed from: p, reason: collision with root package name */
    public v f1962p;

    /* renamed from: q, reason: collision with root package name */
    public v f1963q;

    /* renamed from: r, reason: collision with root package name */
    public C1530q f1964r;

    /* renamed from: s, reason: collision with root package name */
    public C1530q f1965s;

    /* renamed from: t, reason: collision with root package name */
    public C1530q f1966t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f1967u;

    /* renamed from: v, reason: collision with root package name */
    public int f1968v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f1969w;

    /* renamed from: x, reason: collision with root package name */
    public int f1970x;

    /* renamed from: y, reason: collision with root package name */
    public int f1971y;

    /* renamed from: z, reason: collision with root package name */
    public int f1972z;

    /* renamed from: e, reason: collision with root package name */
    public final f0 f1951e = new f0();

    /* renamed from: f, reason: collision with root package name */
    public final d0 f1952f = new d0();

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f1954h = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f1953g = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final long f1950d = SystemClock.elapsedRealtime();

    /* renamed from: l, reason: collision with root package name */
    public int f1958l = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f1959m = 0;

    public j(Context context, PlaybackSession playbackSession) {
        this.f1947a = context.getApplicationContext();
        this.f1949c = playbackSession;
        h hVar = new h();
        this.f1948b = hVar;
        hVar.f1942d = this;
    }

    public final boolean a(v vVar) {
        String str;
        if (vVar != null) {
            String str2 = (String) vVar.f1835p;
            h hVar = this.f1948b;
            synchronized (hVar) {
                str = hVar.f1944f;
            }
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public final void b() {
        PlaybackMetrics build;
        PlaybackMetrics.Builder builder = this.f1956j;
        if (builder != null && this.f1946A) {
            builder.setAudioUnderrunCount(this.f1972z);
            this.f1956j.setVideoFramesDropped(this.f1970x);
            this.f1956j.setVideoFramesPlayed(this.f1971y);
            Long l5 = (Long) this.f1953g.get(this.f1955i);
            this.f1956j.setNetworkTransferDurationMillis(l5 == null ? 0L : l5.longValue());
            Long l6 = (Long) this.f1954h.get(this.f1955i);
            this.f1956j.setNetworkBytesRead(l6 == null ? 0L : l6.longValue());
            this.f1956j.setStreamSource((l6 == null || l6.longValue() <= 0) ? 0 : 1);
            PlaybackSession playbackSession = this.f1949c;
            build = this.f1956j.build();
            playbackSession.reportPlaybackMetrics(build);
        }
        this.f1956j = null;
        this.f1955i = null;
        this.f1972z = 0;
        this.f1970x = 0;
        this.f1971y = 0;
        this.f1964r = null;
        this.f1965s = null;
        this.f1966t = null;
        this.f1946A = false;
    }

    public final void c(g0 g0Var, A a5) {
        int b5;
        PlaybackMetrics.Builder builder = this.f1956j;
        if (a5 == null || (b5 = g0Var.b(a5.f4332a)) == -1) {
            return;
        }
        d0 d0Var = this.f1952f;
        int i5 = 0;
        g0Var.g(b5, d0Var, false);
        int i6 = d0Var.f15169c;
        f0 f0Var = this.f1951e;
        g0Var.o(i6, f0Var);
        B b6 = f0Var.f15208c.f14964b;
        if (b6 != null) {
            int A4 = y.A(b6.f14919a, b6.f14920b);
            i5 = A4 != 0 ? A4 != 1 ? A4 != 2 ? 1 : 4 : 5 : 3;
        }
        builder.setStreamType(i5);
        if (f0Var.f15218m != -9223372036854775807L && !f0Var.f15216k && !f0Var.f15214i && !f0Var.a()) {
            builder.setMediaDurationMillis(y.Q(f0Var.f15218m));
        }
        builder.setPlaybackType(f0Var.a() ? 2 : 1);
        this.f1946A = true;
    }

    public final void d(a aVar, String str) {
        A a5 = aVar.f1906d;
        if ((a5 == null || !a5.b()) && str.equals(this.f1955i)) {
            b();
        }
        this.f1953g.remove(str);
        this.f1954h.remove(str);
    }

    public final void e(int i5, long j5, C1530q c1530q, int i6) {
        TrackChangeEvent.Builder timeSinceCreatedMillis;
        TrackChangeEvent build;
        int i7;
        timeSinceCreatedMillis = E.j(i5).setTimeSinceCreatedMillis(j5 - this.f1950d);
        if (c1530q != null) {
            timeSinceCreatedMillis.setTrackState(1);
            if (i6 != 1) {
                i7 = 3;
                if (i6 != 2) {
                    i7 = i6 != 3 ? 1 : 4;
                }
            } else {
                i7 = 2;
            }
            timeSinceCreatedMillis.setTrackChangeReason(i7);
            String str = c1530q.f15477m;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = c1530q.f15478n;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = c1530q.f15474j;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i8 = c1530q.f15473i;
            if (i8 != -1) {
                timeSinceCreatedMillis.setBitrate(i8);
            }
            int i9 = c1530q.f15484t;
            if (i9 != -1) {
                timeSinceCreatedMillis.setWidth(i9);
            }
            int i10 = c1530q.f15485u;
            if (i10 != -1) {
                timeSinceCreatedMillis.setHeight(i10);
            }
            int i11 = c1530q.f15456B;
            if (i11 != -1) {
                timeSinceCreatedMillis.setChannelCount(i11);
            }
            int i12 = c1530q.f15457C;
            if (i12 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i12);
            }
            String str4 = c1530q.f15468d;
            if (str4 != null) {
                int i13 = y.f16720a;
                String[] split = str4.split("-", -1);
                Pair create = Pair.create(split[0], split.length >= 2 ? split[1] : null);
                timeSinceCreatedMillis.setLanguage((String) create.first);
                Object obj = create.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f5 = c1530q.f15486v;
            if (f5 != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f5);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.f1946A = true;
        PlaybackSession playbackSession = this.f1949c;
        build = timeSinceCreatedMillis.build();
        playbackSession.reportTrackChangeEvent(build);
    }
}

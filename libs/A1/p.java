package A1;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public final class p implements InterfaceC0007h {

    /* renamed from: n, reason: collision with root package name */
    public final Context f93n;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f94o;

    /* renamed from: p, reason: collision with root package name */
    public final InterfaceC0007h f95p;

    /* renamed from: q, reason: collision with root package name */
    public x f96q;

    /* renamed from: r, reason: collision with root package name */
    public C0001b f97r;

    /* renamed from: s, reason: collision with root package name */
    public C0004e f98s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC0007h f99t;

    /* renamed from: u, reason: collision with root package name */
    public L f100u;

    /* renamed from: v, reason: collision with root package name */
    public C0005f f101v;

    /* renamed from: w, reason: collision with root package name */
    public F f102w;

    /* renamed from: x, reason: collision with root package name */
    public InterfaceC0007h f103x;

    public p(Context context, InterfaceC0007h interfaceC0007h) {
        this.f93n = context.getApplicationContext();
        interfaceC0007h.getClass();
        this.f95p = interfaceC0007h;
        this.f94o = new ArrayList();
    }

    public static void p(InterfaceC0007h interfaceC0007h, J j5) {
        if (interfaceC0007h != null) {
            interfaceC0007h.c(j5);
        }
    }

    @Override // A1.InterfaceC0007h
    public final void c(J j5) {
        j5.getClass();
        this.f95p.c(j5);
        this.f94o.add(j5);
        p(this.f96q, j5);
        p(this.f97r, j5);
        p(this.f98s, j5);
        p(this.f99t, j5);
        p(this.f100u, j5);
        p(this.f101v, j5);
        p(this.f102w, j5);
    }

    @Override // A1.InterfaceC0007h
    public final void close() {
        InterfaceC0007h interfaceC0007h = this.f103x;
        if (interfaceC0007h != null) {
            try {
                interfaceC0007h.close();
            } finally {
                this.f103x = null;
            }
        }
    }

    @Override // A1.InterfaceC0007h
    public final Map d() {
        InterfaceC0007h interfaceC0007h = this.f103x;
        return interfaceC0007h == null ? Collections.emptyMap() : interfaceC0007h.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [A1.h, A1.f, A1.c] */
    /* JADX WARN: Type inference failed for: r0v8, types: [A1.x, A1.h, A1.c] */
    @Override // A1.InterfaceC0007h
    public final long g(o oVar) {
        x1.c.i(this.f103x == null);
        String scheme = oVar.f83a.getScheme();
        int i5 = x1.y.f16720a;
        Uri uri = oVar.f83a;
        String scheme2 = uri.getScheme();
        boolean isEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.f93n;
        if (isEmpty || "file".equals(scheme2)) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.f96q == null) {
                    ?? abstractC0002c = new AbstractC0002c(false);
                    this.f96q = abstractC0002c;
                    k(abstractC0002c);
                }
                this.f103x = this.f96q;
            } else {
                if (this.f97r == null) {
                    C0001b c0001b = new C0001b(context);
                    this.f97r = c0001b;
                    k(c0001b);
                }
                this.f103x = this.f97r;
            }
        } else if ("asset".equals(scheme)) {
            if (this.f97r == null) {
                C0001b c0001b2 = new C0001b(context);
                this.f97r = c0001b2;
                k(c0001b2);
            }
            this.f103x = this.f97r;
        } else if ("content".equals(scheme)) {
            if (this.f98s == null) {
                C0004e c0004e = new C0004e(context);
                this.f98s = c0004e;
                k(c0004e);
            }
            this.f103x = this.f98s;
        } else {
            boolean equals = "rtmp".equals(scheme);
            InterfaceC0007h interfaceC0007h = this.f95p;
            if (equals) {
                if (this.f99t == null) {
                    try {
                        InterfaceC0007h interfaceC0007h2 = (InterfaceC0007h) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                        this.f99t = interfaceC0007h2;
                        k(interfaceC0007h2);
                    } catch (ClassNotFoundException unused) {
                        x1.c.x("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e5) {
                        throw new RuntimeException("Error instantiating RTMP extension", e5);
                    }
                    if (this.f99t == null) {
                        this.f99t = interfaceC0007h;
                    }
                }
                this.f103x = this.f99t;
            } else if ("udp".equals(scheme)) {
                if (this.f100u == null) {
                    L l5 = new L();
                    this.f100u = l5;
                    k(l5);
                }
                this.f103x = this.f100u;
            } else if ("data".equals(scheme)) {
                if (this.f101v == null) {
                    ?? abstractC0002c2 = new AbstractC0002c(false);
                    this.f101v = abstractC0002c2;
                    k(abstractC0002c2);
                }
                this.f103x = this.f101v;
            } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.f102w == null) {
                    F f5 = new F(context);
                    this.f102w = f5;
                    k(f5);
                }
                this.f103x = this.f102w;
            } else {
                this.f103x = interfaceC0007h;
            }
        }
        return this.f103x.g(oVar);
    }

    @Override // A1.InterfaceC0007h
    public final Uri h() {
        InterfaceC0007h interfaceC0007h = this.f103x;
        if (interfaceC0007h == null) {
            return null;
        }
        return interfaceC0007h.h();
    }

    public final void k(InterfaceC0007h interfaceC0007h) {
        int i5 = 0;
        while (true) {
            ArrayList arrayList = this.f94o;
            if (i5 >= arrayList.size()) {
                return;
            }
            interfaceC0007h.c((J) arrayList.get(i5));
            i5++;
        }
    }

    @Override // u1.InterfaceC1523j
    public final int n(byte[] bArr, int i5, int i6) {
        InterfaceC0007h interfaceC0007h = this.f103x;
        interfaceC0007h.getClass();
        return interfaceC0007h.n(bArr, i5, i6);
    }
}

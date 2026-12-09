package G1;

import A1.H;
import A1.InterfaceC0006g;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.Spatializer;
import android.net.Uri;
import android.text.TextUtils;
import d3.AbstractC0647b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import u1.AbstractC1521h;
import u1.C1518e;
import u1.C1530q;

/* loaded from: classes.dex */
public final class A {

    /* renamed from: a, reason: collision with root package name */
    public boolean f2690a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f2691b;

    /* renamed from: c, reason: collision with root package name */
    public Object f2692c;

    /* renamed from: d, reason: collision with root package name */
    public Object f2693d;

    public A() {
        this.f2691b = new Object();
        this.f2692c = new ArrayList();
        this.f2693d = new ArrayList();
        this.f2690a = true;
    }

    public static byte[] d(InterfaceC0006g interfaceC0006g, String str, byte[] bArr, Map map) {
        Map map2;
        List list;
        H h5 = new H(interfaceC0006g.l());
        Collections.emptyMap();
        Uri parse = Uri.parse(str);
        x1.c.k(parse, "The uri must be set.");
        A1.o oVar = new A1.o(parse, 0L, 2, bArr, map, 0L, -1L, null, 1, null);
        int i5 = 0;
        while (true) {
            try {
                A1.m mVar = new A1.m(h5, oVar);
                try {
                    try {
                        return AbstractC0647b.b(mVar);
                    } catch (A1.B e5) {
                        int i6 = e5.f9q;
                        String str2 = null;
                        if ((i6 == 307 || i6 == 308) && i5 < 5 && (map2 = e5.f10r) != null && (list = (List) map2.get("Location")) != null && !list.isEmpty()) {
                            str2 = (String) list.get(0);
                        }
                        if (str2 == null) {
                            throw e5;
                        }
                        i5++;
                        A1.n a5 = oVar.a();
                        a5.f72a = Uri.parse(str2);
                        oVar = a5.a();
                    }
                } finally {
                    x1.y.g(mVar);
                }
            } catch (Exception e6) {
                h5.f25p.getClass();
                h5.f23n.d();
                throw new IOException(e6);
            }
        }
    }

    public boolean a(C1518e c1518e, C1530q c1530q) {
        boolean canBeSpatialized;
        boolean equals = "audio/eac3-joc".equals(c1530q.f15478n);
        int i5 = c1530q.f15456B;
        if (equals && i5 == 16) {
            i5 = 12;
        }
        int p4 = x1.y.p(i5);
        if (p4 == 0) {
            return false;
        }
        AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(p4);
        int i6 = c1530q.f15457C;
        if (i6 != -1) {
            channelMask.setSampleRate(i6);
        }
        canBeSpatialized = ((Spatializer) this.f2691b).canBeSpatialized((AudioAttributes) c1518e.b().f15096a, channelMask.build());
        return canBeSpatialized;
    }

    public void b(boolean z4) {
        N2.g gVar = (N2.g) this.f2693d;
        synchronized (gVar) {
            try {
                if (!(!this.f2690a)) {
                    throw new IllegalStateException("editor is closed".toString());
                }
                if (C3.l.a(((N2.c) this.f2691b).f5987g, this)) {
                    N2.g.b(gVar, this, z4);
                }
                this.f2690a = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public byte[] c(UUID uuid, t tVar) {
        String str = tVar.f2765b;
        if (this.f2690a || TextUtils.isEmpty(str)) {
            str = (String) this.f2692c;
        }
        if (TextUtils.isEmpty(str)) {
            Map emptyMap = Collections.emptyMap();
            Uri uri = Uri.EMPTY;
            x1.c.k(uri, "The uri must be set.");
            new A1.o(uri, 0L, 1, null, emptyMap, 0L, -1L, null, 0, null);
            throw new IOException(new IllegalStateException("No license URL"));
        }
        HashMap hashMap = new HashMap();
        UUID uuid2 = AbstractC1521h.f15232e;
        hashMap.put("Content-Type", uuid2.equals(uuid) ? "text/xml" : AbstractC1521h.f15230c.equals(uuid) ? "application/json" : "application/octet-stream");
        if (uuid2.equals(uuid)) {
            hashMap.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (((HashMap) this.f2693d)) {
            hashMap.putAll((HashMap) this.f2693d);
        }
        return d((InterfaceC0006g) this.f2691b, str, tVar.f2764a, hashMap);
    }

    public byte[] e(u uVar) {
        return d((InterfaceC0006g) this.f2691b, uVar.f2767b + "&signedRequest=" + x1.y.m(uVar.f2766a), null, Collections.emptyMap());
    }

    public r4.y f(int i5) {
        r4.y yVar;
        N2.g gVar = (N2.g) this.f2693d;
        synchronized (gVar) {
            if (!(!this.f2690a)) {
                throw new IllegalStateException("editor is closed".toString());
            }
            ((boolean[]) this.f2692c)[i5] = true;
            Object obj = ((N2.c) this.f2691b).f5984d.get(i5);
            N2.e eVar = gVar.f5998C;
            r4.y yVar2 = (r4.y) obj;
            if (!eVar.f(yVar2)) {
                Z2.e.a(eVar.k(yVar2));
            }
            yVar = (r4.y) obj;
        }
        return yVar;
    }

    public A(String str, boolean z4, A1.q qVar) {
        x1.c.d((z4 && TextUtils.isEmpty(str)) ? false : true);
        this.f2691b = qVar;
        this.f2692c = str;
        this.f2690a = z4;
        this.f2693d = new HashMap();
    }

    public A(N2.g gVar, N2.c cVar) {
        this.f2693d = gVar;
        this.f2691b = cVar;
        gVar.getClass();
        this.f2692c = new boolean[2];
    }

    public A(Spatializer spatializer) {
        int immersiveAudioLevel;
        this.f2691b = spatializer;
        immersiveAudioLevel = spatializer.getImmersiveAudioLevel();
        this.f2690a = immersiveAudioLevel != 0;
    }
}

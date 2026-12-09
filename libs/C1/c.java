package C1;

import E.v;
import android.media.MediaCodec;
import x1.y;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public byte[] f1130a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f1131b;

    /* renamed from: c, reason: collision with root package name */
    public int f1132c;

    /* renamed from: d, reason: collision with root package name */
    public int[] f1133d;

    /* renamed from: e, reason: collision with root package name */
    public int[] f1134e;

    /* renamed from: f, reason: collision with root package name */
    public int f1135f;

    /* renamed from: g, reason: collision with root package name */
    public int f1136g;

    /* renamed from: h, reason: collision with root package name */
    public int f1137h;

    /* renamed from: i, reason: collision with root package name */
    public final MediaCodec.CryptoInfo f1138i;

    /* renamed from: j, reason: collision with root package name */
    public final v f1139j;

    public c() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f1138i = cryptoInfo;
        this.f1139j = y.f16720a >= 24 ? new v(cryptoInfo) : null;
    }
}

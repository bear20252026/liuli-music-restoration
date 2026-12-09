package V2;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import f1.AbstractC0703a;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final Context f7468a;

    /* renamed from: b, reason: collision with root package name */
    public final Bitmap.Config f7469b;

    /* renamed from: c, reason: collision with root package name */
    public final ColorSpace f7470c;

    /* renamed from: d, reason: collision with root package name */
    public final W2.g f7471d;

    /* renamed from: e, reason: collision with root package name */
    public final W2.f f7472e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f7473f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f7474g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f7475h;

    /* renamed from: i, reason: collision with root package name */
    public final String f7476i;

    /* renamed from: j, reason: collision with root package name */
    public final e4.q f7477j;

    /* renamed from: k, reason: collision with root package name */
    public final q f7478k;

    /* renamed from: l, reason: collision with root package name */
    public final o f7479l;

    /* renamed from: m, reason: collision with root package name */
    public final b f7480m;

    /* renamed from: n, reason: collision with root package name */
    public final b f7481n;

    /* renamed from: o, reason: collision with root package name */
    public final b f7482o;

    public m(Context context, Bitmap.Config config, ColorSpace colorSpace, W2.g gVar, W2.f fVar, boolean z4, boolean z5, boolean z6, String str, e4.q qVar, q qVar2, o oVar, b bVar, b bVar2, b bVar3) {
        this.f7468a = context;
        this.f7469b = config;
        this.f7470c = colorSpace;
        this.f7471d = gVar;
        this.f7472e = fVar;
        this.f7473f = z4;
        this.f7474g = z5;
        this.f7475h = z6;
        this.f7476i = str;
        this.f7477j = qVar;
        this.f7478k = qVar2;
        this.f7479l = oVar;
        this.f7480m = bVar;
        this.f7481n = bVar2;
        this.f7482o = bVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (C3.l.a(this.f7468a, mVar.f7468a) && this.f7469b == mVar.f7469b && C3.l.a(this.f7470c, mVar.f7470c) && C3.l.a(this.f7471d, mVar.f7471d) && this.f7472e == mVar.f7472e && this.f7473f == mVar.f7473f && this.f7474g == mVar.f7474g && this.f7475h == mVar.f7475h && C3.l.a(this.f7476i, mVar.f7476i) && C3.l.a(this.f7477j, mVar.f7477j) && C3.l.a(this.f7478k, mVar.f7478k) && C3.l.a(this.f7479l, mVar.f7479l) && this.f7480m == mVar.f7480m && this.f7481n == mVar.f7481n && this.f7482o == mVar.f7482o) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f7469b.hashCode() + (this.f7468a.hashCode() * 31)) * 31;
        ColorSpace colorSpace = this.f7470c;
        int d5 = AbstractC0703a.d(AbstractC0703a.d(AbstractC0703a.d((this.f7472e.hashCode() + ((this.f7471d.hashCode() + ((hashCode + (colorSpace != null ? colorSpace.hashCode() : 0)) * 31)) * 31)) * 31, 31, this.f7473f), 31, this.f7474g), 31, this.f7475h);
        String str = this.f7476i;
        return this.f7482o.hashCode() + ((this.f7481n.hashCode() + ((this.f7480m.hashCode() + ((this.f7479l.f7485n.hashCode() + ((this.f7478k.f7494a.hashCode() + ((((d5 + (str != null ? str.hashCode() : 0)) * 31) + Arrays.hashCode(this.f7477j.f9425n)) * 31)) * 31)) * 31)) * 31)) * 31);
    }
}

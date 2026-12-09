package D;

import C3.m;
import H0.C0200a;
import H0.q;
import android.graphics.Matrix;
import android.graphics.Path;
import f0.C0699c;
import g0.C0732i;
import g0.J;
import o3.z;
import w0.AbstractC1623Q;
import w0.AbstractC1624S;

/* loaded from: classes.dex */
public final class c extends m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f1311o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f1312p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f1313q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f1314r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(int i5, int i6, AbstractC1624S abstractC1624S) {
        super(1);
        this.f1311o = 1;
        this.f1312p = i5;
        this.f1313q = abstractC1624S;
        this.f1314r = i6;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f1311o) {
            case 0:
                AbstractC1623Q.d((AbstractC1623Q) obj, (AbstractC1624S) this.f1313q, -this.f1312p, -this.f1314r);
                return z.f13166a;
            case 1:
                AbstractC1623Q.d((AbstractC1623Q) obj, (AbstractC1624S) this.f1313q, E3.a.g0((this.f1312p - r0.f16034n) / 2.0f), E3.a.g0((this.f1314r - r0.f16035o) / 2.0f));
                return z.f13166a;
            case 2:
                AbstractC1623Q.g((AbstractC1623Q) obj, (AbstractC1624S) this.f1313q, this.f1312p, this.f1314r);
                return z.f13166a;
            case 3:
                AbstractC1623Q.d((AbstractC1623Q) obj, (AbstractC1624S) this.f1313q, this.f1312p, this.f1314r);
                return z.f13166a;
            default:
                q qVar = (q) obj;
                C0200a c0200a = qVar.f2911a;
                int b5 = qVar.b(this.f1312p);
                int b6 = qVar.b(this.f1314r);
                CharSequence charSequence = c0200a.f2859e;
                if (b5 < 0 || b5 > b6 || b6 > charSequence.length()) {
                    throw new IllegalArgumentException(("start(" + b5 + ") or end(" + b6 + ") is out of range [0.." + charSequence.length() + "], or start > end!").toString());
                }
                Path path = new Path();
                I0.z zVar = c0200a.f2858d;
                zVar.f3087f.getSelectionPath(b5, b6, path);
                int i5 = zVar.f3089h;
                if (i5 != 0 && !path.isEmpty()) {
                    path.offset(0.0f, i5);
                }
                long r5 = e3.d.r(0.0f, qVar.f2916f);
                Matrix matrix = new Matrix();
                matrix.setTranslate(C0699c.d(r5), C0699c.e(r5));
                path.transform(matrix);
                C0732i c0732i = (C0732i) ((J) this.f1313q);
                c0732i.getClass();
                c0732i.f9667a.addPath(path, C0699c.d(0L), C0699c.e(0L));
                return z.f13166a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(Object obj, int i5, int i6, int i7) {
        super(1);
        this.f1311o = i7;
        this.f1313q = obj;
        this.f1312p = i5;
        this.f1314r = i6;
    }
}

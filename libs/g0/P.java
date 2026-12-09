package g0;

import android.graphics.Paint;
import android.graphics.Shader;
import f0.C0702f;

/* loaded from: classes.dex */
public abstract class P extends AbstractC0739p {

    /* renamed from: a, reason: collision with root package name */
    public Shader f9625a;

    /* renamed from: b, reason: collision with root package name */
    public long f9626b = 9205357640488583168L;

    @Override // g0.AbstractC0739p
    public final void a(float f5, long j5, x1.q qVar) {
        Shader shader = this.f9625a;
        if (shader == null || !C0702f.a(this.f9626b, j5)) {
            if (C0702f.e(j5)) {
                shader = null;
                this.f9625a = null;
                this.f9626b = 9205357640488583168L;
            } else {
                shader = b(j5);
                this.f9625a = shader;
                this.f9626b = j5;
            }
        }
        long c5 = L.c(((Paint) qVar.f16700o).getColor());
        long j6 = C0743u.f9682b;
        if (!C0743u.d(c5, j6)) {
            qVar.j(j6);
        }
        if (!C3.l.a((Shader) qVar.f16701p, shader)) {
            qVar.o(shader);
        }
        if (((Paint) qVar.f16700o).getAlpha() / 255.0f == f5) {
            return;
        }
        qVar.h(f5);
    }

    public abstract Shader b(long j5);
}

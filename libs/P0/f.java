package P0;

import N.F;
import android.graphics.Paint;
import android.text.TextPaint;
import f0.C0699c;
import f0.C0702f;
import g0.AbstractC0739p;
import g0.L;
import g0.Q;
import i0.AbstractC0812e;
import i0.C0814g;
import i0.C0815h;
import x1.q;

/* loaded from: classes.dex */
public final class f extends TextPaint {

    /* renamed from: a, reason: collision with root package name */
    public q f6397a;

    /* renamed from: b, reason: collision with root package name */
    public S0.j f6398b;

    /* renamed from: c, reason: collision with root package name */
    public int f6399c;

    /* renamed from: d, reason: collision with root package name */
    public Q f6400d;

    /* renamed from: e, reason: collision with root package name */
    public AbstractC0739p f6401e;

    /* renamed from: f, reason: collision with root package name */
    public F f6402f;

    /* renamed from: g, reason: collision with root package name */
    public C0702f f6403g;

    /* renamed from: h, reason: collision with root package name */
    public AbstractC0812e f6404h;

    public final q a() {
        q qVar = this.f6397a;
        if (qVar != null) {
            return qVar;
        }
        q qVar2 = new q(this);
        this.f6397a = qVar2;
        return qVar2;
    }

    public final void b(int i5) {
        if (L.p(i5, this.f6399c)) {
            return;
        }
        a().i(i5);
        this.f6399c = i5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if ((r1 == null ? false : f0.C0702f.a(r1.f9529a, r7)) == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(g0.AbstractC0739p r6, long r7, float r9) {
        /*
            r5 = this;
            r0 = 0
            if (r6 != 0) goto Ld
            r5.f6402f = r0
            r5.f6401e = r0
            r5.f6403g = r0
            r5.setShader(r0)
            goto L6e
        Ld:
            boolean r1 = r6 instanceof g0.U
            if (r1 == 0) goto L1d
            g0.U r6 = (g0.U) r6
            long r6 = r6.f9647a
            long r6 = m4.l.G(r9, r6)
            r5.d(r6)
            goto L6e
        L1d:
            boolean r1 = r6 instanceof g0.P
            if (r1 == 0) goto L6e
            g0.p r1 = r5.f6401e
            boolean r1 = C3.l.a(r1, r6)
            r2 = 0
            if (r1 == 0) goto L38
            f0.f r1 = r5.f6403g
            if (r1 != 0) goto L30
            r1 = r2
            goto L36
        L30:
            long r3 = r1.f9529a
            boolean r1 = f0.C0702f.a(r3, r7)
        L36:
            if (r1 != 0) goto L59
        L38:
            r3 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r1 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r1 == 0) goto L42
            r2 = 1
        L42:
            if (r2 == 0) goto L59
            r5.f6401e = r6
            f0.f r1 = new f0.f
            r1.<init>(r7)
            r5.f6403g = r1
            P0.e r1 = new P0.e
            r2 = 0
            r1.<init>(r2, r7, r6)
            N.F r6 = N.C0346d.F(r1)
            r5.f6402f = r6
        L59:
            x1.q r6 = r5.a()
            N.F r7 = r5.f6402f
            if (r7 == 0) goto L68
            java.lang.Object r7 = r7.getValue()
            r0 = r7
            android.graphics.Shader r0 = (android.graphics.Shader) r0
        L68:
            r6.o(r0)
            P0.k.c(r5, r9)
        L6e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: P0.f.c(g0.p, long, float):void");
    }

    public final void d(long j5) {
        if (j5 != 16) {
            setColor(L.G(j5));
            this.f6402f = null;
            this.f6401e = null;
            this.f6403g = null;
            setShader(null);
        }
    }

    public final void e(AbstractC0812e abstractC0812e) {
        if (abstractC0812e == null || C3.l.a(this.f6404h, abstractC0812e)) {
            return;
        }
        this.f6404h = abstractC0812e;
        if (abstractC0812e.equals(C0814g.f9978a)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (abstractC0812e instanceof C0815h) {
            a().s(1);
            C0815h c0815h = (C0815h) abstractC0812e;
            a().r(c0815h.f9979a);
            ((Paint) a().f16700o).setStrokeMiter(c0815h.f9980b);
            a().q(c0815h.f9982d);
            a().p(c0815h.f9981c);
            ((Paint) a().f16700o).setPathEffect(null);
        }
    }

    public final void f(Q q5) {
        if (q5 == null || C3.l.a(this.f6400d, q5)) {
            return;
        }
        this.f6400d = q5;
        if (q5.equals(Q.f9627d)) {
            clearShadowLayer();
            return;
        }
        Q q6 = this.f6400d;
        float f5 = q6.f9630c;
        if (f5 == 0.0f) {
            f5 = Float.MIN_VALUE;
        }
        setShadowLayer(f5, C0699c.d(q6.f9629b), C0699c.e(this.f6400d.f9629b), L.G(this.f6400d.f9628a));
    }

    public final void g(S0.j jVar) {
        if (jVar == null || C3.l.a(this.f6398b, jVar)) {
            return;
        }
        this.f6398b = jVar;
        int i5 = jVar.f7078a;
        setUnderlineText((i5 | 1) == i5);
        S0.j jVar2 = this.f6398b;
        jVar2.getClass();
        int i6 = jVar2.f7078a;
        setStrikeThruText((i6 | 2) == i6);
    }
}

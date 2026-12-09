package androidx.compose.foundation.text.modifiers;

import B3.c;
import C3.l;
import H0.C0205f;
import H0.J;
import M0.d;
import Z.n;
import f1.AbstractC0703a;
import g0.InterfaceC0744v;
import java.util.List;
import p.AbstractC1254i;
import y0.Q;

/* loaded from: classes.dex */
public final class TextAnnotatedStringElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final C0205f f8395b;

    /* renamed from: c, reason: collision with root package name */
    public final J f8396c;

    /* renamed from: d, reason: collision with root package name */
    public final d f8397d;

    /* renamed from: e, reason: collision with root package name */
    public final c f8398e;

    /* renamed from: f, reason: collision with root package name */
    public final int f8399f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f8400g;

    /* renamed from: h, reason: collision with root package name */
    public final int f8401h;

    /* renamed from: i, reason: collision with root package name */
    public final int f8402i;

    /* renamed from: l, reason: collision with root package name */
    public final InterfaceC0744v f8405l;

    /* renamed from: j, reason: collision with root package name */
    public final List f8403j = null;

    /* renamed from: k, reason: collision with root package name */
    public final c f8404k = null;

    /* renamed from: m, reason: collision with root package name */
    public final c f8406m = null;

    public TextAnnotatedStringElement(C0205f c0205f, J j5, d dVar, c cVar, int i5, boolean z4, int i6, int i7, InterfaceC0744v interfaceC0744v) {
        this.f8395b = c0205f;
        this.f8396c = j5;
        this.f8397d = dVar;
        this.f8398e = cVar;
        this.f8399f = i5;
        this.f8400g = z4;
        this.f8401h = i6;
        this.f8402i = i7;
        this.f8405l = interfaceC0744v;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextAnnotatedStringElement)) {
            return false;
        }
        TextAnnotatedStringElement textAnnotatedStringElement = (TextAnnotatedStringElement) obj;
        return l.a(this.f8405l, textAnnotatedStringElement.f8405l) && l.a(this.f8395b, textAnnotatedStringElement.f8395b) && l.a(this.f8396c, textAnnotatedStringElement.f8396c) && l.a(this.f8403j, textAnnotatedStringElement.f8403j) && l.a(this.f8397d, textAnnotatedStringElement.f8397d) && this.f8398e == textAnnotatedStringElement.f8398e && this.f8406m == textAnnotatedStringElement.f8406m && q0.c.q(this.f8399f, textAnnotatedStringElement.f8399f) && this.f8400g == textAnnotatedStringElement.f8400g && this.f8401h == textAnnotatedStringElement.f8401h && this.f8402i == textAnnotatedStringElement.f8402i && this.f8404k == textAnnotatedStringElement.f8404k && l.a(null, null);
    }

    public final int hashCode() {
        int hashCode = (this.f8397d.hashCode() + ((this.f8396c.hashCode() + (this.f8395b.hashCode() * 31)) * 31)) * 31;
        c cVar = this.f8398e;
        int d5 = (((AbstractC0703a.d(AbstractC1254i.a(this.f8399f, (hashCode + (cVar != null ? cVar.hashCode() : 0)) * 31, 31), 31, this.f8400g) + this.f8401h) * 31) + this.f8402i) * 31;
        List list = this.f8403j;
        int hashCode2 = (d5 + (list != null ? list.hashCode() : 0)) * 31;
        c cVar2 = this.f8404k;
        int hashCode3 = (hashCode2 + (cVar2 != null ? cVar2.hashCode() : 0)) * 961;
        InterfaceC0744v interfaceC0744v = this.f8405l;
        int hashCode4 = (hashCode3 + (interfaceC0744v != null ? interfaceC0744v.hashCode() : 0)) * 31;
        c cVar3 = this.f8406m;
        return hashCode4 + (cVar3 != null ? cVar3.hashCode() : 0);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [F.h, Z.n] */
    @Override // y0.Q
    public final n j() {
        c cVar = this.f8404k;
        c cVar2 = this.f8406m;
        C0205f c0205f = this.f8395b;
        J j5 = this.f8396c;
        d dVar = this.f8397d;
        c cVar3 = this.f8398e;
        int i5 = this.f8399f;
        boolean z4 = this.f8400g;
        int i6 = this.f8401h;
        int i7 = this.f8402i;
        List list = this.f8403j;
        InterfaceC0744v interfaceC0744v = this.f8405l;
        ?? nVar = new n();
        nVar.f2081A = c0205f;
        nVar.f2082B = j5;
        nVar.f2083C = dVar;
        nVar.f2084D = cVar3;
        nVar.f2085E = i5;
        nVar.f2086F = z4;
        nVar.f2087G = i6;
        nVar.H = i7;
        nVar.I = list;
        nVar.f2088J = cVar;
        nVar.f2089K = interfaceC0744v;
        nVar.f2090L = cVar2;
        return nVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if (r1.f2850a.b(r0.f2850a) != false) goto L10;
     */
    @Override // y0.Q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k(Z.n r10) {
        /*
            r9 = this;
            F.h r10 = (F.h) r10
            g0.v r0 = r10.f2089K
            g0.v r1 = r9.f8405l
            boolean r0 = C3.l.a(r1, r0)
            r2 = 1
            r0 = r0 ^ r2
            r10.f2089K = r1
            if (r0 != 0) goto L25
            H0.J r0 = r10.f2082B
            H0.J r1 = r9.f8396c
            if (r1 == r0) goto L21
            H0.C r1 = r1.f2850a
            H0.C r0 = r0.f2850a
            boolean r0 = r1.b(r0)
            if (r0 == 0) goto L25
            goto L24
        L21:
            r1.getClass()
        L24:
            r2 = 0
        L25:
            r7 = r2
            H0.f r0 = r9.f8395b
            boolean r8 = r10.U0(r0)
            M0.d r5 = r9.f8397d
            int r6 = r9.f8399f
            H0.J r1 = r9.f8396c
            int r2 = r9.f8402i
            int r3 = r9.f8401h
            boolean r4 = r9.f8400g
            r0 = r10
            boolean r0 = r0.T0(r1, r2, r3, r4, r5, r6)
            B3.c r1 = r9.f8398e
            B3.c r2 = r9.f8406m
            boolean r1 = r10.S0(r1, r2)
            r10.P0(r7, r8, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement.k(Z.n):void");
    }
}

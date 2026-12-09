package androidx.compose.foundation.text.modifiers;

import C3.l;
import H0.J;
import M0.d;
import Z.n;
import f1.AbstractC0703a;
import g0.InterfaceC0744v;
import p.AbstractC1254i;
import q0.c;
import y0.Q;

/* loaded from: classes.dex */
public final class TextStringSimpleElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final String f8407b;

    /* renamed from: c, reason: collision with root package name */
    public final J f8408c;

    /* renamed from: d, reason: collision with root package name */
    public final d f8409d;

    /* renamed from: e, reason: collision with root package name */
    public final int f8410e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f8411f;

    /* renamed from: g, reason: collision with root package name */
    public final int f8412g;

    /* renamed from: h, reason: collision with root package name */
    public final int f8413h;

    /* renamed from: i, reason: collision with root package name */
    public final InterfaceC0744v f8414i;

    public TextStringSimpleElement(String str, J j5, d dVar, int i5, boolean z4, int i6, int i7, InterfaceC0744v interfaceC0744v) {
        this.f8407b = str;
        this.f8408c = j5;
        this.f8409d = dVar;
        this.f8410e = i5;
        this.f8411f = z4;
        this.f8412g = i6;
        this.f8413h = i7;
        this.f8414i = interfaceC0744v;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextStringSimpleElement)) {
            return false;
        }
        TextStringSimpleElement textStringSimpleElement = (TextStringSimpleElement) obj;
        return l.a(this.f8414i, textStringSimpleElement.f8414i) && l.a(this.f8407b, textStringSimpleElement.f8407b) && l.a(this.f8408c, textStringSimpleElement.f8408c) && l.a(this.f8409d, textStringSimpleElement.f8409d) && c.q(this.f8410e, textStringSimpleElement.f8410e) && this.f8411f == textStringSimpleElement.f8411f && this.f8412g == textStringSimpleElement.f8412g && this.f8413h == textStringSimpleElement.f8413h;
    }

    public final int hashCode() {
        int d5 = (((AbstractC0703a.d(AbstractC1254i.a(this.f8410e, (this.f8409d.hashCode() + ((this.f8408c.hashCode() + (this.f8407b.hashCode() * 31)) * 31)) * 31, 31), 31, this.f8411f) + this.f8412g) * 31) + this.f8413h) * 31;
        InterfaceC0744v interfaceC0744v = this.f8414i;
        return d5 + (interfaceC0744v != null ? interfaceC0744v.hashCode() : 0);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [F.k, Z.n] */
    @Override // y0.Q
    public final n j() {
        ?? nVar = new n();
        nVar.f2101A = this.f8407b;
        nVar.f2102B = this.f8408c;
        nVar.f2103C = this.f8409d;
        nVar.f2104D = this.f8410e;
        nVar.f2105E = this.f8411f;
        nVar.f2106F = this.f8412g;
        nVar.f2107G = this.f8413h;
        nVar.H = this.f8414i;
        return nVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001f, code lost:
    
        if (r3.f2850a.b(r0.f2850a) != false) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0035  */
    @Override // y0.Q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k(Z.n r14) {
        /*
            Method dump skipped, instructions count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.modifiers.TextStringSimpleElement.k(Z.n):void");
    }
}

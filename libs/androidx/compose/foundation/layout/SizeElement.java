package androidx.compose.foundation.layout;

import T0.e;
import Z.n;
import f1.AbstractC0703a;
import v.T;
import y0.Q;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class SizeElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final float f8339b;

    /* renamed from: c, reason: collision with root package name */
    public final float f8340c;

    /* renamed from: d, reason: collision with root package name */
    public final float f8341d;

    /* renamed from: e, reason: collision with root package name */
    public final float f8342e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f8343f;

    public SizeElement(float f5, float f6, float f7, float f8, boolean z4) {
        this.f8339b = f5;
        this.f8340c = f6;
        this.f8341d = f7;
        this.f8342e = f8;
        this.f8343f = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SizeElement)) {
            return false;
        }
        SizeElement sizeElement = (SizeElement) obj;
        return e.a(this.f8339b, sizeElement.f8339b) && e.a(this.f8340c, sizeElement.f8340c) && e.a(this.f8341d, sizeElement.f8341d) && e.a(this.f8342e, sizeElement.f8342e) && this.f8343f == sizeElement.f8343f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f8343f) + AbstractC0703a.a(this.f8342e, AbstractC0703a.a(this.f8341d, AbstractC0703a.a(this.f8340c, Float.hashCode(this.f8339b) * 31, 31), 31), 31);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Z.n, v.T] */
    @Override // y0.Q
    public final n j() {
        ?? nVar = new n();
        nVar.f15611A = this.f8339b;
        nVar.f15612B = this.f8340c;
        nVar.f15613C = this.f8341d;
        nVar.f15614D = this.f8342e;
        nVar.f15615E = this.f8343f;
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        T t4 = (T) nVar;
        t4.f15611A = this.f8339b;
        t4.f15612B = this.f8340c;
        t4.f15613C = this.f8341d;
        t4.f15614D = this.f8342e;
        t4.f15615E = this.f8343f;
    }

    public /* synthetic */ SizeElement(float f5, float f6, float f7, float f8, int i5) {
        this((i5 & 1) != 0 ? Float.NaN : f5, (i5 & 2) != 0 ? Float.NaN : f6, (i5 & 4) != 0 ? Float.NaN : f7, (i5 & 8) != 0 ? Float.NaN : f8, true);
    }
}

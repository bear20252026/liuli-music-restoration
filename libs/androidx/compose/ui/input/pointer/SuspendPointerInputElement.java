package androidx.compose.ui.input.pointer;

import B3.e;
import C3.l;
import Z.n;
import java.util.Arrays;
import s0.C1465B;
import y0.Q;

/* loaded from: classes.dex */
public final class SuspendPointerInputElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final Object f8480b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f8481c;

    /* renamed from: d, reason: collision with root package name */
    public final Object[] f8482d;

    /* renamed from: e, reason: collision with root package name */
    public final e f8483e;

    public SuspendPointerInputElement(Object obj, Object obj2, e eVar, int i5) {
        obj2 = (i5 & 2) != 0 ? null : obj2;
        this.f8480b = obj;
        this.f8481c = obj2;
        this.f8482d = null;
        this.f8483e = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuspendPointerInputElement)) {
            return false;
        }
        SuspendPointerInputElement suspendPointerInputElement = (SuspendPointerInputElement) obj;
        if (!l.a(this.f8480b, suspendPointerInputElement.f8480b) || !l.a(this.f8481c, suspendPointerInputElement.f8481c)) {
            return false;
        }
        Object[] objArr = this.f8482d;
        if (objArr != null) {
            Object[] objArr2 = suspendPointerInputElement.f8482d;
            if (objArr2 == null || !Arrays.equals(objArr, objArr2)) {
                return false;
            }
        } else if (suspendPointerInputElement.f8482d != null) {
            return false;
        }
        return this.f8483e == suspendPointerInputElement.f8483e;
    }

    public final int hashCode() {
        Object obj = this.f8480b;
        int hashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f8481c;
        int hashCode2 = (hashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31;
        Object[] objArr = this.f8482d;
        return this.f8483e.hashCode() + ((hashCode2 + (objArr != null ? Arrays.hashCode(objArr) : 0)) * 31);
    }

    @Override // y0.Q
    public final n j() {
        return new C1465B(this.f8480b, this.f8481c, this.f8482d, this.f8483e);
    }

    @Override // y0.Q
    public final void k(n nVar) {
        C1465B c1465b = (C1465B) nVar;
        Object obj = c1465b.f14593A;
        Object obj2 = this.f8480b;
        boolean z4 = !l.a(obj, obj2);
        c1465b.f14593A = obj2;
        Object obj3 = c1465b.f14594B;
        Object obj4 = this.f8481c;
        if (!l.a(obj3, obj4)) {
            z4 = true;
        }
        c1465b.f14594B = obj4;
        Object[] objArr = c1465b.f14595C;
        Object[] objArr2 = this.f8482d;
        if (objArr != null && objArr2 == null) {
            z4 = true;
        }
        if (objArr == null && objArr2 != null) {
            z4 = true;
        }
        boolean z5 = (objArr == null || objArr2 == null || Arrays.equals(objArr2, objArr)) ? z4 : true;
        c1465b.f14595C = objArr2;
        if (z5) {
            c1465b.R0();
        }
        c1465b.f14596D = this.f8483e;
    }
}

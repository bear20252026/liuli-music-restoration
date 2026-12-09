package N3;

import java.util.concurrent.CancellationException;

/* renamed from: N3.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0410o {

    /* renamed from: a, reason: collision with root package name */
    public final Object f6080a;

    /* renamed from: b, reason: collision with root package name */
    public final C0400e f6081b;

    /* renamed from: c, reason: collision with root package name */
    public final B3.f f6082c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f6083d;

    /* renamed from: e, reason: collision with root package name */
    public final Throwable f6084e;

    public C0410o(Object obj, C0400e c0400e, B3.f fVar, Object obj2, Throwable th) {
        this.f6080a = obj;
        this.f6081b = c0400e;
        this.f6082c = fVar;
        this.f6083d = obj2;
        this.f6084e = th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    public static C0410o a(C0410o c0410o, C0400e c0400e, CancellationException cancellationException, int i5) {
        Object obj = c0410o.f6080a;
        if ((i5 & 2) != 0) {
            c0400e = c0410o.f6081b;
        }
        C0400e c0400e2 = c0400e;
        B3.f fVar = c0410o.f6082c;
        Object obj2 = c0410o.f6083d;
        CancellationException cancellationException2 = cancellationException;
        if ((i5 & 16) != 0) {
            cancellationException2 = c0410o.f6084e;
        }
        c0410o.getClass();
        return new C0410o(obj, c0400e2, fVar, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0410o)) {
            return false;
        }
        C0410o c0410o = (C0410o) obj;
        return C3.l.a(this.f6080a, c0410o.f6080a) && C3.l.a(this.f6081b, c0410o.f6081b) && C3.l.a(this.f6082c, c0410o.f6082c) && C3.l.a(this.f6083d, c0410o.f6083d) && C3.l.a(this.f6084e, c0410o.f6084e);
    }

    public final int hashCode() {
        Object obj = this.f6080a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        C0400e c0400e = this.f6081b;
        int hashCode2 = (hashCode + (c0400e == null ? 0 : c0400e.hashCode())) * 31;
        B3.f fVar = this.f6082c;
        int hashCode3 = (hashCode2 + (fVar == null ? 0 : fVar.hashCode())) * 31;
        Object obj2 = this.f6083d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f6084e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f6080a + ", cancelHandler=" + this.f6081b + ", onCancellation=" + this.f6082c + ", idempotentResume=" + this.f6083d + ", cancelCause=" + this.f6084e + ')';
    }

    public /* synthetic */ C0410o(Object obj, C0400e c0400e, B3.f fVar, CancellationException cancellationException, int i5) {
        this(obj, (i5 & 2) != 0 ? null : c0400e, (i5 & 4) != 0 ? null : fVar, (Object) null, (i5 & 16) != 0 ? null : cancellationException);
    }
}
